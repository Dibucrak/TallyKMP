package com.tallykmp.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Celebration
import androidx.compose.material.icons.outlined.Contrast
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.LightMode
import androidx.compose.material.icons.outlined.Palette
import androidx.compose.material.icons.outlined.SportsEsports
import androidx.compose.material.icons.outlined.Vibration
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.tallykmp.app.model.AppSettings
import com.tallykmp.app.model.InterfaceStyle
import com.tallykmp.app.model.ThemeMode
import com.tallykmp.app.ui.components.MainTab
import com.tallykmp.app.ui.components.TallyBottomNavBar
import com.tallykmp.app.ui.components.TallyCheckbox
import com.tallykmp.app.ui.components.TallyThemeToggleButton
import com.tallykmp.app.ui.components.tallyClickableWithScale
import com.tallykmp.app.ui.theme.TallyDimens
import com.tallykmp.app.ui.theme.TallyTheme

@Composable
fun SettingsScreen(
    settings: AppSettings,
    isDark: Boolean,
    onToggleTheme: () -> Unit,
    onSelectInterfaceStyle: (InterfaceStyle) -> Unit,
    onSelectThemeMode: (ThemeMode) -> Unit,
    onToggleHapticFeedback: (Boolean) -> Unit,
    onToggleGoalReachedAlert: (Boolean) -> Unit,
    onSelectTab: (MainTab) -> Unit,
) {
    val colorScheme = MaterialTheme.colorScheme
    val ext = TallyTheme.extendedColors
    val radii = TallyTheme.radii

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorScheme.surface),
    ) {
        // Top App Bar
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(colorScheme.surface)
                .statusBarsPadding(),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = TallyDimens.PageMargin, vertical = TallyDimens.GutterMd),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Ajustes",
                        style = TallyTheme.typography.headlineMd,
                        color = colorScheme.onSurface,
                    )
                    Text(
                        text = "Apariencia y respuesta táctil",
                        style = TallyTheme.typography.bodySm,
                        color = colorScheme.onSurfaceVariant,
                    )
                }

                TallyThemeToggleButton(
                    isDark = isDark,
                    onToggle = onToggleTheme,
                )
            }
            HorizontalDivider(thickness = 1.dp, color = ext.subtleDivider)
        }

        // Main Settings Content
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = TallyDimens.PageMargin, vertical = TallyDimens.GutterMd),
            verticalArrangement = Arrangement.spacedBy(TallyDimens.GutterLg),
        ) {
            // Interface Style Selector (Clásico vs Gaming HUD)
            Column(verticalArrangement = Arrangement.spacedBy(TallyDimens.GutterSm)) {
                Text(
                    text = "Estilo de interfaz",
                    style = TallyTheme.typography.labelSm,
                    color = colorScheme.onSurfaceVariant,
                )

                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(radii.lg),
                    color = ext.cardSurface,
                    border = BorderStroke(1.dp, colorScheme.outlineVariant),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(TallyDimens.GutterMd),
                        horizontalArrangement = Arrangement.spacedBy(TallyDimens.GutterSm),
                    ) {
                        SettingsChoiceTile(
                            label = "Clásico",
                            icon = Icons.Outlined.Palette,
                            selected = settings.interfaceStyle == InterfaceStyle.CLASSIC,
                            onClick = { onSelectInterfaceStyle(InterfaceStyle.CLASSIC) },
                            modifier = Modifier.weight(1f),
                        )
                        SettingsChoiceTile(
                            label = "Gaming HUD",
                            icon = Icons.Outlined.SportsEsports,
                            selected = settings.interfaceStyle == InterfaceStyle.GAMING,
                            onClick = { onSelectInterfaceStyle(InterfaceStyle.GAMING) },
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
            }

            // Color Mode Selector Section
            Column(verticalArrangement = Arrangement.spacedBy(TallyDimens.GutterSm)) {
                Text(
                    text = "Modo de color",
                    style = TallyTheme.typography.labelSm,
                    color = colorScheme.onSurfaceVariant,
                )

                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(radii.lg),
                    color = ext.cardSurface,
                    border = BorderStroke(1.dp, colorScheme.outlineVariant),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(TallyDimens.GutterMd),
                        horizontalArrangement = Arrangement.spacedBy(TallyDimens.GutterSm),
                    ) {
                        SettingsChoiceTile(
                            label = "Claro",
                            icon = Icons.Outlined.LightMode,
                            selected = settings.themeMode == ThemeMode.LIGHT,
                            onClick = { onSelectThemeMode(ThemeMode.LIGHT) },
                            modifier = Modifier.weight(1f),
                        )
                        SettingsChoiceTile(
                            label = "Oscuro",
                            icon = Icons.Outlined.DarkMode,
                            selected = settings.themeMode == ThemeMode.DARK,
                            onClick = { onSelectThemeMode(ThemeMode.DARK) },
                            modifier = Modifier.weight(1f),
                        )
                        SettingsChoiceTile(
                            label = "Sistema",
                            icon = Icons.Outlined.Contrast,
                            selected = settings.themeMode == ThemeMode.SYSTEM,
                            onClick = { onSelectThemeMode(ThemeMode.SYSTEM) },
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
            }

            // Feedback Preferences Section
            Column(verticalArrangement = Arrangement.spacedBy(TallyDimens.GutterSm)) {
                Text(
                    text = "Interacción al contar",
                    style = TallyTheme.typography.labelSm,
                    color = colorScheme.onSurfaceVariant,
                )

                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(radii.lg),
                    color = ext.cardSurface,
                    border = BorderStroke(1.dp, colorScheme.outlineVariant),
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        SettingsToggleRow(
                            icon = Icons.Outlined.Vibration,
                            iconTint = colorScheme.primary,
                            title = "Vibración háptica",
                            subtitle = "Pulso suave en cada toque",
                            checked = settings.hapticFeedbackEnabled,
                            onCheckedChange = onToggleHapticFeedback,
                        )
                        HorizontalDivider(thickness = 1.dp, color = ext.subtleDivider)
                        SettingsToggleRow(
                            icon = Icons.Outlined.Celebration,
                            iconTint = colorScheme.tertiary,
                            title = "Aviso al cumplir meta",
                            subtitle = "Vibración doble al llegar al 100%",
                            checked = settings.goalReachedAlertEnabled,
                            onCheckedChange = onToggleGoalReachedAlert,
                        )
                    }
                }
            }
        }

        // Bottom Navigation Bar
        TallyBottomNavBar(
            selectedTab = MainTab.SETTINGS,
            onSelectTab = onSelectTab,
        )
    }
}

