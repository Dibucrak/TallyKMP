package com.tallykmp.app.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.tallykmp.app.resources.Res
import com.tallykmp.app.resources.fira_code_bold
import com.tallykmp.app.resources.fira_code_semibold
import com.tallykmp.app.resources.plus_jakarta_sans_regular
import com.tallykmp.app.resources.plus_jakarta_sans_semibold
import com.tallykmp.app.resources.rubik_bold
import com.tallykmp.app.resources.rubik_semibold
import org.jetbrains.compose.resources.Font

@Immutable
data class TallyTextStyles(
    val counterHero: TextStyle,
    val displayLg: TextStyle,
    val displayLgMobile: TextStyle,
    val headlineLg: TextStyle,
    val headlineMd: TextStyle,
    val titleMd: TextStyle,
    val bodyMd: TextStyle,
    val bodySm: TextStyle,
    val labelLg: TextStyle,
    val labelSm: TextStyle,
    val monoMd: TextStyle,
    val monoSm: TextStyle,
)

@Composable
fun rememberTallyFonts(): Triple<FontFamily, FontFamily, FontFamily> {
    val rubik = FontFamily(
        Font(Res.font.rubik_semibold, FontWeight.SemiBold),
        Font(Res.font.rubik_bold, FontWeight.Bold),
    )
    val jakarta = FontFamily(
        Font(Res.font.plus_jakarta_sans_regular, FontWeight.Normal),
        Font(Res.font.plus_jakarta_sans_semibold, FontWeight.SemiBold),
    )
    val firaCode = FontFamily(
        Font(Res.font.fira_code_semibold, FontWeight.SemiBold),
        Font(Res.font.fira_code_bold, FontWeight.Bold),
    )
    return Triple(rubik, jakarta, firaCode)
}

@Composable
fun rememberTallyTextStyles(): TallyTextStyles {
    val (rubik, jakarta, firaCode) = rememberTallyFonts()
    return TallyTextStyles(
        counterHero = TextStyle(
            fontFamily = firaCode,
            fontWeight = FontWeight.Bold,
            fontSize = 64.sp,
            lineHeight = 72.sp,
            letterSpacing = (-1.5).sp,
            fontFeatureSettings = "tnum",
        ),
        displayLg = TextStyle(
            fontFamily = rubik,
            fontWeight = FontWeight.Bold,
            fontSize = 40.sp,
            lineHeight = 48.sp,
            letterSpacing = (-0.5).sp,
        ),
        displayLgMobile = TextStyle(
            fontFamily = rubik,
            fontWeight = FontWeight.Bold,
            fontSize = 32.sp,
            lineHeight = 38.sp,
            letterSpacing = (-0.25).sp,
        ),
        headlineLg = TextStyle(
            fontFamily = rubik,
            fontWeight = FontWeight.SemiBold,
            fontSize = 28.sp,
            lineHeight = 34.sp,
            letterSpacing = (-0.25).sp,
        ),
        headlineMd = TextStyle(
            fontFamily = rubik,
            fontWeight = FontWeight.SemiBold,
            fontSize = 22.sp,
            lineHeight = 28.sp,
            letterSpacing = 0.sp,
            fontFeatureSettings = "tnum",
        ),
        titleMd = TextStyle(
            fontFamily = jakarta,
            fontWeight = FontWeight.SemiBold,
            fontSize = 16.sp,
            lineHeight = 22.sp,
            letterSpacing = 0.sp,
        ),
        bodyMd = TextStyle(
            fontFamily = jakarta,
            fontWeight = FontWeight.Normal,
            fontSize = 15.sp,
            lineHeight = 22.sp,
            letterSpacing = 0.sp,
        ),
        bodySm = TextStyle(
            fontFamily = jakarta,
            fontWeight = FontWeight.Normal,
            fontSize = 13.sp,
            lineHeight = 18.sp,
            letterSpacing = 0.sp,
            fontFeatureSettings = "tnum",
        ),
        labelLg = TextStyle(
            fontFamily = jakarta,
            fontWeight = FontWeight.SemiBold,
            fontSize = 15.sp,
            lineHeight = 20.sp,
            letterSpacing = 0.1.sp,
        ),
        labelSm = TextStyle(
            fontFamily = jakarta,
            fontWeight = FontWeight.SemiBold,
            fontSize = 12.sp,
            lineHeight = 16.sp,
            letterSpacing = 0.3.sp,
            fontFeatureSettings = "tnum",
        ),
        monoMd = TextStyle(
            fontFamily = firaCode,
            fontWeight = FontWeight.SemiBold,
            fontSize = 15.sp,
            lineHeight = 20.sp,
            letterSpacing = 0.sp,
            fontFeatureSettings = "tnum",
        ),
        monoSm = TextStyle(
            fontFamily = firaCode,
            fontWeight = FontWeight.SemiBold,
            fontSize = 12.sp,
            lineHeight = 16.sp,
            letterSpacing = 0.3.sp,
            fontFeatureSettings = "tnum",
        ),
    )
}

fun TallyTextStyles.toMaterialTypography(): Typography = Typography(
    displayLarge = displayLg,
    displayMedium = displayLgMobile,
    headlineLarge = headlineLg,
    headlineMedium = headlineMd,
    titleMedium = titleMd,
    bodyLarge = bodyMd,
    bodyMedium = bodyMd,
    bodySmall = bodySm,
    labelLarge = labelLg,
    labelSmall = labelSm,
)
