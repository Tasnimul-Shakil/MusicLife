# Music Life

Personal monorepo containing both the **Music Life** Android app and Windows Desktop app.

## Structure

- `MusicLife-Native/` — Android app (Kotlin, Jetpack Compose, Gradle, Wear OS, TV)
- `MusicLife-Desktop/` — Desktop app (Rust, Tauri v2, Svelte 5)
- `music-life-logo.jpg` — Master 1024×1024 app icon source

## Build Commands

### Mobile (Android Debug APK)
Uses Microsoft JDK 17 (required because `gradle-daemon-jvm.properties` targets toolchain 25 which lacks `jlink.exe`):

```powershell
cd MusicLife-Native
$env:ANDROID_HOME = "K:\tools\Android"
.\gradlew.bat :app:assembleDebug -Dorg.gradle.java.home="C:\Program Files\Microsoft\jdk-17.0.20.101-hotspot" --no-daemon --no-configuration-cache
```

### Desktop (Windows EXE / NSIS Installer)

```powershell
cd MusicLife-Desktop
npm install
npm run tauri build
```

## Notes

- Original `.git` folders have been removed so this directory is ready for a fresh personal repository (`git init`).
- Generated launcher/tray icons and display names have been updated to **Music Life**.
