package com.eindtijdgospelradio.app

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Brush
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.eindtijdgospelradio.app.ui.theme.DeepNavy
import com.eindtijdgospelradio.app.ui.theme.BorderBlue
import com.eindtijdgospelradio.app.ui.theme.Gold
import com.eindtijdgospelradio.app.ui.theme.GoldSoft
import com.eindtijdgospelradio.app.ui.theme.PanelNavy
import com.eindtijdgospelradio.app.ui.theme.PlayerBlue
import com.eindtijdgospelradio.app.ui.theme.SkySoft
import com.eindtijdgospelradio.app.ui.theme.WarmPanel

@Composable
fun RadioScreen(
    uiState: RadioUiState,
    onPlayPauseClick: () -> Unit,
    onRetryClick: () -> Unit,
    onShareClick: () -> Unit,
    onWebsiteClick: () -> Unit,
    onBackgroundPlaybackChange: (Boolean) -> Unit
) {
    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(DeepNavy, SkySoft, PanelNavy)
                )
            )
    ) {
        val verySmall = maxHeight < 680.dp
        val compact = maxHeight < 760.dp
        val contentPadding = if (verySmall) 12.dp else 18.dp
        val logoSize = when {
            verySmall -> 64.dp
            compact -> 82.dp
            else -> 104.dp
        }
        val sectionGap = when {
            verySmall -> 7.dp
            compact -> 10.dp
            else -> 14.dp
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = contentPadding, vertical = contentPadding)
                .widthIn(max = 460.dp)
                .align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(sectionGap, Alignment.CenterVertically)
        ) {
            BrandHeader(
                isLive = uiState.status == PlaybackStatus.LIVE,
                compact = compact,
                logoSize = logoSize
            )

            StationCard(
                uiState = uiState,
                compact = compact,
                verySmall = verySmall,
                onPlayPauseClick = onPlayPauseClick,
                onRetryClick = onRetryClick
            )

            BackgroundPlaybackSetting(
                enabled = uiState.backgroundPlaybackEnabled,
                compact = compact,
                verySmall = verySmall,
                onEnabledChange = onBackgroundPlaybackChange
            )

            ActionButtons(
                compact = compact,
                onShareClick = onShareClick,
                onWebsiteClick = onWebsiteClick
            )
        }
    }
}

