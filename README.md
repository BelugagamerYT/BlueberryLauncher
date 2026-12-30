# Blueberry Client

An independent Android launcher project for Minecraft Bedrock, using the public LeviLauncher Android project as its planned compatibility foundation.

## Current status

This repository now contains the initial Kotlin + Jetpack Compose Android app shell:
- Dark, layered Liquid Glass-inspired visual system
- Home, Mods, and Settings navigation
- Appearance settings for glass surfaces and motion
- Android application module (com.blueberry.launcher)
- Native Jetpack Compose Liquid Glass in-game menu UI scaffold with a reusable Right Shift key-event controller
- In-game UI is part of the Blueberry app/game-host code; it will never require a modpack or downloaded pack to appear

This is an early UI scaffold, not yet a functional Minecraft launcher. Game instance management, licensed game integration, native mod runtime loading, and the mod marketplace are not wired up yet. The in-game menu overlay and Right Shift event controller are implemented as reusable components, but they are not yet connected to a Minecraft host Activity or native Preloader hook, so the shortcut is not functional in Minecraft until that integration is completed. A native package validation and safe extraction utility has been added for optional `.levipack` mod archives; it stages mod files only and does not load native code. `.levipack` files are not used to install, render, configure, or unlock the Blueberry in-game UI. The menu, its styling, keyboard shortcut, and module controls are built into Blueberry itself. The release APK pipeline has reached APK packaging; signing-key validation is being tightened before a verified release can be produced.

## Upstream foundation and attribution

The planned integration target is [LiteLDev/LeviLauncher-Android](https://github.com/LiteLDev/LeviLauncher-Android), together with its public [Preloader Android SDK](https://github.com/LiteLDev/preloader-android). We will preserve the upstream Apache-2.0 license and required notices for any source code incorporated. This repository is independent and is not a GitHub fork.

LeviLauncher documentation states Android 9+ and ARM64 requirements and requires a legitimate Google Play Minecraft Bedrock installation. Compatibility will be verified against the exact upstream revision before release.

## Build environment

- JDK 21 (matches the current LeviLauncher Android build toolchain)
- Android SDK 36
- Android Gradle Plugin 8.13.2 with Gradle 8.13
- Kotlin 2.3.0

Open this repository in Android Studio and sync Gradle. A Gradle wrapper will be added after pinning the project build tool version.

## Branding

The official Blueberry logo from [blueberryclient.com](https://blueberryclient.com/) is the intended brand asset. The current app header is a temporary text placeholder; it is not the official logo. Replace it with the exact original artwork once the site's image asset can be obtained and verified.

## License

Project-specific code is to be licensed under Apache-2.0. Third-party components retain their original licenses and notices.
## Permanent Android release signing

Debug APKs are for CI validation only. Do not distribute them as update builds: GitHub runners use a debug certificate that is not a durable release identity.

Blueberry Client's release build supports one permanent Android signing key. Generate it **once**, keep a secure offline backup, and never regenerate or replace it after publishing the first release:

```bash
keytool -genkeypair -v -keystore blueberry-release.jks -alias blueberry -keyalg RSA -keysize 4096 -validity 10000
```

Add these four GitHub Actions repository secrets under **Settings → Secrets and variables → Actions**:

- `BLUEBERRY_RELEASE_KEYSTORE_BASE64`: base64-encoded contents of `blueberry-release.jks` (Linux: `base64 -w 0 blueberry-release.jks`; macOS: `base64 < blueberry-release.jks | tr -d '\\n'`)
- `BLUEBERRY_RELEASE_STORE_PASSWORD`: keystore password
- `BLUEBERRY_RELEASE_KEY_ALIAS`: `blueberry`
- `BLUEBERRY_RELEASE_KEY_PASSWORD`: key password

Never commit the keystore or passwords to Git. Once these secrets are configured, GitHub Actions will produce the `blueberry-release-signed` APK artifact. Install that release APK, and use only later APKs signed with the same key and the same application ID (`com.blueberry.launcher`) for seamless in-place updates. Keep increasing `versionCode` for each published update. Losing the key means Android updates signed with a replacement key will not install over the existing app.
