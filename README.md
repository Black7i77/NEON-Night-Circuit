# NEON — Night Circuit

**Ride the grid. Outrun the night.**

An original offline cyberpunk hoverbike arcade runner for Android. Dodge drones and energy barriers, collect shards, trigger phase boosts, and upgrade your bike as you chase a new high score.

[**Download NEON v1.0 for Android (APK)**](https://github.com/Black7i77/NEON-Night-Circuit/raw/refs/heads/main/downloads/NEON-v1.0.apk)

<p>
  <img src="screenshots/home.jpg" width="30%" alt="Home screen">
  <img src="screenshots/run.jpg" width="30%" alt="Arcade gameplay">
  <img src="screenshots/garage.jpg" width="30%" alt="Bike upgrades and garage">
</p>

## Install

1. Download the signed APK using the link above.
2. Open the APK on an Android 8.0+ device with an up-to-date Android System WebView.
3. Android may require permission to install apps from the browser or file manager you used. Enable that permission only if you trust the file, then turn it back off after installing.

The APK is signed and was verified with Android's APK signature verification tool.

SHA-256: `4c18ce60d714985ebbe6af81f15f578cff03b521aa54e6149dd8e14ca024c7eb`.

## Play
- Swipe left/right, tap the road, or use arrows to switch between three lanes.
- Avoid pink drones and energy barriers. Collect cyan shards for score, boost charge and garage currency.
- Activate the phase boost when the meter is full. Green shields absorb one impact; gold magnets pull shards from every lane.
- Finish a run to bank shards. The garage sells permanent hull, capacitor and magnet upgrades and four bike finishes.
- Enjoy increasingly challenging runs, rotating districts, original synthesized music and effects. Records and settings are saved locally.

No account, network, ads, purchases, or runtime permissions required.

## Build
Open the project in Android Studio with JDK 17, Android SDK 35 and an Android Gradle Plugin 8.7.3-compatible Gradle installation (8.9).
Sync the project; use Build > Build APK(s), or from the project directory run `gradle assembleDebug`.
The game is a native Android fullscreen WebView with bundled HTML, CSS and JavaScript assets.
Minimum Android version is 8.0 (API 26); use an up-to-date Android System WebView.
The distributed APK was signed with a project signing key; that private key is not included in this repository.
A self-built APK signed with a different key will not update that APK in-place.

## Tests
Run `node tests/test-core.cjs` from this project directory to exercise the core game simulation.
The original build passed deterministic game simulation tests, menu and gameplay interaction tests in headless Chromium, Android APK signature and alignment verification. The actual Android device hardware/audio/haptic behavior has not been tested on a physical phone.

