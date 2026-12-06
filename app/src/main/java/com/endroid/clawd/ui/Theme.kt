package com.endroid.clawd.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Claude-inspired warm palette
val ClawdTerracotta = Color(0xFFD97757)
val ClawdAccent = Color(0xFFCC785C)
val ClawdCream = Color(0xFFFAF8F5)
val ClawdInk = Color(0xFF2C211C)
val ClawdMuted = Color(0xFF7A6A60)
val ClawdSurfaceDark = Color(0xFF1C1816)
val ClawdCardDark = Color(0xFF2A2420)

private val LightColors = lightColorScheme(
    primary = ClawdTerracotta,
    onPrimary = Color.White,
    secondary = ClawdAccent,
    onSecondary = Color.White,
    background = ClawdCream,
    onBackground = ClawdInk,
    surface = Color.White,
    onSurface = ClawdInk,
    surfaceVariant = Color(0xFFF0E8E0),
    onSurfaceVariant = ClawdMuted,
    outline = Color(0xFFE0D4C8),
)

private val DarkColors = darkColorScheme(
    primary = ClawdTerracotta,
    onPrimary = Color.White,
    secondary = ClawdAccent,
    onSecondary = Color.White,
    background = ClawdSurfaceDark,
    onBackground = Color(0xFFF5EDE6),
    surface = ClawdCardDark,
    onSurface = Color(0xFFF5EDE6),
    surfaceVariant = Color(0xFF3A322C),
    onSurfaceVariant = Color(0xFFC4B5A8),
    outline = Color(0xFF4A4038),
)

@Composable
fun ClawdTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        content = content,
    )
}
