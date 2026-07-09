# Play Store Readiness

This repository contains the Android app source, but Play Store production release still requires Play Console setup.

## App Content

Expected declarations:

- no account required;
- no login;
- no purchases;
- no ads;
- no analytics;
- no personal data collection by the app;
- internet used for audio streaming and opening the official website.

Confirm these declarations in Play Console before submission.

## Privacy Policy

A privacy policy URL is required for Play Store production readiness. The policy should explain:

- the app streams audio from the radio stream URL;
- the app can open the official website;
- the app stores only a local background playback preference;
- the app does not create accounts;
- the app does not collect personal data directly.

## Store Listing

Prepare:

- app name: `Eindtijd Gospel Radio`;
- short description;
- full description;
- phone screenshots;
- app icon;
- feature graphic if required;
- contact email;
- privacy policy URL.

## Release Artifact

For Play Store, prefer Android App Bundle:

```bash
./gradlew bundleRelease
```

The bundle must be signed through Play App Signing or with the configured upload key. Do not commit signing credentials.

## Manual Approval Gate

Before production rollout:

- complete QA checklist;
- install on at least one real Android phone;
- verify notification behavior on Android 13+;
- verify background playback behavior;
- verify no-scroll UI on the owner device;
- confirm station owner approves logo, colors, text, and stream behavior.
