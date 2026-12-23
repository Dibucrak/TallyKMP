package com.tallykmp.app.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

// Light Palette — TallyKMP (DESIGN.md)
val LightPrimary = Color(0xFF95002A)
val LightOnPrimary = Color(0xFFFFFFFF)
val LightPrimaryContainer = Color(0xFFBE123C)
val LightOnPrimaryContainer = Color(0xFFFFD0D2)
val LightSecondary = Color(0xFF006398)
val LightOnSecondary = Color(0xFFFFFFFF)
val LightSecondaryContainer = Color(0xFF5BB8FE)
val LightOnSecondaryContainer = Color(0xFF00476E)
val LightTertiary = Color(0xFF00524B)
val LightOnTertiary = Color(0xFFFFFFFF)
val LightTertiaryContainer = Color(0xFF006C63)
val LightOnTertiaryContainer = Color(0xFF97EADE)
val LightError = Color(0xFFBA1A1A)
val LightOnError = Color(0xFFFFFFFF)
val LightErrorContainer = Color(0xFFFFDAD6)
val LightOnErrorContainer = Color(0xFF93000A)
val LightBackground = Color(0xFFFCF9F9)
val LightOnBackground = Color(0xFF1B1B1C)
val LightSurface = Color(0xFFFCF9F9)
val LightSurfaceDim = Color(0xFFDCD9D9)
val LightSurfaceBright = Color(0xFFFCF9F9)
val LightSurfaceContainerLowest = Color(0xFFFFFFFF)
val LightSurfaceContainerLow = Color(0xFFF6F3F3)
val LightSurfaceContainer = Color(0xFFF0EDED)
val LightSurfaceContainerHigh = Color(0xFFEAE7E7)
val LightSurfaceContainerHighest = Color(0xFFE4E2E2)
val LightOnSurface = Color(0xFF1B1B1C)
val LightSurfaceVariant = Color(0xFFFFDADB)
val LightOnSurfaceVariant = Color(0xFF5B4041)
val LightOutline = Color(0xFF8F6F70)
val LightOutlineVariant = Color(0xFFE3BDBF)
val LightInverseSurface = Color(0xFF303031)
val LightInverseOnSurface = Color(0xFFF3F0F0)
val LightInversePrimary = Color(0xFFFFB2B7)

// Dark Palette — TallyKMP (DESIGN.md)
val DarkPrimary = Color(0xFFFFB2B7)
val DarkOnPrimary = Color(0xFF67001B)
val DarkPrimaryContainer = Color(0xFFBE123C)
val DarkOnPrimaryContainer = Color(0xFFFFD0D2)
val DarkSecondary = Color(0xFF93CCFF)
val DarkOnSecondary = Color(0xFF003351)
val DarkSecondaryContainer = Color(0xFF3198DC)
val DarkOnSecondaryContainer = Color(0xFF001221)
val DarkTertiary = Color(0xFF82D5CA)
val DarkOnTertiary = Color(0xFF003732)
val DarkTertiaryContainer = Color(0xFF006C63)
val DarkOnTertiaryContainer = Color(0xFF97EADE)
val DarkError = Color(0xFFFFB4AB)
val DarkOnError = Color(0xFF690005)
val DarkErrorContainer = Color(0xFF93000A)
val DarkOnErrorContainer = Color(0xFFFFDAD6)
val DarkBackground = Color(0xFF131314)
val DarkOnBackground = Color(0xFFE4E2E2)
val DarkSurface = Color(0xFF131314)
val DarkSurfaceDim = Color(0xFF131314)
val DarkSurfaceBright = Color(0xFF393939)
val DarkSurfaceContainerLowest = Color(0xFF0E0E0F)
val DarkSurfaceContainerLow = Color(0xFF1B1B1C)
val DarkSurfaceContainer = Color(0xFF1F2020)
val DarkSurfaceContainerHigh = Color(0xFF2A2A2A)
val DarkSurfaceContainerHighest = Color(0xFF353535)
val DarkOnSurface = Color(0xFFE4E2E2)
val DarkSurfaceVariant = Color(0xFF5B4041)
val DarkOnSurfaceVariant = Color(0xFFE3BDBF)
val DarkOutline = Color(0xFFAA888A)
val DarkOutlineVariant = Color(0xFF5B4041)
val DarkInverseSurface = Color(0xFFE4E2E2)
val DarkInverseOnSurface = Color(0xFF303031)
val DarkInversePrimary = Color(0xFFBB0F3A)

