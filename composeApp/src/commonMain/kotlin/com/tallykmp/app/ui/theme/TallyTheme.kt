package com.tallykmp.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.tallykmp.app.model.InterfaceStyle
import com.tallykmp.app.model.ThemeMode

object TallyDimens {
    val GutterXs = 4.dp
    val GutterSm = 8.dp
    val GutterMd = 16.dp
    val GutterLg = 24.dp
    val GutterXl = 32.dp
    val Section = 40.dp
    val PageMargin = 20.dp
}

@Immutable
data class TallyRadii(
    val sm: Dp,
    val md: Dp,
    val lg: Dp,
    val xl: Dp,
)

val ClassicTallyRadii = TallyRadii(
    sm = 6.dp,
    md = 12.dp,
    lg = 16.dp,
    xl = 20.dp,
)

val GamingTallyRadii = TallyRadii(
    sm = 4.dp,
    md = 8.dp,
    lg = 12.dp,
    xl = 14.dp,
)

@Immutable
data class TallyMotion(
    val tapPressDurationMs: Int,
    val progressFillDurationMs: Int,
)

val ClassicTallyMotion = TallyMotion(
    tapPressDurationMs = 90,
    progressFillDurationMs = 220,
)

val GamingTallyMotion = TallyMotion(
    tapPressDurationMs = 80,
    progressFillDurationMs = 200,
)

val LocalTallyColors = staticCompositionLocalOf { ClassicLightExtendedColors }
val LocalTallyRadii = staticCompositionLocalOf { ClassicTallyRadii }
val LocalTallyMotion = staticCompositionLocalOf { ClassicTallyMotion }
val LocalTallyInterfaceStyle = staticCompositionLocalOf { InterfaceStyle.CLASSIC }
val LocalTallyTypography = staticCompositionLocalOf<TallyTextStyles> {
    error("TallyTextStyles not provided")
}

object TallyTheme {
    val extendedColors: TallyExtendedColors
        @Composable
        @ReadOnlyComposable
        get() = LocalTallyColors.current

    val typography: TallyTextStyles
        @Composable
        @ReadOnlyComposable
        get() = LocalTallyTypography.current

    val radii: TallyRadii
        @Composable
        @ReadOnlyComposable
        get() = LocalTallyRadii.current

    val motion: TallyMotion
        @Composable
        @ReadOnlyComposable
        get() = LocalTallyMotion.current

    val interfaceStyle: InterfaceStyle
        @Composable
        @ReadOnlyComposable
        get() = LocalTallyInterfaceStyle.current

    val isGaming: Boolean
        @Composable
        @ReadOnlyComposable
        get() = LocalTallyInterfaceStyle.current == InterfaceStyle.GAMING
}

@Composable
fun TallyKmpTheme(
    interfaceStyle: InterfaceStyle,
    themeMode: ThemeMode,
    content: @Composable () -> Unit,
) {
    val isDark = when (themeMode) {
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
    }

    val colorScheme = when (interfaceStyle) {
        InterfaceStyle.CLASSIC -> if (isDark) ClassicDarkColorScheme else ClassicLightColorScheme
        InterfaceStyle.GAMING -> if (isDark) GamingDarkColorScheme else GamingLightColorScheme
    }
    val extendedColors = when (interfaceStyle) {
        InterfaceStyle.CLASSIC -> if (isDark) ClassicDarkExtendedColors else ClassicLightExtendedColors
        InterfaceStyle.GAMING -> if (isDark) GamingDarkExtendedColors else GamingLightExtendedColors
    }
    val radii = when (interfaceStyle) {
        InterfaceStyle.CLASSIC -> ClassicTallyRadii
        InterfaceStyle.GAMING -> GamingTallyRadii
    }
    val motion = when (interfaceStyle) {
        InterfaceStyle.CLASSIC -> ClassicTallyMotion
        InterfaceStyle.GAMING -> GamingTallyMotion
    }
    val shapes = Shapes(
        extraSmall = RoundedCornerShape(radii.sm),
        small = RoundedCornerShape(radii.sm),
        medium = RoundedCornerShape(radii.md),
        large = RoundedCornerShape(radii.lg),
        extraLarge = RoundedCornerShape(radii.xl),
    )
    val textStyles = rememberTallyTextStyles(interfaceStyle)

    CompositionLocalProvider(
        LocalTallyColors provides extendedColors,
        LocalTallyTypography provides textStyles,
        LocalTallyRadii provides radii,
        LocalTallyMotion provides motion,
        LocalTallyInterfaceStyle provides interfaceStyle,
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = textStyles.toMaterialTypography(),
            shapes = shapes,
            content = content,
        )
    }
}
