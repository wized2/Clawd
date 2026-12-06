package com.endroid.clawd.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// Claude-inspired warm editorial palette
val ClawdTerracotta = Color(0xFFD87656)
val ClawdAccent = Color(0xFFCC785C)
val ClawdTerracottaDeep = Color(0xFFB85C40)
val ClawdCream = Color(0xFFFAF7F2)
val ClawdCreamSoft = Color(0xFFF3EDE6)
val ClawdInk = Color(0xFF2A211C)
val ClawdMuted = Color(0xFF7A6B62)
val ClawdSurfaceDark = Color(0xFF161210)
val ClawdCardDark = Color(0xFF241E1A)
val ClawdElevatedDark = Color(0xFF2E2722)

private val LightColors = lightColorScheme(
    primary = ClawdTerracotta,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFE4D6),
    onPrimaryContainer = ClawdTerracottaDeep,
    secondary = ClawdAccent,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFF5E6DC),
    onSecondaryContainer = Color(0xFF5C4034),
    background = ClawdCream,
    onBackground = ClawdInk,
    surface = Color.White,
    onSurface = ClawdInk,
    surfaceVariant = ClawdCreamSoft,
    onSurfaceVariant = ClawdMuted,
    outline = Color(0xFFE5D9CE),
    outlineVariant = Color(0xFFF0E6DC),
)

private val DarkColors = darkColorScheme(
    primary = ClawdTerracotta,
    onPrimary = Color.White,
    primaryContainer = Color(0xFF5C3228),
    onPrimaryContainer = Color(0xFFFFD7C4),
    secondary = Color(0xFFE0A58C),
    onSecondary = Color(0xFF3A2218),
    secondaryContainer = Color(0xFF4A342C),
    onSecondaryContainer = Color(0xFFF0D8CC),
    background = ClawdSurfaceDark,
    onBackground = Color(0xFFF6EEE6),
    surface = ClawdCardDark,
    onSurface = Color(0xFFF6EEE6),
    surfaceVariant = ClawdElevatedDark,
    onSurfaceVariant = Color(0xFFC8B8AC),
    outline = Color(0xFF4A4038),
    outlineVariant = Color(0xFF3A322C),
)

private val ClawdTypography = Typography(
    displaySmall = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 32.sp,
        lineHeight = 38.sp,
        letterSpacing = (-0.5).sp,
    ),
    headlineMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 26.sp,
        lineHeight = 32.sp,
        letterSpacing = (-0.3).sp,
    ),
    titleLarge = TextStyle(
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp,
        lineHeight = 26.sp,
    ),
    titleMedium = TextStyle(
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
        lineHeight = 22.sp,
        letterSpacing = 0.1.sp,
    ),
    bodyLarge = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
    ),
    bodyMedium = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp,
    ),
    bodySmall = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp,
    ),
    labelLarge = TextStyle(
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        letterSpacing = 0.2.sp,
    ),
    labelMedium = TextStyle(
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        letterSpacing = 0.3.sp,
    ),
    labelSmall = TextStyle(
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        letterSpacing = 0.3.sp,
    ),
)

@Composable
fun ClawdTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = ClawdTypography,
        content = content,
    )
}