val TallyLightColorScheme = lightColorScheme(
    primary = LightPrimary,
    onPrimary = LightOnPrimary,
    primaryContainer = LightPrimaryContainer,
    onPrimaryContainer = LightOnPrimaryContainer,
    secondary = LightSecondary,
    onSecondary = LightOnSecondary,
    secondaryContainer = LightSecondaryContainer,
    onSecondaryContainer = LightOnSecondaryContainer,
    tertiary = LightTertiary,
    onTertiary = LightOnTertiary,
    tertiaryContainer = LightTertiaryContainer,
    onTertiaryContainer = LightOnTertiaryContainer,
    error = LightError,
    onError = LightOnError,
    errorContainer = LightErrorContainer,
    onErrorContainer = LightOnErrorContainer,
    background = LightBackground,
    onBackground = LightOnBackground,
    surface = LightSurface,
    onSurface = LightOnSurface,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightOnSurfaceVariant,
    outline = LightOutline,
    outlineVariant = LightOutlineVariant,
    inverseSurface = LightInverseSurface,
    inverseOnSurface = LightInverseOnSurface,
    inversePrimary = LightInversePrimary,
    surfaceDim = LightSurfaceDim,
    surfaceBright = LightSurfaceBright,
    surfaceContainerLowest = LightSurfaceContainerLowest,
    surfaceContainerLow = LightSurfaceContainerLow,
    surfaceContainer = LightSurfaceContainer,
    surfaceContainerHigh = LightSurfaceContainerHigh,
    surfaceContainerHighest = LightSurfaceContainerHighest,
)

val TallyDarkColorScheme = darkColorScheme(
    primary = DarkPrimary,
    onPrimary = DarkOnPrimary,
    primaryContainer = DarkPrimaryContainer,
    onPrimaryContainer = DarkOnPrimaryContainer,
    secondary = DarkSecondary,
    onSecondary = DarkOnSecondary,
    secondaryContainer = DarkSecondaryContainer,
    onSecondaryContainer = DarkOnSecondaryContainer,
    tertiary = DarkTertiary,
    onTertiary = DarkOnTertiary,
    tertiaryContainer = DarkTertiaryContainer,
    onTertiaryContainer = DarkOnTertiaryContainer,
    error = DarkError,
    onError = DarkOnError,
    errorContainer = DarkErrorContainer,
    onErrorContainer = DarkOnErrorContainer,
    background = DarkBackground,
    onBackground = DarkOnBackground,
    surface = DarkSurface,
    onSurface = DarkOnSurface,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkOnSurfaceVariant,
    outline = DarkOutline,
    outlineVariant = DarkOutlineVariant,
    inverseSurface = DarkInverseSurface,
    inverseOnSurface = DarkInverseOnSurface,
    inversePrimary = DarkInversePrimary,
    surfaceDim = DarkSurfaceDim,
    surfaceBright = DarkSurfaceBright,
    surfaceContainerLowest = DarkSurfaceContainerLowest,
    surfaceContainerLow = DarkSurfaceContainerLow,
    surfaceContainer = DarkSurfaceContainer,
    surfaceContainerHigh = DarkSurfaceContainerHigh,
    surfaceContainerHighest = DarkSurfaceContainerHighest,
)

@Immutable
data class TallyExtendedColors(
    val cardSurface: Color,
    val controlSurface: Color,
    val inputSurface: Color,
    val progressActiveFill: Color,
    val navActiveBackground: Color,
    val subtleDivider: Color,
)

val LightTallyExtendedColors = TallyExtendedColors(
    cardSurface = LightSurfaceContainerLowest,
    controlSurface = LightSurfaceContainerLow,
    inputSurface = LightSurfaceContainerLow,
    progressActiveFill = LightPrimaryContainer,
    navActiveBackground = LightSurfaceVariant.copy(alpha = 0.60f),
    subtleDivider = LightOutlineVariant.copy(alpha = 0.60f),
)

val DarkTallyExtendedColors = TallyExtendedColors(
    cardSurface = DarkSurfaceContainerLow,
    controlSurface = DarkSurfaceContainer,
    inputSurface = DarkSurfaceContainerHigh,
    progressActiveFill = DarkPrimary,
    navActiveBackground = DarkSurfaceVariant.copy(alpha = 0.60f),
    subtleDivider = DarkOutlineVariant.copy(alpha = 0.60f),
)
