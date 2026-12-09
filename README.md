# AirFloat v0.3

Experimental Android screen mirroring for XREAL Air 2 Pro via direct USB-C, with 3DoF anchoring, smooth follow, fixed mode, recentering and panel size adjustment.

## v0.3
- Reverse pitch and roll compensation; reduce vertical gain to 65%.
- Scale the whole panel from 10–100% independently of capture buffer size.
- Restore the saved panel size.

These corrections are experimental and require physical testing.

## Build
Open this repository in Android Studio, using JDK 17, Gradle 8.9 and Android SDK 35. Or run `gradle :app:assembleDebug`. GitHub Actions builds the checked-in source directly and uploads AirFloat-v0.3-APK. The older compressed source archive and APKs are retained for history.

## v0.4
Adaptive quaternion smoothing, display-frame callbacks and saved motion stabilisation slider (default 45%). Experimental; physical testing required.

## v0.5
Discover XREAL USB devices by vendor and compatible IMU endpoint pair instead of a single product/interface ID. USB and display diagnostics added. 120 Hz compatibility requires hardware verification; existing tracking unchanged.

## v0.6
Experimental external display mode selection, supported mode diagnostics, USB retry while presentation remains active, 60 Hz fallback request after sensor loss, conservative stationary gyro bias adaptation. Android may ignore mode requests; reconnect may require restarting mirroring or granting USB permission again.

## v0.7
Gaming mode limits tracking smoothing to 15%, selectable capture resolution (restart required), optional capture update FPS/UI callback rate/reported external Hz and maximum capture gap overlay. Capture update counts are not proof of unique game frames or physical scanout. Retains TextureView renderer and Android refresh mode requests.
