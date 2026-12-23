package com.tallykmp.app.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.tallykmp.app.model.InterfaceStyle
import com.tallykmp.app.resources.Res
import com.tallykmp.app.resources.chakra_petch_bold
import com.tallykmp.app.resources.chakra_petch_semibold
import com.tallykmp.app.resources.fira_code_bold
import com.tallykmp.app.resources.fira_code_semibold
import com.tallykmp.app.resources.jetbrains_mono_bold
import com.tallykmp.app.resources.jetbrains_mono_semibold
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
fun rememberTallyTextStyles(interfaceStyle: InterfaceStyle): TallyTextStyles {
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
    val chakraPetch = FontFamily(
        Font(Res.font.chakra_petch_semibold, FontWeight.SemiBold),
        Font(Res.font.chakra_petch_bold, FontWeight.Bold),
    )
    val jetbrainsMono = FontFamily(
        Font(Res.font.jetbrains_mono_semibold, FontWeight.SemiBold),
        Font(Res.font.jetbrains_mono_bold, FontWeight.Bold),
    )

    return when (interfaceStyle) {
        InterfaceStyle.CLASSIC -> TallyTextStyles(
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

        InterfaceStyle.GAMING -> TallyTextStyles(
            counterHero = TextStyle(
                fontFamily = jetbrainsMono,
                fontWeight = FontWeight.Bold,
                fontSize = 56.sp,
                lineHeight = 64.sp,
                letterSpacing = (-1.0).sp,
                fontFeatureSettings = "tnum",
            ),
            displayLg = TextStyle(
                fontFamily = chakraPetch,
                fontWeight = FontWeight.Bold,
                fontSize = 40.sp,
                lineHeight = 48.sp,
                letterSpacing = (-0.5).sp,
            ),
            displayLgMobile = TextStyle(
                fontFamily = jetbrainsMono,
                fontWeight = FontWeight.Bold,
                fontSize = 32.sp,
                lineHeight = 38.sp,
                letterSpacing = (-0.5).sp,
            ),
            headlineLg = TextStyle(
                fontFamily = chakraPetch,
                fontWeight = FontWeight.Bold,
                fontSize = 28.sp,
                lineHeight = 34.sp,
                letterSpacing = 0.sp,
            ),
            headlineMd = TextStyle(
                fontFamily = chakraPetch,
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp,
                lineHeight = 28.sp,
                letterSpacing = 0.sp,
                fontFeatureSettings = "tnum",
            ),
            titleMd = TextStyle(
                fontFamily = chakraPetch,
                fontWeight = FontWeight.SemiBold,
                fontSize = 16.sp,
                lineHeight = 22.sp,
                letterSpacing = 0.2.sp,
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
                fontFamily = chakraPetch,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                lineHeight = 20.sp,
                letterSpacing = 0.4.sp,
            ),
            labelSm = TextStyle(
                fontFamily = chakraPetch,
                fontWeight = FontWeight.SemiBold,
                fontSize = 12.sp,
                lineHeight = 16.sp,
                letterSpacing = 0.5.sp,
                fontFeatureSettings = "tnum",
            ),
            monoMd = TextStyle(
                fontFamily = jetbrainsMono,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                lineHeight = 20.sp,
                letterSpacing = 0.sp,
                fontFeatureSettings = "tnum",
            ),
            monoSm = TextStyle(
                fontFamily = jetbrainsMono,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                lineHeight = 16.sp,
                letterSpacing = 0.3.sp,
                fontFeatureSettings = "tnum",
            ),
        )
    }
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
