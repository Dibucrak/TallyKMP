package com.tallykmp.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.AddCircleOutline
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Flag
import androidx.compose.material.icons.outlined.Remove
import androidx.compose.material.icons.outlined.RestartAlt
import androidx.compose.material.icons.outlined.SportsEsports
import androidx.compose.material.icons.outlined.SwapHoriz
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
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.tallykmp.app.model.CounterItem
import com.tallykmp.app.ui.components.CounterSwitcherDialog
import com.tallykmp.app.ui.components.EditCounterDialog
import com.tallykmp.app.ui.components.GoalStatusBadge
import com.tallykmp.app.ui.components.TallyBackPillButton
import com.tallykmp.app.ui.components.TallyCircleIconButton
import com.tallykmp.app.ui.components.TallyProgressBar
import com.tallykmp.app.ui.components.TallyThemeToggleButton
import com.tallykmp.app.ui.components.tallyClickableWithScale
import com.tallykmp.app.ui.theme.TallyDimens
import com.tallykmp.app.ui.theme.TallyTheme

@Composable
fun ActiveCounterScreen(
    counter: CounterItem,
    allCounters: List<CounterItem>,
    sessionCombo: Int,
    isDark: Boolean,
    onBackToList: () -> Unit,
    onToggleTheme: () -> Unit,
    onNavigateCreate: () -> Unit,
    onSelectCounter: (String) -> Unit,
    onIncrement: () -> Unit,
    onIncrementBy: (Int) -> Unit,
    onDecrement: () -> Unit,
    onReset: () -> Unit,
    onUpdateCounter: (title: String, goal: Int, step: Int) -> Unit,
    onDeleteCounter: () -> Unit,
) {
    val colorScheme = MaterialTheme.colorScheme
    val ext = TallyTheme.extendedColors
    val radii = TallyTheme.radii
    val isGaming = TallyTheme.isGaming

    var showEditModal by remember { mutableStateOf(false) }
    var showSwitcherModal by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorScheme.surface)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = TallyDimens.PageMargin, vertical = TallyDimens.GutterMd),
        verticalArrangement = Arrangement.SpaceBetween,
    ) {
        // Top App Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = TallyDimens.GutterXs),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            TallyBackPillButton(
                label = "Contadores",
                onClick = onBackToList,
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(TallyDimens.GutterSm),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                TallyCircleIconButton(
                    icon = Icons.Outlined.SwapHoriz,
                    contentDescription = "Cambiar de contador",
                    onClick = { showSwitcherModal = true },
                )
                TallyThemeToggleButton(
                    isDark = isDark,
                    onToggle = onToggleTheme,
                )
                TallyCircleIconButton(
                    icon = Icons.Outlined.Add,
                    contentDescription = "Crear nuevo contador",
                    onClick = onNavigateCreate,
                )
            }
        }

        // Main Hero Counter Card (centered in middle region)
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentAlignment = Alignment.Center,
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
                    // Gaming HUD Mission Bar (shown only in Gaming HUD style)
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
                                        text = if (counter.isGoalReached) "MISIÓN COMPLETADA" else "MISIÓN ACTIVA",
                                        style = TallyTheme.typography.labelSm,
                                        color = colorScheme.primary,
                                    )
                                }

                                Text(
                                    text = "COMBO x$sessionCombo · +${counter.count * 10} XP",
                                    style = TallyTheme.typography.monoSm,
                                    color = colorScheme.secondary,
                                )
                            }
                            HorizontalDivider(thickness = 1.dp, color = ext.subtleDivider)
                        }
                    }

                    // Counter Title & Goal Header
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top,
                    ) {
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .padding(end = TallyDimens.GutterMd),
                            verticalArrangement = Arrangement.spacedBy(TallyDimens.GutterXs),
                        ) {
                            Text(
                                text = counter.title,
                                style = TallyTheme.typography.headlineLg,
                                color = colorScheme.onSurface,
                            )
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Flag,
                                    contentDescription = null,
                                    tint = colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(16.dp),
                                )
                                Text(
                                    text = "Meta: ${counter.goal}",
                                    style = TallyTheme.typography.bodySm,
                                    color = colorScheme.onSurfaceVariant,
                                )
                            }
                        }

                        // Edit Pill Button
                        Surface(
                            modifier = Modifier.tallyClickableWithScale { showEditModal = true },
                            shape = CircleShape,
                            color = colorScheme.surfaceContainer,
                            border = BorderStroke(1.dp, colorScheme.outlineVariant),
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Edit,
                                    contentDescription = null,
                                    tint = colorScheme.secondary,
                                    modifier = Modifier.size(14.dp),
                                )
                                Text(
                                    text = "Editar",
                                    style = TallyTheme.typography.labelSm,
                                    color = colorScheme.secondary,
                                )
                            }
                        }
                    }

                    // Giant Counter Readout + Status Badge
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = TallyDimens.GutterMd),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(TallyDimens.GutterSm),
                    ) {
                        Row(
                            verticalAlignment = Alignment.Bottom,
                            horizontalArrangement = Arrangement.spacedBy(TallyDimens.GutterSm),
                        ) {
                            Text(
                                text = counter.count.toString(),
                                style = TallyTheme.typography.counterHero,
                                color = colorScheme.onSurface,
                                modifier = Modifier.alignByBaseline(),
                            )
                            Text(
                                text = "/ ${counter.goal}",
                                style = TallyTheme.typography.headlineMd,
                                color = colorScheme.onSurfaceVariant,
                                modifier = Modifier.alignByBaseline(),
                            )
                        }

                        GoalStatusBadge(counter = counter)
                    }

                    // Progress Bar Section
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(TallyDimens.GutterXs),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = "Progreso",
                                style = TallyTheme.typography.labelSm,
                                color = colorScheme.onSurfaceVariant,
                            )
                            Text(
                                text = "${counter.progressPercent}%",
                                style = TallyTheme.typography.monoMd,
                                color = if (counter.isGoalReached) colorScheme.tertiary else colorScheme.primary,
                            )
                        }
                        TallyProgressBar(
                            progress = counter.progressFraction,
                            isGoalReached = counter.isGoalReached,
                            height = 12.dp,
                        )
                    }
                }
            }
        }

        // Bottom Thumb-Zone Controls
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = TallyDimens.GutterXs),
            verticalArrangement = Arrangement.spacedBy(TallyDimens.GutterMd),
        ) {
            // Secondary Row: -step and Reset
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(TallyDimens.GutterMd),
            ) {
                val canDecrement = counter.count > 0
                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .alpha(if (canDecrement) 1f else 0.4f)
                        .tallyClickableWithScale(
                            enabled = canDecrement,
                            onClick = onDecrement,
                        ),
                    shape = RoundedCornerShape(radii.xl),
                    color = ext.controlSurface,
                    border = BorderStroke(1.dp, colorScheme.outlineVariant),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = TallyDimens.GutterMd, vertical = 14.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Remove,
                            contentDescription = null,
                            tint = colorScheme.onSurface,
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(modifier = Modifier.size(TallyDimens.GutterSm))
                        Text(
                            text = "Restar ${counter.step}",
                            style = TallyTheme.typography.labelLg,
                            color = colorScheme.onSurface,
                        )
                    }
                }

                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .tallyClickableWithScale(onClick = onReset),
                    shape = RoundedCornerShape(radii.xl),
                    color = ext.controlSurface,
                    border = BorderStroke(1.dp, colorScheme.outlineVariant),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = TallyDimens.GutterMd, vertical = 14.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.RestartAlt,
                            contentDescription = null,
                            tint = colorScheme.onSurface,
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(modifier = Modifier.size(TallyDimens.GutterSm))
                        Text(
                            text = "Reiniciar",
                            style = TallyTheme.typography.labelLg,
                            color = colorScheme.onSurface,
                        )
                    }
                }
            }

            // Quick Multi-Increment Row: +2, +5, +10
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(TallyDimens.GutterSm),
            ) {
                listOf(2, 5, 10).forEach { quickAdd ->
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .tallyClickableWithScale { onIncrementBy(quickAdd) },
                        shape = RoundedCornerShape(radii.xl),
                        color = ext.controlSurface,
                        border = BorderStroke(1.dp, colorScheme.outlineVariant),
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = TallyDimens.GutterMd, vertical = 10.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                text = "+$quickAdd",
                                style = TallyTheme.typography.monoMd,
                                color = colorScheme.primary,
                            )
                        }
                    }
                }
            }

            // Primary Giant Tap Button (+step)
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 116.dp)
                    .tallyClickableWithScale(
                        pressedScale = 0.97f,
                        onClick = onIncrement,
                    ),
                shape = RoundedCornerShape(radii.xl),
                color = colorScheme.primary,
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(TallyDimens.GutterLg),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(TallyDimens.GutterSm),
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.AddCircleOutline,
                            contentDescription = null,
                            tint = colorScheme.onPrimary,
                            modifier = Modifier.size(30.dp),
                        )
                        Text(
                            text = "+${counter.step}",
                            style = TallyTheme.typography.headlineLg,
                            color = colorScheme.onPrimary,
                        )
                    }
                    Spacer(modifier = Modifier.size(TallyDimens.GutterXs))
                    Text(
                        text = if (counter.isGoalReached) {
                            "Objetivo completado · Toca para seguir"
                        } else {
                            "Toca para sumar"
                        },
                        style = TallyTheme.typography.labelSm,
                        color = colorScheme.onPrimary.copy(alpha = 0.9f),
                    )
                }
            }
        }
    }

    if (showEditModal) {
        EditCounterDialog(
            counter = counter,
            canDelete = true,
            onDismiss = { showEditModal = false },
            onSave = { title, goal, step ->
                onUpdateCounter(title, goal, step)
                showEditModal = false
            },
            onDelete = {
                showEditModal = false
                onDeleteCounter()
            },
        )
    }

    if (showSwitcherModal) {
        CounterSwitcherDialog(
            counters = allCounters,
            activeCounterId = counter.id,
            onSelect = { id ->
                onSelectCounter(id)
                showSwitcherModal = false
            },
            onCreateNew = {
                showSwitcherModal = false
                onNavigateCreate()
            },
            onDismiss = { showSwitcherModal = false },
        )
    }
}
