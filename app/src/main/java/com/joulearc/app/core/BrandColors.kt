package com.joulearc.app.core

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// The app's own palette: the cyan of the launcher icon's battery symbol on near-black surfaces
// tinted with the same hue (dark teal containers). One accent color, the rest neutral.
// Used unless "Use system colors" is on (Settings). The gauges do not use it: their colors
// come from statusPalette() (core/Tone.kt).

val JouleArcLightColors: ColorScheme = lightColorScheme(
    primary = Color(0xFF006A8A),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFC5EBFA),
    onPrimaryContainer = Color(0xFF001F2B),
    inversePrimary = Color(0xFF5CC8FF),
    secondary = Color(0xFF4A6370),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFCDE6F2),
    onSecondaryContainer = Color(0xFF051E28),
    tertiary = Color(0xFF5B6770),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFDFE8EE),
    onTertiaryContainer = Color(0xFF161F25),
    background = Color(0xFFF6FAFC),
    onBackground = Color(0xFF171C1F),
    surface = Color(0xFFF6FAFC),
    onSurface = Color(0xFF171C1F),
    surfaceVariant = Color(0xFFDBE4E9),
    onSurfaceVariant = Color(0xFF3F484D),
    surfaceTint = Color(0xFF006A8A),
    inverseSurface = Color(0xFF2C3134),
    inverseOnSurface = Color(0xFFEDF1F4),
    outline = Color(0xFF70797E),
    outlineVariant = Color(0xFFBFC8CD),
    surfaceBright = Color(0xFFF6FAFC),
    surfaceDim = Color(0xFFD6DBDE),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFF0F4F7),
    surfaceContainer = Color(0xFFEAEFF1),
    surfaceContainerHigh = Color(0xFFE4E9EC),
    surfaceContainerHighest = Color(0xFFDEE3E6),
)

val JouleArcDarkColors: ColorScheme = darkColorScheme(
    primary = Color(0xFF5CC8FF),
    onPrimary = Color(0xFF00344A),
    primaryContainer = Color(0xFF123644),
    onPrimaryContainer = Color(0xFFC8EEFF),
    inversePrimary = Color(0xFF006A8A),
    secondary = Color(0xFFA9BCC8),
    onSecondary = Color(0xFF1C2E38),
    secondaryContainer = Color(0xFF2B3F4A),
    onSecondaryContainer = Color(0xFFD2E5F0),
    tertiary = Color(0xFFB3C2CC),
    onTertiary = Color(0xFF1F2B33),
    tertiaryContainer = Color(0xFF34424B),
    onTertiaryContainer = Color(0xFFDFE8EE),
    background = Color(0xFF0B0F12),
    onBackground = Color(0xFFE1E6E9),
    surface = Color(0xFF0B0F12),
    onSurface = Color(0xFFE1E6E9),
    surfaceVariant = Color(0xFF3A4449),
    onSurfaceVariant = Color(0xFFBFC8CD),
    surfaceTint = Color(0xFF5CC8FF),
    inverseSurface = Color(0xFFE1E6E9),
    inverseOnSurface = Color(0xFF2B3135),
    outline = Color(0xFF899298),
    outlineVariant = Color(0xFF3A4449),
    surfaceBright = Color(0xFF2A3236),
    surfaceDim = Color(0xFF0B0F12),
    surfaceContainerLowest = Color(0xFF070A0C),
    surfaceContainerLow = Color(0xFF101518),
    surfaceContainer = Color(0xFF151B1F),
    surfaceContainerHigh = Color(0xFF1C2327),
    surfaceContainerHighest = Color(0xFF262E33),
)
