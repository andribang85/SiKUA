package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = EmeraldGreenPrimary,
    secondary = ElegantGold,
    tertiary = EmeraldGreenSecondary,
    background = DarkBackground,
    surface = DarkSurface,
    onPrimary = Color.Black,
    onSecondary = Color.Black,
    onBackground = DarkOnBackground,
    onSurface = DarkOnSurface,
    primaryContainer = IslamicDarkSurface,
    onPrimaryContainer = DarkOnPrimary
)

private val LightColorScheme = lightColorScheme(
    primary = EmeraldGreenPrimary,
    secondary = ElegantGold,
    tertiary = EmeraldGreenSecondary,
    background = LightBackground,
    surface = LightSurface,
    onPrimary = Color.White,
    onSecondary = Color.Black,
    onBackground = LightOnBackground,
    onSurface = LightOnSurface,
    primaryContainer = MintPastelExtra,
    onPrimaryContainer = EmeraldGreenPrimary
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Keep branding consistent by defaulting to brand palette rather than device pastel
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
