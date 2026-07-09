# QA Checklist

Use this checklist before marking a build ready for users.

## Build Validation

- [ ] `./gradlew clean`
- [ ] `./gradlew assembleDebug`
- [ ] `./gradlew lintDebug`
- [ ] `./gradlew assembleRelease`
- [ ] Signed APK generated
- [ ] Signed APK verified with `apksigner`

## First Launch

- [ ] App launches cleanly.
- [ ] App label is `Eindtijd Gospel Radio`.
- [ ] Logo displays correctly.
- [ ] UI fits the phone screen without requiring scroll in normal font-size mode.
- [ ] Background playback toggle is OFF on first install.

## Playback

- [ ] Tap `Luister live`.
- [ ] Status changes to `Verbinden...`.
- [ ] Stream starts.
- [ ] Status changes to `Live`.
- [ ] Pause works.
- [ ] Retry works after a stream error.

## Background Playback OFF

- [ ] Set `Doorgaan op achtergrond` OFF.
- [ ] Start playback.
- [ ] Leave the app.
- [ ] Audio pauses/stops.

## Background Playback ON

- [ ] Set `Doorgaan op achtergrond` ON.
- [ ] Accept notification permission if prompted.
- [ ] Start playback.
- [ ] Leave the app.
- [ ] Audio continues.
- [ ] Media notification appears where permitted.
- [ ] Notification controls work.
- [ ] Reopen app and verify state is sensible.

## Notification Permission

- [ ] On Android 13+, deny notification permission.
- [ ] Confirm playback still works in-app.
- [ ] Confirm app does not hard-block listening.

## Network States

- [ ] Disable Wi-Fi and mobile data.
- [ ] Tap play/retry.
- [ ] Verify `Geen internetverbinding`.
- [ ] Re-enable internet.
- [ ] Retry starts playback.
- [ ] Simulate stream/server failure if possible.
- [ ] Verify `Stream tijdelijk niet bereikbaar`.

## Device Matrix

Minimum manual test target:

- [ ] Small Android phone
- [ ] Typical Android phone
- [ ] Large Android phone
- [ ] Android 13+
- [ ] Android 14+
- [ ] Android 15/16 if available

## Audio Interruptions

- [ ] Bluetooth headset connects.
- [ ] Screen off playback behavior is correct.
- [ ] Incoming phone call or audio interruption is handled acceptably.
- [ ] Audio focus behavior does not create obvious playback bugs.
