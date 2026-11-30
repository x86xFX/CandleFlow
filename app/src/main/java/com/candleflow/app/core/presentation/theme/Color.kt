package com.candleflow.app.core.presentation.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

val TradeLossLight = Color(0xFFB7534B)
val TradeLossDark = Color(0xFFE4877A)

val TopBarLabelDark = Color(0xFF76837E)
val TopBarLabelLight = Color(0xFFA4B3AB)

internal val CandleFlowLightColorScheme = lightColorScheme(
    primary = Color(0xFF08775F),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFE6F3ED),
    onPrimaryContainer = Color(0xFF07523F),
    secondary = Color(0xFF41695B),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFE4EEE7),
    onSecondaryContainer = Color(0xFF254A3D),
    tertiary = Color(0xFF6E6454),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFF1EAD9),
    onTertiaryContainer = Color(0xFF4D4334),
    background = Color(0xFFF7F8F5),
    onBackground = Color(0xFF162522),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF162522),
    surfaceVariant = Color(0xFFEFF2EE),
    onSurfaceVariant = Color(0xFF56655D),
    outline = Color(0xFF9BAAA1),
    outlineVariant = Color(0xFFE4E9E4),
    error = TradeLossLight,
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFE9E5),
    onErrorContainer = Color(0xFF802F2A),
    inverseSurface = Color(0xFF25352E),
    inverseOnSurface = Color(0xFFF1F6F0),
    inversePrimary = Color(0xFF65D0A9),
    surfaceTint = Color(0xFF08775F),
)

internal val CandleFlowDarkColorScheme = darkColorScheme(
    primary = Color(0xFF65D0A9),
    onPrimary = Color(0xFF003827),
    primaryContainer = Color(0xFF213D32),
    onPrimaryContainer = Color(0xFFB9EBD1),
    secondary = Color(0xFFADCDB8),
    onSecondary = Color(0xFF203D2E),
    secondaryContainer = Color(0xFF304E3E),
    onSecondaryContainer = Color(0xFFD0E9D7),
    tertiary = Color(0xFFD4C7AD),
    onTertiary = Color(0xFF3B3325),
    tertiaryContainer = Color(0xFF514835),
    onTertiaryContainer = Color(0xFFF1E4C9),
    background = Color(0xFF101816),
    onBackground = Color(0xFFEEF4ED),
    surface = Color(0xFF192320),
    onSurface = Color(0xFFEEF4ED),
    surfaceVariant = Color(0xFF25332D),
    onSurfaceVariant = Color(0xFFB4C3B9),
    outline = Color(0xFF68796F),
    outlineVariant = Color(0xFF2B3A34),
    error = TradeLossDark,
    onError = Color(0xFF410E0B),
    errorContainer = Color(0xFF612820),
    onErrorContainer = Color(0xFFFFDAD3),
    inverseSurface = Color(0xFFE3EBE2),
    inverseOnSurface = Color(0xFF1B2922),
    inversePrimary = Color(0xFF08775F),
    surfaceTint = Color(0xFF65D0A9),
)