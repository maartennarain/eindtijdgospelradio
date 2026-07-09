# Codex / Android Studio APK Build Notes

This project intentionally contains no keystore and no signing credentials.

## Expected environment
- JDK 17
- Android SDK with API 36 installed
- Android SDK Build Tools installed
- Gradle available in Codex/Android Studio, or import the project in Android Studio and let it sync

AGP is pinned to 8.11.1 because Android Gradle Plugin 8.11 supports API level 36 and JDK 17.

## Debug APK

If your environment has a Gradle wrapper, use:

```bash
./gradlew assembleDebug
```

If not, use installed Gradle:

```bash
gradle assembleDebug
```

Output:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## Release APK

```bash
gradle assembleRelease
```

This project has no release signing config. For a signed release APK/AAB, configure signing in Android Studio, Codex, or CI using your own keystore.

## Do not commit secrets
Do not commit production keystores or passwords into the project.
