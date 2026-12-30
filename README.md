# Blueberry Launcher

An independent Android launcher project for Minecraft Bedrock, using the public LeviLauncher Android project as its planned compatibility foundation.

## Current status

This repository now contains the initial Kotlin + Jetpack Compose Android app shell:
- Dark, layered Liquid Glass-inspired visual system
- Home, Mods, and Settings navigation
- Appearance settings for glass surfaces and motion
- Android application module (com.blueberry.launcher)
- Native Jetpack Compose Liquid Glass in-game menu UI scaffold with a reusable Right Shift key-event controller
- In-game UI is part of the Blueberry app/game-host code; it will never require a modpack or downloaded pack to appear

This is an early UI scaffold, not yet a functional Minecraft launcher. Game instance management, licensed game integration, native mod runtime loading, and the mod marketplace are not wired up yet. The in-game menu overlay and Right Shift event controller are implemented as reusable components, but they are not yet connected to a Minecraft host Activity or native Preloader hook, so the shortcut is not functional in Minecraft until that integration is completed. A native package validation and safe extraction utility has been added for optional `.levipack` mod archives; it stages mod files only and does not load native code. `.levipack` files are not used to install, render, configure, or unlock the Blueberry in-game UI. The menu, its styling, keyboard shortcut, and module controls are built into Blueberry itself. No APK build has been run or verified.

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