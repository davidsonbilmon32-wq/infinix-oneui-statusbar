# Infinix One UI-inspired Status Bar (experimental)

An LSPosed module source starter targeting the Infinix Note 50 Pro 4G on Android 16. It applies basic padding and text styling to selected SystemUI status-bar views. It does **not** reproduce the complete Samsung One UI 9 status bar, and it has not been tested on a device.

## Build and install

1. Install Android Studio and Android SDK Platform 36.
2. Download this repository with **Code → Download ZIP**, extract it, then open the extracted folder in Android Studio.
3. Allow Gradle sync to finish. Choose **Build → Build APK(s)**.
4. Find the APK at `app/build/outputs/apk/debug/app-debug.apk` and install it on the phone.
5. Install and configure LSPosed using its official instructions. In LSPosed, enable **One UI Status Bar** and select **System UI** (`com.android.systemui`) as its scope.
6. Reboot and check the status bar.

If SystemUI becomes unstable, disable the module from LSPosed (or boot with LSPosed disabled) and reboot.

## Important

- This is an experimental LSPosed APK project, not a ready-to-flash Magisk/KernelSU module. Root alone does not apply these hooks.
- Android 16/XOS updates can change SystemUI classes and break compatibility.
- No device-specific build or runtime verification has been performed. Back up important data and have a recovery path before testing.
