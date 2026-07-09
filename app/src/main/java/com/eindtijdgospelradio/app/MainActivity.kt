package com.eindtijdgospelradio.app

import android.Manifest
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.net.Uri
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.OptIn
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.core.content.ContextCompat
import androidx.media3.common.Player
import androidx.media3.common.PlaybackException
import androidx.media3.common.util.UnstableApi
import androidx.media3.session.MediaController
import androidx.media3.session.SessionToken
import com.eindtijdgospelradio.app.ui.theme.EindtijdGospelRadioTheme

private const val WEBSITE_URL = "https://www.eindtijdgospelradio.nl/"
private const val PREFS_NAME = "radio_settings"
private const val KEY_BACKGROUND_PLAYBACK = "background_playback_enabled"

class MainActivity : ComponentActivity() {

    private var mediaController: MediaController? = null

    private val notificationPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) {
            // Playback stays usable when denied. The app must not hard-block listening.
        }

    @OptIn(UnstableApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val sessionToken = SessionToken(
            this,
            ComponentName(this, RadioPlaybackService::class.java)
        )

        val controllerFuture = MediaController.Builder(this, sessionToken).buildAsync()

        setContent {
            EindtijdGospelRadioTheme {
                var controller by remember { mutableStateOf<MediaController?>(null) }

                var uiState by remember {
                    mutableStateOf(
                        RadioUiState(
                            backgroundPlaybackEnabled = isBackgroundPlaybackEnabled()
                        )
                    )
                }

                DisposableEffect(Unit) {
                    controllerFuture.addListener(
                        {
                            val resolvedController = controllerFuture.get()
                            mediaController = resolvedController
                            controller = resolvedController

                            uiState = resolvedController.toRadioUiState()

                            val listener = object : Player.Listener {
                                override fun onPlaybackStateChanged(playbackState: Int) {
                                    uiState = resolvedController.toRadioUiState()
                                }

                                override fun onIsPlayingChanged(isPlaying: Boolean) {
                                    uiState = resolvedController.toRadioUiState()
                                }

                                override fun onPlayerError(error: PlaybackException) {
                                    uiState = buildConnectionErrorState()
                                }
                            }

                            resolvedController.addListener(listener)
                        },
                        ContextCompat.getMainExecutor(this@MainActivity)
                    )

                    onDispose {
                        MediaController.releaseFuture(controllerFuture)
                        mediaController = null
                    }
                }

                RadioScreen(
                    uiState = uiState,
                    onPlayPauseClick = {
                        val activeController = controller ?: return@RadioScreen

                        if (activeController.isPlaying) {
                            activeController.pause()
                        } else {
                            if (!hasUsableInternetConnection()) {
                                uiState = noInternetState()
                                return@RadioScreen
                            }

                            if (activeController.playbackState == Player.STATE_IDLE) {
                                activeController.prepare()
                            }

                            activeController.play()

                            uiState = uiState.copy(
                                isPlaying = false,
                                status = PlaybackStatus.CONNECTING,
                                statusText = "Verbinden\u2026",
                                errorDescription = null
                            )
                        }
                    },
                    onRetryClick = {
                        val activeController = controller ?: return@RadioScreen

                        if (!hasUsableInternetConnection()) {
                            uiState = noInternetState()
                            return@RadioScreen
                        }

                        activeController.stop()
                        activeController.prepare()
                        activeController.play()

                        uiState = uiState.copy(
                            isPlaying = false,
                            status = PlaybackStatus.CONNECTING,
                            statusText = "Verbinden\u2026",
                            errorDescription = null
                        )
                    },
                    onShareClick = {
                        shareStation()
                    },
                    onWebsiteClick = {
                        openWebsite()
                    },
                    onBackgroundPlaybackChange = { enabled ->
                        setBackgroundPlaybackEnabled(enabled)

                        if (enabled) {
                            requestNotificationPermissionIfNeeded()
                        }

                        uiState = uiState.copy(
                            backgroundPlaybackEnabled = enabled
                        )
                    }
                )
            }
        }
    }

    override fun onStop() {
        super.onStop()

        if (!isBackgroundPlaybackEnabled()) {
            mediaController?.pause()
            mediaController?.stop()
        }
    }

    private fun MediaController.toRadioUiState(): RadioUiState {
        val backgroundEnabled = isBackgroundPlaybackEnabled()

        return when {
            playbackState == Player.STATE_BUFFERING -> RadioUiState(
                isPlaying = false,
                status = PlaybackStatus.CONNECTING,
                statusText = "Verbinden\u2026",
                backgroundPlaybackEnabled = backgroundEnabled
            )

            isPlaying -> RadioUiState(
                isPlaying = true,
                status = PlaybackStatus.LIVE,
                statusText = "Live",
                backgroundPlaybackEnabled = backgroundEnabled
            )

            playbackState == Player.STATE_READY -> RadioUiState(
                isPlaying = false,
                status = PlaybackStatus.PAUSED,
                statusText = "Gepauzeerd",
                backgroundPlaybackEnabled = backgroundEnabled
            )

            playbackState == Player.STATE_IDLE -> RadioUiState(
                isPlaying = false,
                status = PlaybackStatus.PAUSED,
                statusText = "Gepauzeerd",
                backgroundPlaybackEnabled = backgroundEnabled
            )

            else -> RadioUiState(
                isPlaying = false,
                status = PlaybackStatus.CONNECTING,
                statusText = "Verbinden\u2026",
                backgroundPlaybackEnabled = backgroundEnabled
            )
        }
    }

    private fun noInternetState(): RadioUiState {
        return RadioUiState(
            isPlaying = false,
            status = PlaybackStatus.ERROR,
            statusText = "Geen internetverbinding",
            backgroundPlaybackEnabled = isBackgroundPlaybackEnabled(),
            errorDescription = "Controleer uw wifi of mobiele data en probeer opnieuw."
        )
    }

    private fun streamUnavailableState(): RadioUiState {
        return RadioUiState(
            isPlaying = false,
            status = PlaybackStatus.ERROR,
            statusText = "Stream tijdelijk niet bereikbaar",
            backgroundPlaybackEnabled = isBackgroundPlaybackEnabled(),
            errorDescription = "De radio-server reageert nu niet. Probeer het straks opnieuw."
        )
    }

    private fun buildConnectionErrorState(): RadioUiState {
        return if (hasUsableInternetConnection()) {
            streamUnavailableState()
        } else {
            noInternetState()
        }
    }

    private fun hasUsableInternetConnection(): Boolean {
        val connectivityManager =
            getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager

        val activeNetwork = connectivityManager.activeNetwork ?: return false
        val capabilities = connectivityManager.getNetworkCapabilities(activeNetwork) ?: return false

        return capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) &&
            capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)
    }

    private fun isBackgroundPlaybackEnabled(): Boolean {
        return getSharedPreferences(PREFS_NAME, MODE_PRIVATE)
            .getBoolean(KEY_BACKGROUND_PLAYBACK, false)
    }

    private fun setBackgroundPlaybackEnabled(enabled: Boolean) {
        getSharedPreferences(PREFS_NAME, MODE_PRIVATE)
            .edit()
            .putBoolean(KEY_BACKGROUND_PLAYBACK, enabled)
            .apply()
    }

    private fun requestNotificationPermissionIfNeeded() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) return

        val permissionGranted =
            checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED

        if (!permissionGranted) {
            notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
    }

    private fun shareStation() {
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(
                Intent.EXTRA_TEXT,
                "Luister live naar Eindtijd Gospel Radio \u2013 24 uur online Gospel Radio.\n$WEBSITE_URL"
            )
        }

        startActivity(Intent.createChooser(shareIntent, "Deel Eindtijd Gospel Radio"))
    }

    private fun openWebsite() {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(WEBSITE_URL))
        startActivity(intent)
    }
}
