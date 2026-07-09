package com.eindtijdgospelradio.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val AppColorScheme = lightColorScheme(
    primary = Gold,
    onPrimary = PanelNavy,
    background = DeepNavy,
    onBackground = GospelWhite,
    surface = PanelNavy,
    onSurface = GospelWhite,
    onSurfaceVariant = GospelMuted,
    secondary = GoldSoft,
    error = ErrorRed
)

@Composable
fun EindtijdGospelRadioTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = AppColorScheme,
        typography = AppTypography,
        content = content
    )
}
