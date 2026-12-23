package com.tallykmp.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Flag
import androidx.compose.material.icons.outlined.SportsEsports
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.tallykmp.app.ui.components.TallyCircleIconButton
import com.tallykmp.app.ui.components.TallyTextInput
import com.tallykmp.app.ui.components.TallyThemeToggleButton
import com.tallykmp.app.ui.components.tallyClickableWithScale
import com.tallykmp.app.ui.theme.TallyDimens
import com.tallykmp.app.ui.theme.TallyTheme

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CreateCounterScreen(
    isDark: Boolean,
    onToggleTheme: () -> Unit,
    onCancel: () -> Unit,
    onCreate: (title: String, goal: Int, step: Int) -> Unit,
) {
    val colorScheme = MaterialTheme.colorScheme
    val ext = TallyTheme.extendedColors
    val radii = TallyTheme.radii
    val isGaming = TallyTheme.isGaming

    var title by remember { mutableStateOf("") }
    var goalText by remember { mutableStateOf("10") }
    var selectedStep by remember { mutableStateOf(1) }

    val parsedGoal = goalText.toIntOrNull()
    val canSubmit = title.trim().isNotEmpty() && parsedGoal != null && parsedGoal in 1..99_999

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorScheme.surface)
            .statusBarsPadding()
            .navigationBarsPadding()
            .imePadding()
            .padding(horizontal = TallyDimens.PageMargin, vertical = TallyDimens.GutterMd),
        verticalArrangement = Arrangement.SpaceBetween,
    ) {
        // Contextual Task Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = TallyDimens.GutterXs),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(TallyDimens.GutterSm),
            ) {
                TallyCircleIconButton(
                    icon = Icons.AutoMirrored.Outlined.ArrowBack,
                    contentDescription = "Volver a contadores",
                    onClick = onCancel,
                )
                Text(
                    text = "Nuevo contador",
                    style = TallyTheme.typography.headlineMd,
                    color = colorScheme.onSurface,
                )
            }

            TallyThemeToggleButton(
                isDark = isDark,
                onToggle = onToggleTheme,
            )
        }

        // Main Form
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(vertical = TallyDimens.GutterLg),
            verticalArrangement = Arrangement.spacedBy(TallyDimens.GutterLg),
        ) {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(radii.lg),
                color = ext.cardSurface,
                border = BorderStroke(1.dp, colorScheme.outlineVariant),
            ) {
                Column(
                    modifier = Modifier.padding(TallyDimens.GutterLg),
                    verticalArrangement = Arrangement.spacedBy(TallyDimens.GutterLg),
                ) {
                    // Gaming Quest Header (shown only in Gaming HUD style)
                    if (isGaming) {
                        Column(verticalArrangement = Arrangement.spacedBy(TallyDimens.GutterSm)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Row(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(radii.sm))
                                        .background(colorScheme.primary.copy(alpha = 0.15f))
                                        .padding(horizontal = 8.dp, vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.SportsEsports,
                                        contentDescription = null,
                                        tint = colorScheme.primary,
                                        modifier = Modifier.size(14.dp),
                                    )
                                    Text(
                                        text = "NUEVA MISIÓN",
                                        style = TallyTheme.typography.labelSm,
                                        color = colorScheme.primary,
                                    )
                                }

                                Text(
                                    text = "+50 XP AL COMPLETAR",
                                    style = TallyTheme.typography.monoSm,
                                    color = colorScheme.secondary,
                                )
                            }
                            HorizontalDivider(thickness = 1.dp, color = ext.subtleDivider)
                        }
                    }

                    // Counter Title Input
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "¿Qué quieres contar?",
                            style = TallyTheme.typography.labelSm,
                            color = colorScheme.onSurfaceVariant,
                        )
                        TallyTextInput(
                            value = title,
                            onValueChange = { title = it },
                            placeholder = "Ej. Vasos de agua hoy, flexiones...",
                        )
                        Text(
                            text = "Será el título visible en tu lista y pantalla de toque.",
                            style = TallyTheme.typography.bodySm,
                            color = colorScheme.onSurfaceVariant,
                        )
                    }

                    // Goal Target Input + Presets
                    Column(verticalArrangement = Arrangement.spacedBy(TallyDimens.GutterSm)) {
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = "Meta objetivo",
                                style = TallyTheme.typography.labelSm,
                                color = colorScheme.onSurfaceVariant,
                            )
                            TallyTextInput(
                                value = goalText,
                                onValueChange = { input ->
                                    goalText = input.filter { it.isDigit() }.take(5)
                                },
                                placeholder = "10",
                                leadingIcon = Icons.Outlined.Flag,
                                textStyle = TallyTheme.typography.monoMd,
                                keyboardType = KeyboardType.Number,
                            )
                        }

                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Text(
                                text = "Sugerencias:",
                                style = TallyTheme.typography.bodySm,
                                color = colorScheme.onSurfaceVariant,
                                modifier = Modifier
                                    .align(Alignment.CenterVertically)
                                    .padding(end = 2.dp),
                            )
                            listOf(10, 25, 50, 100).forEach { preset ->
                                val isPresetSelected = parsedGoal == preset
                                Surface(
                                    modifier = Modifier.tallyClickableWithScale {
                                        goalText = preset.toString()
                                    },
                                    shape = CircleShape,
                                    color = if (isPresetSelected) colorScheme.surfaceVariant else colorScheme.surfaceContainer,
                                    border = BorderStroke(
                                        width = 1.dp,
                                        color = if (isPresetSelected) colorScheme.primary else colorScheme.outlineVariant,
                                    ),
                                ) {
                                    Text(
                                        text = preset.toString(),
                                        style = TallyTheme.typography.monoSm,
                                        color = colorScheme.onSurface,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                    )
                                }
                            }
                        }
                    }

                    // Increment Step Selector
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "Incremento por toque",
                            style = TallyTheme.typography.labelSm,
                            color = colorScheme.onSurfaceVariant,
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(TallyDimens.GutterSm),
                        ) {
                            listOf(1, 5, 10).forEach { stepOption ->
                                val active = selectedStep == stepOption
                                Surface(
                                    modifier = Modifier
                                        .weight(1f)
                                        .tallyClickableWithScale { selectedStep = stepOption },
                                    shape = RoundedCornerShape(radii.md),
                                    color = if (active) colorScheme.primary else ext.controlSurface,
                                    border = if (active) null else BorderStroke(1.dp, colorScheme.outlineVariant),
                                ) {
                                    Box(
                                        modifier = Modifier.padding(vertical = 10.dp),
                                        contentAlignment = Alignment.Center,
                                    ) {
                                        Text(
                                            text = "+$stepOption",
                                            style = TallyTheme.typography.monoMd,
                                            color = if (active) colorScheme.onPrimary else colorScheme.onSurface,
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Bottom Action Dock
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = TallyDimens.GutterXs),
            verticalArrangement = Arrangement.spacedBy(TallyDimens.GutterSm),
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .tallyClickableWithScale(
                        enabled = canSubmit,
                        pressedScale = 0.98f,
                        onClick = {
                            val validGoal = parsedGoal
                            if (canSubmit && validGoal != null) {
                                onCreate(title.trim(), validGoal, selectedStep)
                            }
                        },
                    ),
                shape = RoundedCornerShape(radii.xl),
                color = if (canSubmit) colorScheme.primary else colorScheme.primary.copy(alpha = 0.45f),
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = TallyDimens.GutterLg, vertical = 16.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = "Crear contador",
                        style = TallyTheme.typography.labelLg,
                        color = colorScheme.onPrimary,
                    )
                }
            }

            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .tallyClickableWithScale(onClick = onCancel),
                shape = RoundedCornerShape(radii.xl),
                color = ext.controlSurface,
                border = BorderStroke(1.dp, colorScheme.outlineVariant),
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = TallyDimens.GutterLg, vertical = 12.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = "Cancelar",
                        style = TallyTheme.typography.labelLg,
                        color = colorScheme.onSurface,
                    )
                }
            }
        }
    }
}
