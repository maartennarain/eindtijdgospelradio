# Validation Report

## Build status
- Gradle wrapper added and verified with Gradle 9.3.0.
- `./gradlew clean` passed.
- `./gradlew assembleDebug` passed.
- `./gradlew lintDebug` passed with warnings only.
- `./gradlew assembleRelease` passed.

## APK outputs
- Debug APK: `app/build/outputs/apk/debug/app-debug.apk`
- Signed local test APK: `app/build/outputs/apk/release/eindtijd-gospel-radio-release-signed.apk`

## Fixed
- Added `gradle.properties` with AndroidX enabled.
- Added local SDK configuration through `local.properties`.
- Added `.gitignore` entries for build output, local properties, and keystore files.
- Fixed the Compose disposable scope compile error in `MainActivity`.
- Removed eager stream preparation from `RadioPlaybackService`; playback now prepares when the user starts or retries.
- Kept the required stream and website URLs unchanged.
- Kept background playback default OFF and persisted through shared preferences.
- Kept no signing credentials or keystores inside the project.

## Lint notes
- Remaining lint warnings are non-blocking: available dependency updates, fixed portrait orientation, adaptive icon polish, duplicate launcher icon contents, and KTX style suggestions.

## Device validation checklist
- Install the signed APK on a real phone.
- Confirm first launch shows background playback OFF.
- Confirm play, pause, retry, and website/share actions.
- Confirm OFF: leaving the app pauses/stops audio.
- Confirm ON: leaving the app keeps audio playing with media controls.
- Confirm notification permission denial does not block listening.
- Confirm no-internet and stream-unavailable messages on real network failures.
