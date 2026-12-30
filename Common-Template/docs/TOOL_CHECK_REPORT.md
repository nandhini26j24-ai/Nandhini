# Development Tools Check Report — SUVIA

Verified on Windows 11 for the **SUVIA** native Android app (Java 17, XML, SQLite).

## Summary

| Tool | PATH Status | Local Installation | Version | Ready? |
|---|---|---|---|---|
| **Java JDK** | Only Java 8 `java.exe` on `PATH` (no `javac`) | `C:\Users\acer\.jdks\jdk-17.0.21.1+2` | OpenJDK `17.0.21.1` (Microsoft LTS) + `javac 17.0.21.1` | Yes (needs `JAVA_HOME` / `PATH`) |
| **Android SDK** | Not on `PATH` (`ANDROID_HOME` unset) | `C:\Users\acer\AppData\Local\Android\Sdk` | Platform `android-34`, Build-Tools `34.0.0`, `adb 1.0.41` (`37.0.3-16887417`) | Yes (needs `ANDROID_HOME` / `local.properties`) |
| **Gradle** | Not on `PATH` | `C:\Users\acer\.gradle-dist\gradle-8.5` | Gradle `8.5` (Kotlin `1.9.20`, Groovy `3.0.17`) | Yes (needs `PATH` or Gradle wrapper) |

## Detailed Findings

### 1. Java JDK
- **`JAVA_HOME`:** Not set in the default shell environment.
- **`PATH` lookup:** Points to Oracle Java 8 runtime (`C:\Program Files (x86)\Common Files\Oracle\Java\java8path\java.exe`), which does **not** include `javac` and is too old for Android Gradle Plugin 8.2.2.
- **Installed locally:** Microsoft OpenJDK `17.0.21.1+2-LTS` at `C:\Users\acer\.jdks\jdk-17.0.21.1+2`, including both `java` and `javac`.

### 2. Android SDK
- **`ANDROID_HOME` / `ANDROID_SDK_ROOT`:** Not set in the default shell environment.
- **Installed locally:** `C:\Users\acer\AppData\Local\Android\Sdk`
  - **Installed components:** `platforms/android-34`, `build-tools/34.0.0`, `platform-tools` (`adb 1.0.41`), `cmdline-tools`, `licenses`
  - **Licenses present:** `android-sdk-license`, `android-sdk-preview-license`, `android-googletv-license`, `android-googlexr-license`, `android-sdk-arm-dbt-license`, `google-gdk-license`, `microxr-sysimage-license`, `mips-android-sysimage-license`
- **Not installed:** `platforms/android-35` (app is configured for `compileSdk 34` / `targetSdk 34` to match what is installed), Android Emulator / system images (`emulator/`).

### 3. Gradle
- **`PATH` lookup:** `gradle` is not on `PATH`.
- **Installed locally:** Gradle `8.5` at `C:\Users\acer\.gradle-dist\gradle-8.5`.
- **Project wrapper:** No `gradlew` / `gradlew.bat` is currently included in `Source-Code/`.
- **Offline cache note:** Most dependencies for the project are cached locally; `androidx.databinding:viewbinding:8.2.2` and `androidx.core:core:1.12.0` were not in the offline cache, so `viewBinding` is disabled and the build succeeds cleanly offline.

## Missing / Recommended Setup Before Normal CLI Builds

1. **Set environment variables (or pass per session):**
   ```powershell
   $env:JAVA_HOME = "C:\Users\acer\.jdks\jdk-17.0.21.1+2"
   $env:ANDROID_HOME = "C:\Users\acer\AppData\Local\Android\Sdk"
   $env:ANDROID_SDK_ROOT = $env:ANDROID_HOME
   ```
2. **Add `JAVA_HOME\bin`, `ANDROID_HOME\platform-tools`, and `C:\Users\acer\.gradle-dist\gradle-8.5\bin` to `PATH`** if you want to run `java`, `javac`, `adb`, and `gradle` directly without full paths.
3. **Optional — Gradle Wrapper:** Run `gradle wrapper` once inside `Source-Code/` so others can build with `.\gradlew.bat` without pre-installing Gradle.
4. **Optional — Emulator / Physical Device:** Enable USB debugging on an Android phone (for `adb install -r`) or install an Android Emulator + system image if you want to run the app on this PC.
5. **Optional — Android API 35:** Only needed if you later upgrade `compileSdk` / `targetSdk` from `34` to `35`.
6. **Keep `local.properties` untracked:** If Android Studio creates `Source-Code/local.properties`, it is already ignored by `.gitignore`.
