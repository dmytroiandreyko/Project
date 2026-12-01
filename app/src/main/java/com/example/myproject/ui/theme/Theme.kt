package com.example.myproject.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Immutable
data class ExtendedColors(
    val favorite: Color,
    val imageScrim: Color,
    val onImage: Color
)

@Immutable
data class Spacing(
    val none: Dp = 0.dp,
    val xs: Dp = 4.dp,
    val sm: Dp = 8.dp,
    val md: Dp = 12.dp,
    val lg: Dp = 16.dp,
    val xl: Dp = 24.dp,
    val xxl: Dp = 32.dp
)

@Immutable
data class Sizes(
    val cardImage: Dp = 188.dp,
    val heroImage: Dp = 300.dp,
    val heroImageCompact: Dp = 200.dp,
    val sheetOverlap: Dp = 28.dp,
    val stateIcon: Dp = 36.dp,
    val stateIconBadge: Dp = 80.dp,
    val placeholderIcon: Dp = 48.dp
)

private val LightExtended = ExtendedColors(
    favorite = Poppy,
    imageScrim = Color(0xCC0A1622),
    onImage = Color(0xFFFFFFFF)
)

private val DarkExtended = ExtendedColors(
    favorite = PoppyLight,
    imageScrim = Color(0xE60A0A08),
    onImage = Color(0xFFF4F0E9)
)

val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

private val LocalExtendedColors = staticCompositionLocalOf { LightExtended }
private val LocalSpacing = staticCompositionLocalOf { Spacing() }
private val LocalSizes = staticCompositionLocalOf { Sizes() }

val MaterialTheme.extendedColors: ExtendedColors
    @Composable @ReadOnlyComposable get() = LocalExtendedColors.current

val MaterialTheme.spacing: Spacing
    @Composable @ReadOnlyComposable get() = LocalSpacing.current

val MaterialTheme.sizes: Sizes
    @Composable @ReadOnlyComposable get() = LocalSizes.current

@Composable
fun AppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    CompositionLocalProvider(
        LocalExtendedColors provides if (darkTheme) DarkExtended else LightExtended,
        LocalSpacing provides Spacing(),
        LocalSizes provides Sizes()
    ) {
        MaterialTheme(
            colorScheme = if (darkTheme) DarkColors else LightColors,
            typography = AppTypography,
            shapes = AppShapes,
            content = content
        )
    }
}
