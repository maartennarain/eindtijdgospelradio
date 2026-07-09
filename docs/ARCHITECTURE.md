# Architecture

## Overview

Eindtijd Gospel Radio is a single-purpose Android radio app. The architecture is intentionally simple:

- `MainActivity` owns the Compose UI, user actions, shared preferences, connectivity checks, and Media3 controller.
- `RadioPlaybackService` owns ExoPlayer and MediaSessionService integration.
- `RadioScreen` renders the one-screen listener experience.
- `RadioUiState` represents UI playback state.

There is no backend, database, account system, analytics, or remote configuration.

## Key Components

### MainActivity

Responsibilities:

- creates a `MediaController` connected to `RadioPlaybackService`;
- maps player callbacks to `RadioUiState`;
- persists the background playback setting;
- pauses/stops playback in `onStop` when background playback is OFF;
- checks validated internet before play/retry;
- requests notification permission only when the user enables background playback.

### RadioPlaybackService

Responsibilities:

- creates `ExoPlayer`;
- sets audio attributes for media playback;
- sets the fixed live stream `MediaItem`;
- exposes a `MediaSession`;
- releases `MediaSession` and player in `onDestroy`.

The service does not eagerly prepare the stream on startup. The stream prepares when the user starts playback or retries.

### RadioScreen

Responsibilities:

- renders brand header, live status, primary play/pause action, background toggle, and secondary actions;
- keeps the app in a clean one-screen portrait layout;
- communicates playback and error states clearly in Dutch.

## State

The app stores only one user preference:

```text
background_playback_enabled
```

Storage:

```text
SharedPreferences: radio_settings
```

Default:

```text
false
```

## Network and Error Model

Before starting playback or retrying, Android connectivity is checked using:

- `NET_CAPABILITY_INTERNET`
- `NET_CAPABILITY_VALIDATED`

Player failures are mapped to:

- no validated internet: `Geen internetverbinding`;
- validated internet but stream failure: `Stream tijdelijk niet bereikbaar`.

## Product Constraints

Do not add:

- login;
- backend;
- database;
- CMS;
- chat;
- donations;
- schedules;
- podcasts;
- analytics;
- admin features.

Any future change should preserve the simple live-radio customer journey.
