package com.blueberry.launcher.mods

import android.content.Context
import android.net.Uri
import org.json.JSONObject
import java.io.File
import java.io.IOException
import java.util.UUID
import java.util.zip.ZipEntry
import java.util.zip.ZipInputStream

/**
 * Validates and safely extracts LeviLauncher-compatible Android native mod archives.
 *
 * This is an import/staging layer only. It deliberately does not load native code:
 * Preloader must be initialized by the real Minecraft runtime before a mod can run.
 */
object NativeModPackageImporter {
    private const val MANIFEST_NAME = "manifest.json"
    private const val MAX_MANIFEST_BYTES = 256 * 1024
    private const val MAX_ENTRY_BYTES = 256L * 1024L * 1024L
    private const val MAX_ARCHIVE_BYTES = 512L * 1024L * 1024L
    private const val MAX_ENTRIES = 2048

    data class PackageInfo(
        val id: String,
        val name: String,
        val author: String,
        val version: String,
        val entry: String
    )

    data class ImportResult(
        val packageInfo: PackageInfo,
        val installedDirectory: File
    )

    @Throws(IOException::class, IllegalArgumentException::class)
    fun inspect(context: Context, uri: Uri): PackageInfo {
        context.contentResolver.openInputStream(uri)?.use { input ->
            ZipInputStream(input).use { zip ->
                var manifest: ByteArray? = null
                var entryCount = 0
                var totalBytes = 0L
                var item: ZipEntry?

                while (zip.nextEntry.also { item = it } != null) {
                    val current = requireSafeRelativePath(item!!.name)
                    if (!item!!.isDirectory) {
                        entryCount++
                        require(entryCount <= MAX_ENTRIES) { "Package contains too many files" }
                        val output = java.io.ByteArrayOutputStream()
                        val buffer = ByteArray(8192)
                        var entryBytes = 0L
                        while (true) {
                            val count = zip.read(buffer)
                            if (count < 0) break
                            entryBytes += count
                            totalBytes += count
                            require(entryBytes <= MAX_ENTRY_BYTES) { "A package file is too large" }
                            require(totalBytes <= MAX_ARCHIVE_BYTES) { "Package expands beyond the size limit" }
                            if (current == MANIFEST_NAME) {
                                require(entryBytes <= MAX_MANIFEST_BYTES) { "manifest.json is too large" }
                                output.write(buffer, 0, count)
                            }
                        }
                        if (current == MANIFEST_NAME) manifest = output.toByteArray()
                    }
                    zip.closeEntry()
                }

                val bytes = manifest ?: throw IllegalArgumentException("manifest.json is missing")
                return parseManifest(String(bytes, Charsets.UTF_8))
            }
        } ?: throw IOException("Could not open the selected package")
    }

