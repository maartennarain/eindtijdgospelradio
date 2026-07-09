# Release Process

## Release Types

### Local Test Release

Used for installing the app on physical Android phones before Play Store submission.

Required checks:

```bash
./gradlew clean
./gradlew assembleDebug
./gradlew lintDebug
./gradlew assembleRelease
```

Then sign the APK locally with a test or release keystore kept outside the repository.

### GitHub Release

GitHub releases should be tagged using semantic versioning:

```text
vMAJOR.MINOR.PATCH
```

Current major release:

```text
v1.0.0
```

## Versioning

Update these values in `app/build.gradle.kts` before a new release:

```kotlin
versionCode = 1
versionName = "1.0.0"
```

Rules:

- increase `versionCode` for every Play Store upload;
- update `versionName` for visible product releases;
- tag GitHub releases as `v<versionName>`.

## Signing Rules

Never commit:

- `.jks`;
- `.keystore`;
- signing passwords;
- Play upload keys;
- production signing configs with secrets.

Use local machine signing, Android Studio signing, or CI secrets.

## Pre-Release Checklist

- Debug build passes.
- Release build passes.
- Lint has no release-blocking issues.
- Signed APK verifies with `apksigner`.
- No secrets are committed.
- Stream URL is unchanged.
- Website URL is unchanged.
- Background playback default is OFF.
- Real-device test checklist is completed.

## Release Notes Template

```markdown
# Eindtijd Gospel Radio Android vX.Y.Z

## Highlights
- ...

## Validation
- assembleDebug
- lintDebug
- assembleRelease
- signed APK verification

## Known Notes
- ...
```
