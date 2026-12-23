package com.tallykmp.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.dp
import com.tallykmp.app.model.ThemeMode

object TallyDimens {
    val GutterXs = 4.dp
    val GutterSm = 8.dp
    val GutterMd = 16.dp
    val GutterLg = 24.dp
    val GutterXl = 32.dp
    val Section = 40.dp
    val PageMargin = 20.dp

    val RadiusSm = 6.dp
    val RadiusMd = 12.dp
    val RadiusLg = 16.dp
    val RadiusXl = 20.dp
}

val TallyShapes = Shapes(
    extraSmall = RoundedCornerShape(TallyDimens.RadiusSm),
    small = RoundedCornerShape(TallyDimens.RadiusSm),
    medium = RoundedCornerShape(TallyDimens.RadiusMd),
    large = RoundedCornerShape(TallyDimens.RadiusLg),
    extraLarge = RoundedCornerShape(TallyDimens.RadiusXl),
)

val LocalTallyColors = staticCompositionLocalOf { LightTallyExtendedColors }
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
}

@Composable
fun TallyKmpTheme(
    themeMode: ThemeMode,
    content: @Composable () -> Unit,
) {
    val isDark = when (themeMode) {
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
    }
    val colorScheme = if (isDark) TallyDarkColorScheme else TallyLightColorScheme
    val extendedColors = if (isDark) DarkTallyExtendedColors else LightTallyExtendedColors
    val textStyles = rememberTallyTextStyles()

    CompositionLocalProvider(
        LocalTallyColors provides extendedColors,
        LocalTallyTypography provides textStyles,
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = textStyles.toMaterialTypography(),
            shapes = TallyShapes,
            content = content,
        )
    }
}
