package com.eindtijdgospelradio.app

enum class PlaybackStatus {
    CONNECTING,
    LIVE,
    PAUSED,
    ERROR
}

data class RadioUiState(
    val isPlaying: Boolean = false,
    val status: PlaybackStatus = PlaybackStatus.PAUSED,
    val statusText: String = "Gepauzeerd",
    val backgroundPlaybackEnabled: Boolean = false,
    val errorDescription: String? = null
)
