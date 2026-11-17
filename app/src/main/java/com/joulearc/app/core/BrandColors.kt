package com.joulearc.app.core

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// The app's own palette, taken from the launcher icon: the deep blue of its background and the
// cyan and ice-white of its battery symbol. Used unless "Use system colors" is on (Settings).

val JouleArcLightColors: ColorScheme = lightColorScheme(
    primary = Color(0xFF1B34C4),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFDDE3FF),
    onPrimaryContainer = Color(0xFF000F5C),
    inversePrimary = Color(0xFFB8C3FF),
    secondary = Color(0xFF006B8F),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFC4EAFF),
    onSecondaryContainer = Color(0xFF001F2D),
    tertiary = Color(0xFF5A53A8),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFE4DFFF),
    onTertiaryContainer = Color(0xFF150F5E),
    background = Color(0xFFF9F9FF),
    onBackground = Color(0xFF1A1B24),
    surface = Color(0xFFF9F9FF),
    onSurface = Color(0xFF1A1B24),
    surfaceVariant = Color(0xFFE2E1EC),
    onSurfaceVariant = Color(0xFF45464F),
    surfaceTint = Color(0xFF1B34C4),
    inverseSurface = Color(0xFF2F3039),
    inverseOnSurface = Color(0xFFF0F0FA),
    outline = Color(0xFF767680),
    outlineVariant = Color(0xFFC6C5D0),
    surfaceBright = Color(0xFFF9F9FF),
    surfaceDim = Color(0xFFD9D9E2),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFF3F3FB),
    surfaceContainer = Color(0xFFEDEDF6),
    surfaceContainerHigh = Color(0xFFE7E7F0),
    surfaceContainerHighest = Color(0xFFE1E2EA),
)

val JouleArcDarkColors: ColorScheme = darkColorScheme(
    primary = Color(0xFF5CC8FF),
    onPrimary = Color(0xFF00344A),
    primaryContainer = Color(0xFF1B2FA8),
    onPrimaryContainer = Color(0xFFDDE3FF),
    inversePrimary = Color(0xFF1B34C4),
    secondary = Color(0xFFB8C3FF),
    onSecondary = Color(0xFF1A2B8A),
    secondaryContainer = Color(0xFF31419F),
    onSecondaryContainer = Color(0xFFDDE3FF),
    tertiary = Color(0xFFC9BEFF),
    onTertiary = Color(0xFF2E2477),
    tertiaryContainer = Color(0xFF453C8E),
    onTertiaryContainer = Color(0xFFE4DFFF),
    background = Color(0xFF0C0E1C),
    onBackground = Color(0xFFE3E4F2),
    surface = Color(0xFF0C0E1C),
    onSurface = Color(0xFFE3E4F2),
    surfaceVariant = Color(0xFF43465A),
    onSurfaceVariant = Color(0xFFC5C6D8),
    surfaceTint = Color(0xFF5CC8FF),
    inverseSurface = Color(0xFFE3E4F2),
    inverseOnSurface = Color(0xFF2E3042),
    outline = Color(0xFF8F90A3),
    outlineVariant = Color(0xFF43465A),
    surfaceBright = Color(0xFF32354B),
    surfaceDim = Color(0xFF0C0E1C),
    surfaceContainerLowest = Color(0xFF070914),
    surfaceContainerLow = Color(0xFF121426),
    surfaceContainer = Color(0xFF171A2E),
    surfaceContainerHigh = Color(0xFF212439),
    surfaceContainerHighest = Color(0xFF2C2F45),
)