@Composable
private fun SettingsChoiceTile(
    label: String,
    icon: ImageVector,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colorScheme = MaterialTheme.colorScheme
    val ext = TallyTheme.extendedColors
    val radii = TallyTheme.radii

    Surface(
        modifier = modifier.tallyClickableWithScale(onClick = onClick),
        shape = RoundedCornerShape(radii.md),
        color = if (selected) colorScheme.primary else ext.controlSurface,
        border = if (selected) null else BorderStroke(1.dp, colorScheme.outlineVariant),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = TallyDimens.GutterSm, vertical = TallyDimens.GutterMd),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (selected) colorScheme.onPrimary else colorScheme.onSurface,
                modifier = Modifier.size(20.dp),
            )
            Text(
                text = label,
                style = TallyTheme.typography.labelSm,
                color = if (selected) colorScheme.onPrimary else colorScheme.onSurface,
            )
        }
    }
}

@Composable
private fun SettingsToggleRow(
    icon: ImageVector,
    iconTint: Color,
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) {
    val colorScheme = MaterialTheme.colorScheme

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onCheckedChange(!checked) }
            .padding(TallyDimens.GutterMd),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Row(
            modifier = Modifier
                .weight(1f)
                .padding(end = TallyDimens.GutterMd),
            horizontalArrangement = Arrangement.spacedBy(TallyDimens.GutterMd),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier.size(22.dp),
            )
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = title,
                    style = TallyTheme.typography.titleMd,
                    color = colorScheme.onSurface,
                )
                Text(
                    text = subtitle,
                    style = TallyTheme.typography.bodySm,
                    color = colorScheme.onSurfaceVariant,
                )
            }
        }

        TallyCheckbox(
            checked = checked,
            onCheckedChange = onCheckedChange,
        )
    }
}
