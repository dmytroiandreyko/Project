package com.example.myproject.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

val Ink = Color(0xFF1F4E79)
val InkDeep = Color(0xFF0A2540)
val InkLight = Color(0xFFA2C9F2)
val InkMist = Color(0xFFD3E4F8)
val InkNight = Color(0xFF16406A)

val Ochre = Color(0xFF8A5A00)
val OchreBright = Color(0xFFF2B04B)
val OchreCream = Color(0xFFFFDDB0)
val OchreDeep = Color(0xFF2C1700)
val OchreNight = Color(0xFF634100)

val Pine = Color(0xFF2E6B4F)
val PineLight = Color(0xFF98D5B3)
val PineMist = Color(0xFFB4F1CE)
val PineDeep = Color(0xFF002113)
val PineNight = Color(0xFF145239)

val Poppy = Color(0xFFC62828)
val PoppyLight = Color(0xFFFF8A80)

val LightColors = lightColorScheme(
    primary = Ink,
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = InkMist,
    onPrimaryContainer = InkDeep,
    inversePrimary = InkLight,
    secondary = Ochre,
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = OchreCream,
    onSecondaryContainer = OchreDeep,
    tertiary = Pine,
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = PineMist,
    onTertiaryContainer = PineDeep,
    background = Color(0xFFFBF8F3),
    onBackground = Color(0xFF1C1B19),
    surface = Color(0xFFFBF8F3),
    onSurface = Color(0xFF1C1B19),
    surfaceVariant = Color(0xFFE9E2D6),
    onSurfaceVariant = Color(0xFF4D473D),
    surfaceTint = Ink,
    inverseSurface = Color(0xFF31302C),
    inverseOnSurface = Color(0xFFF4F0E9),
    error = Color(0xFFBA1A1A),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF410002),
    outline = Color(0xFF7E776B),
    outlineVariant = Color(0xFFCFC6B8),
    scrim = Color(0xFF000000),
    surfaceBright = Color(0xFFFBF8F3),
    surfaceDim = Color(0xFFDCD8D1),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFF6F2EC),
    surfaceContainer = Color(0xFFF0ECE5),
    surfaceContainerHigh = Color(0xFFEAE6DF),
    surfaceContainerHighest = Color(0xFFE5E1DA)
)

val DarkColors = darkColorScheme(
    primary = InkLight,
    onPrimary = Color(0xFF003256),
    primaryContainer = InkNight,
    onPrimaryContainer = InkMist,
    inversePrimary = Ink,
    secondary = OchreBright,
    onSecondary = Color(0xFF452B00),
    secondaryContainer = OchreNight,
    onSecondaryContainer = OchreCream,
    tertiary = PineLight,
    onTertiary = Color(0xFF003824),
    tertiaryContainer = PineNight,
    onTertiaryContainer = PineMist,
    background = Color(0xFF15140F),
    onBackground = Color(0xFFE8E2D9),
    surface = Color(0xFF15140F),
    onSurface = Color(0xFFE8E2D9),
    surfaceVariant = Color(0xFF4D473D),
    onSurfaceVariant = Color(0xFFCFC6B8),
    surfaceTint = InkLight,
    inverseSurface = Color(0xFFE8E2D9),
    inverseOnSurface = Color(0xFF31302C),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6),
    outline = Color(0xFF989082),
    outlineVariant = Color(0xFF4D473D),
    scrim = Color(0xFF000000),
    surfaceBright = Color(0xFF3B3A35),
    surfaceDim = Color(0xFF15140F),
    surfaceContainerLowest = Color(0xFF0F0E0B),
    surfaceContainerLow = Color(0xFF1D1C18),
    surfaceContainer = Color(0xFF21201C),
    surfaceContainerHigh = Color(0xFF2B2A26),
    surfaceContainerHighest = Color(0xFF363531)
)
