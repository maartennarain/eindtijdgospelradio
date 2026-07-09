# Changelog

All notable project changes are documented here.

## [1.0.0] - 2026-07-09

Current production app version.

### Added

- Native Android app for Eindtijd Gospel Radio.
- Media3 ExoPlayer live stream playback.
- MediaSessionService integration for media controls and notification support.
- One-screen portrait UI tuned for mobile phones.
- Background playback toggle, default OFF and persisted locally.
- Validated internet check before playback and retry.
- Separate no-internet and stream-unavailable user-facing states.
- Share and website actions.
- Gradle wrapper and AndroidX build configuration.
- Release validation documentation.

### Preserved

- Official stream URL: `https://eu8.fastcast4u.com/proxy/eindtijd?mp=/1`
- Official website URL: `https://www.eindtijdgospelradio.nl/`
- Website reference files under `website-legacy/`.

### Validation

- `./gradlew assembleDebug`
- `./gradlew lintDebug`
- `./gradlew assembleRelease`
- Local signed APK verification with APK Signature Scheme v2/v3.
