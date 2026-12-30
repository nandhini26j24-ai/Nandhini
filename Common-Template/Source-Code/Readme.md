# SUVIA — Tamil & English Proverbs Learning App

Native Android application built with **Java 17**, **XML layouts (Material 3)**, and **SQLite** (no Flutter, Dart, or web technologies).

## Project Configuration
- **Project Name:** `SUVIA`
- **Application ID / Namespace:** `com.suvia.proverbs`
- **SDK:** `minSdk 24`, `targetSdk 34`, `compileSdk 34`
- **Build System:** Gradle `8.5` (with wrapper) + Android Gradle Plugin `8.2.2`
- **Language & UI:** Java 17 + XML layouts (`res/layout/`) + Material Components

## Build & Run

Set `JAVA_HOME` and `ANDROID_HOME` if they are not already configured:

```powershell
$env:JAVA_HOME = "C:\Users\acer\.jdks\jdk-17.0.21.1+2"
$env:ANDROID_HOME = "C:\Users\acer\AppData\Local\Android\Sdk"
$env:ANDROID_SDK_ROOT = $env:ANDROID_HOME

# Run unit tests and build debug APK
.\gradlew.bat testDebugUnitTest assembleDebug

# Install on a connected device
& "$env:ANDROID_HOME\platform-tools\adb.exe" install -r app\build\outputs\apk\debug\app-debug.apk
```