    @Throws(IOException::class, IllegalArgumentException::class)
    fun import(
        context: Context,
        uri: Uri,
        modsDirectory: File
    ): ImportResult {
        val info = inspect(context, uri)
        if (!modsDirectory.exists() && !modsDirectory.mkdirs()) {
            throw IOException("Could not create the mods directory")
        }
        if (!modsDirectory.isDirectory) throw IOException("Mods destination is not a directory")

        val destination = File(modsDirectory, info.id)
        if (destination.exists()) throw IOException("A mod named '${info.id}' is already installed")

        val staging = File(modsDirectory, ".blueberry-import-${UUID.randomUUID()}")
        if (!staging.mkdir()) throw IOException("Could not create a temporary import directory")

        try {
            context.contentResolver.openInputStream(uri)?.use { input ->
                ZipInputStream(input).use { zip ->
                    var entryCount = 0
                    var totalBytes = 0L
                    var item: ZipEntry?
                    while (zip.nextEntry.also { item = it } != null) {
                        val entry = item!!
                        val relativePath = requireSafeRelativePath(entry.name)
                        val outputFile = File(staging, relativePath)
                        val canonicalRoot = staging.canonicalFile
                        val canonicalOutput = outputFile.canonicalFile
                        if (canonicalOutput != canonicalRoot &&
                            !canonicalOutput.path.startsWith(canonicalRoot.path + File.separator)
                        ) throw IllegalArgumentException("Package contains an unsafe file path")

                        if (entry.isDirectory) {
                            if (!outputFile.isDirectory && !outputFile.mkdirs()) {
                                throw IOException("Could not create package directory")
                            }
                        } else {
                            entryCount++
                            require(entryCount <= MAX_ENTRIES) { "Package contains too many files" }
                            outputFile.parentFile?.let {
                                if (!it.exists() && !it.mkdirs()) throw IOException("Could not create package directory")
                            }
                            outputFile.outputStream().buffered().use { output ->
                                val buffer = ByteArray(8192)
                                var entryBytes = 0L
                                while (true) {
                                    val count = zip.read(buffer)
                                    if (count < 0) break
                                    entryBytes += count
                                    totalBytes += count
                                    require(entryBytes <= MAX_ENTRY_BYTES) { "A package file is too large" }
                                    require(totalBytes <= MAX_ARCHIVE_BYTES) { "Package expands beyond the size limit" }
                                    output.write(buffer, 0, count)
                                }
                            }
                        }
                        zip.closeEntry()
                    }
                }
            } ?: throw IOException("Could not reopen the selected package")

            val stagedInfo = readExtractedManifest(File(staging, MANIFEST_NAME))
            require(stagedInfo == info) { "Package contents changed while importing" }
            if (!staging.renameTo(destination)) throw IOException("Could not finish installing the mod")
            return ImportResult(info, destination)
        } catch (error: Exception) {
            staging.deleteRecursively()
            throw error
        }
    }

    private fun readExtractedManifest(file: File): PackageInfo {
        if (!file.isFile || file.length() > MAX_MANIFEST_BYTES) {
            throw IllegalArgumentException("manifest.json is missing or too large")
        }
        return parseManifest(file.readText(Charsets.UTF_8))
    }

    private fun parseManifest(json: String): PackageInfo {
        val manifest = try {
            JSONObject(json)
        } catch (error: Exception) {
            throw IllegalArgumentException("manifest.json is not valid JSON", error)
        }
        require(manifest.optString("type") == "preload-native") {
            "Unsupported mod type. Blueberry expects a preload-native package."
        }
        val name = manifest.optString("name").trim()
        val author = manifest.optString("author", "Unknown").trim().ifEmpty { "Unknown" }
        val version = manifest.optString("version").trim()
        val entry = requireSafeRelativePath(manifest.optString("entry"))
        require(name.isNotBlank()) { "Mod name is missing" }
        require(version.isNotBlank()) { "Mod version is missing" }
        require(entry.endsWith(".so", ignoreCase = true)) { "Mod entry must be an Android .so library" }
        val id = manifest.optString("id").trim().ifEmpty {
            name.lowercase().replace(Regex("[^a-z0-9._-]+"), "-").trim('-', '.', '_')
        }
        require(id.matches(Regex("[A-Za-z0-9][A-Za-z0-9._-]{0,63}"))) {
            "Mod id must contain only letters, numbers, dots, underscores, and hyphens"
        }
        return PackageInfo(id, name, author, version, entry)
    }

    private fun requireSafeRelativePath(path: String): String {
        require(path.isNotBlank()) { "Package contains an empty file path" }
        require(!path.startsWith("/") && !path.startsWith("\\") && !Regex("^[A-Za-z]:").containsMatchIn(path)) {
            "Package contains an absolute file path"
        }
        val normalized = path.replace('\\', '/')
        val parts = normalized.split('/')
        require(parts.none { it.isBlank() || it == "." || it == ".." }) {
            "Package contains an unsafe file path"
        }
        return parts.joinToString("/")
    }
}
