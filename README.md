# Eindtijd Gospel Radio Android App

Professional Android MVP for Eindtijd Gospel Radio.

## Core
- Kotlin
- Jetpack Compose
- Material 3
- Media3 ExoPlayer
- MediaSessionService
- Background playback toggle, default OFF
- User preference is saved locally and survives app restarts
- Stream URL: https://eu8.fastcast4u.com/proxy/eindtijd?mp=/1

## Behavior
- First install: background playback is off.
- If user enables background playback, the app saves it.
- If user disables it again, the app saves that.
- When background playback is off, leaving the app pauses and stops playback.
- When background playback is on, playback continues in the background.

## Production checks before Play Store
- Launcher icon and in-app logo now use Logo02.png from the official website asset. Replace only if the station owner supplies a newer approved logo.
- Test on Android 13, 14, 15, and 16.
- Test: screen off, app background, notification controls, network loss, retry, Bluetooth, phone call/audio focus.
- Add privacy policy URL in Play Console.
- Complete Data Safety form: no account, no personal data, no tracking, internet used for streaming.

## Website assets used
- Logo02.png from https://www.eindtijdgospelradio.nl/
- In-app logo uses a compressed transparent PNG copy.
- Launcher icons use padded versions of the same logo to avoid aggressive launcher cropping.


## Connectivity and stream error handling
The app distinguishes two user-facing error states:
- No usable internet connection: "Geen internetverbinding"
- Internet exists but the radio stream/server is unreachable: "Stream tijdelijk niet bereikbaar"

The app uses Android ConnectivityManager with NET_CAPABILITY_INTERNET and NET_CAPABILITY_VALIDATED before starting or retrying playback.
