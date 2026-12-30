# SUVIA Debug APK Build & USB Install Guide

## Verified APK Details
- **Application Name:** `SUVIA`
- **Application ID:** `com.suvia.proverbs`
- **Version:** `1.0.0` (`debug`)
- **Gradle Output Path:**
  `C:\Users\acer\Desktop\Nandhini\Common-Template\Source-Code\app\build\outputs\apk\debug\app-debug.apk`
- **Copied APK Path:**
  `C:\Users\acer\Desktop\Nandhini\Common-Template\apk\suvia-1.0.0-debug.apk`
- **File Size:** `5,920,790` bytes (~5.65 MB)
- **SHA-256:** `59A6BBD4D64F9C01ED2B34E43AC0C131BC28908836CD831D8782C86E2247CB10`

## Rebuild Command
```powershell
$env:JAVA_HOME = "C:\Users\acer\.jdks\jdk-17.0.21.1+2"
$env:ANDROID_HOME = "C:\Users\acer\AppData\Local\Android\Sdk"
$env:ANDROID_SDK_ROOT = $env:ANDROID_HOME
.\gradlew.bat -p "Common-Template\Source-Code" --offline assembleDebug
```

## Method 1: Transfer via USB Cable (File Copy)
1. Connect your Android phone to your PC using a USB data cable.
2. On your phone, swipe down the notification shade, tap the **USB** notification, and choose **File transfer (MTP)**.
3. Open **File Explorer** on Windows and navigate to your phone's **Internal storage → Download** folder.
4. Copy `suvia-1.0.0-debug.apk` from:
   `C:\Users\acer\Desktop\Nandhini\Common-Template\apk\suvia-1.0.0-debug.apk`
   into the phone's **Download** folder.
5. Safely unplug the USB cable.
6. On your phone, open the **Files** (or **My Files**) app → **Download** → tap **`suvia-1.0.0-debug.apk`**.
7. If prompted, allow **Install unknown apps** for your Files app, then tap **Install**.
8. Tap **Open** to launch **SUVIA** (works 100% offline with no sign-up).

## Method 2: Install Directly via ADB over USB
1. On your phone, enable **Developer options** (*Settings → About phone → tap Build number 7 times*).
2. Open *Settings → System → Developer options* and enable **USB debugging**.
3. Connect the phone via USB and tap **Allow** on the USB debugging prompt.
4. Run this command in PowerShell:
   ```powershell
   & "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe" install -r "C:\Users\acer\Desktop\Nandhini\Common-Template\apk\suvia-1.0.0-debug.apk"
   ```
5. Once `Success` appears, launch **SUVIA** from your phone's app drawer.

> **Note:** `*.apk` files are ignored by `.gitignore` so large build artifacts stay local while the source code and guides are tracked in Git.