@Composable
private fun BrandHeader(
    isLive: Boolean,
    compact: Boolean,
    logoSize: Dp
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.eindtijd_logo),
            contentDescription = "Eindtijd Gospel Radio logo",
            contentScale = ContentScale.Fit,
            modifier = Modifier.size(logoSize)
        )

        Spacer(modifier = Modifier.height(if (compact) 5.dp else 8.dp))

        LiveBadge(isLive = isLive, compact = compact)

        Spacer(modifier = Modifier.height(if (compact) 5.dp else 8.dp))

        Text(
            text = "Eindtijd Gospel Radio",
            style = if (compact) {
                MaterialTheme.typography.titleLarge
            } else {
                MaterialTheme.typography.headlineSmall
            },
            color = Gold,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        Text(
            text = "24 uur online Gospel Radio",
            style = MaterialTheme.typography.bodyMedium,
            color = GoldSoft,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun LiveBadge(
    isLive: Boolean,
    compact: Boolean
) {
    Surface(
        color = if (isLive) Gold else PanelNavy,
        contentColor = if (isLive) PanelNavy else Gold,
        shape = RoundedCornerShape(999.dp),
        border = BorderStroke(1.dp, GoldSoft)
    ) {
        Text(
            modifier = Modifier.padding(
                horizontal = if (compact) 12.dp else 14.dp,
                vertical = if (compact) 5.dp else 6.dp
            ),
            text = if (isLive) "\u25CF LIVE" else "LIVE RADIO",
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun StationCard(
    uiState: RadioUiState,
    compact: Boolean,
    verySmall: Boolean,
    onPlayPauseClick: () -> Unit,
    onRetryClick: () -> Unit
) {
    val cardShape = RoundedCornerShape(if (compact) 20.dp else 24.dp)
    val playButtonSize = when {
        verySmall -> 72.dp
        compact -> 84.dp
        else -> 96.dp
    }
    val playIconSize = when {
        verySmall -> 46.dp
        compact -> 54.dp
        else -> 60.dp
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = if (compact) 5.dp else 8.dp,
                shape = cardShape
            ),
        color = PlayerBlue,
        shape = cardShape,
        border = BorderStroke(1.dp, BorderBlue)
    ) {
        Column(
            modifier = Modifier.padding(
                horizontal = if (compact) 16.dp else 20.dp,
                vertical = if (compact) 14.dp else 18.dp
            ),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = uiState.statusText,
                style = if (compact) {
                    MaterialTheme.typography.titleMedium
                } else {
                    MaterialTheme.typography.titleLarge
                },
                color = when (uiState.status) {
                    PlaybackStatus.LIVE -> Gold
                    PlaybackStatus.CONNECTING -> GoldSoft
                    PlaybackStatus.PAUSED -> MaterialTheme.colorScheme.onSurface
                    PlaybackStatus.ERROR -> MaterialTheme.colorScheme.error
                },
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center
            )

            if (uiState.status == PlaybackStatus.CONNECTING) {
                Spacer(modifier = Modifier.height(if (verySmall) 5.dp else 8.dp))

                CircularProgressIndicator(
                    color = Gold,
                    strokeWidth = 3.dp,
                    modifier = Modifier.size(if (verySmall) 22.dp else 26.dp)
                )
            }

            Spacer(modifier = Modifier.height(if (verySmall) 8.dp else 12.dp))

            FilledIconButton(
                modifier = Modifier.size(playButtonSize),
                onClick = onPlayPauseClick,
                shape = CircleShape,
                colors = IconButtonDefaults.filledIconButtonColors(
                    containerColor = Gold,
                    contentColor = PanelNavy
                )
            ) {
                Icon(
                    modifier = Modifier.size(playIconSize),
                    imageVector = if (uiState.isPlaying) {
                        Icons.Rounded.Pause
                    } else {
                        Icons.Rounded.PlayArrow
                    },
                    contentDescription = if (uiState.isPlaying) {
                        "Pauzeer radio"
                    } else {
                        "Luister live"
                    }
                )
            }

            Spacer(modifier = Modifier.height(if (verySmall) 5.dp else 8.dp))

            Text(
                text = if (uiState.isPlaying) "Pauzeer" else "Luister live",
                style = MaterialTheme.typography.titleMedium,
                color = Gold,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            if (uiState.status == PlaybackStatus.ERROR) {
                Spacer(modifier = Modifier.height(if (verySmall) 5.dp else 8.dp))

                Text(
                    text = uiState.errorDescription ?: "Probeer opnieuw.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )

                TextButton(onClick = onRetryClick) {
                    Icon(
                        imageVector = Icons.Rounded.Refresh,
                        contentDescription = null
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Opnieuw verbinden")
                }
            } else if (!verySmall) {
                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = if (uiState.isPlaying) {
                        "U luistert nu live"
                    } else {
                        "Tik om live te luisteren"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
private fun BackgroundPlaybackSetting(
    enabled: Boolean,
    compact: Boolean,
    verySmall: Boolean,
    onEnabledChange: (Boolean) -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = WarmPanel,
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, GoldSoft.copy(alpha = 0.28f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = if (compact) 13.dp else 16.dp,
                    vertical = if (compact) 10.dp else 13.dp
                ),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = "Doorgaan op achtergrond",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.SemiBold
                )

                if (!verySmall) {
                    Spacer(modifier = Modifier.height(2.dp))

                    Text(
                        text = "Blijft spelen wanneer u de app sluit of het scherm uitzet.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            Switch(
                checked = enabled,
                onCheckedChange = onEnabledChange,
                colors = SwitchDefaults.colors(
                    checkedThumbColor = DeepNavy,
                    checkedTrackColor = Gold,
                    uncheckedThumbColor = GoldSoft,
                    uncheckedTrackColor = BorderBlue
                )
            )
        }
    }
}

@Composable
private fun ActionButtons(
    compact: Boolean,
    onShareClick: () -> Unit,
    onWebsiteClick: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        SecondaryActionButton(
            text = "Deel",
            compact = compact,
            onClick = onShareClick
        ) {
            Icon(
                imageVector = Icons.Rounded.Share,
                contentDescription = null
            )
        }

        SecondaryActionButton(
            text = "Website",
            compact = compact,
            onClick = onWebsiteClick
        ) {
            Icon(
                imageVector = Icons.Rounded.Language,
                contentDescription = null
            )
        }
    }
}

@Composable
private fun RowScope.SecondaryActionButton(
    text: String,
    compact: Boolean,
    onClick: () -> Unit,
    icon: @Composable () -> Unit
) {
    OutlinedButton(
        modifier = Modifier
            .weight(1f)
            .height(if (compact) 42.dp else 46.dp),
        onClick = onClick,
        border = BorderStroke(1.dp, BorderBlue),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.outlinedButtonColors(
            contentColor = Gold
        )
    ) {
        icon()
        Spacer(modifier = Modifier.width(7.dp))
        Text(text)
    }
}
