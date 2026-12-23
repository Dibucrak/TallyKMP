package com.tallykmp.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.tallykmp.app.model.CounterFilter
import com.tallykmp.app.model.CounterItem
import com.tallykmp.app.ui.components.MainTab
import com.tallykmp.app.ui.components.TallyBottomNavBar
import com.tallykmp.app.ui.components.TallyProgressBar
import com.tallykmp.app.ui.components.TallyThemeToggleButton
import com.tallykmp.app.ui.components.tallyClickableWithScale
import com.tallykmp.app.ui.theme.TallyDimens
import com.tallykmp.app.ui.theme.TallyTheme

@Composable
fun CounterListScreen(
    counters: List<CounterItem>,
    totalCount: Int,
    completedCount: Int,
    hudLevel: Int,
    sessionCombo: Int,
    totalXp: Int,
    selectedFilter: CounterFilter,
    isDark: Boolean,
    onToggleTheme: () -> Unit,
    onCreateNew: () -> Unit,
    onFilterSelected: (CounterFilter) -> Unit,
    onOpenCounter: (String) -> Unit,
    onQuickIncrement: (String) -> Unit,
    onSelectTab: (MainTab) -> Unit,
) {
    val colorScheme = MaterialTheme.colorScheme
    val ext = TallyTheme.extendedColors
    val radii = TallyTheme.radii
    val isGaming = TallyTheme.isGaming

    val activeLabel = if (totalCount == 1) "activo" else "activos"
    val completedLabel = if (completedCount == 1) "meta alcanzada" else "metas alcanzadas"
    val subtitleText = if (totalCount == 0) {
        "Sin contadores aún"
    } else {
        "$totalCount $activeLabel · $completedCount $completedLabel"
    }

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
                        text = "Contadores",
                        style = TallyTheme.typography.headlineMd,
                        color = colorScheme.onSurface,
                    )
                    Text(
                        text = subtitleText,
                        style = TallyTheme.typography.bodySm,
                        color = colorScheme.onSurfaceVariant,
                    )
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(TallyDimens.GutterSm),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    TallyThemeToggleButton(
                        isDark = isDark,
                        onToggle = onToggleTheme,
                    )

                    Surface(
                        modifier = Modifier
                            .height(40.dp)
                            .tallyClickableWithScale(onClick = onCreateNew),
                        shape = RoundedCornerShape(radii.xl),
                        color = colorScheme.primary,
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = TallyDimens.GutterMd),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Add,
                                contentDescription = null,
                                tint = colorScheme.onPrimary,
                                modifier = Modifier.size(18.dp),
                            )
                            Text(
                                text = "Nuevo",
                                style = TallyTheme.typography.labelLg,
                                color = colorScheme.onPrimary,
                            )
                        }
                    }
                }
            }
            HorizontalDivider(thickness = 1.dp, color = ext.subtleDivider)
        }

        // Main Content: Gaming HUD Bar (if active) + Filter Chips + Counter Cards
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(
                horizontal = TallyDimens.PageMargin,
                vertical = TallyDimens.GutterMd,
            ),
            verticalArrangement = Arrangement.spacedBy(TallyDimens.GutterMd),
        ) {
            if (isGaming) {
                item(key = "gaming_hud_bar") {
                    val levelFormatted = hudLevel.toString().padStart(2, '0')
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(radii.lg),
                        color = ext.cardSurface,
                        border = BorderStroke(1.dp, colorScheme.outlineVariant),
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = TallyDimens.GutterMd, vertical = 10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(34.dp)
                                        .clip(RoundedCornerShape(radii.md))
                                        .background(colorScheme.secondary.copy(alpha = 0.15f)),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.Bolt,
                                        contentDescription = null,
                                        tint = colorScheme.secondary,
                                        modifier = Modifier.size(18.dp),
                                    )
                                }
                                Column {
                                    Text(
                                        text = "LVL $levelFormatted · RACHA x$sessionCombo",
                                        style = TallyTheme.typography.labelSm,
                                        color = colorScheme.onSurface,
                                    )
                                    Text(
                                        text = "Modo HUD activo",
                                        style = TallyTheme.typography.bodySm,
                                        color = colorScheme.onSurfaceVariant,
                                    )
                                }
                            }

                            Text(
                                text = "+$totalXp XP",
                                style = TallyTheme.typography.monoMd,
                                color = colorScheme.primary,
                            )
                        }
                    }
                }
            }

            item(key = "filter_row") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(TallyDimens.GutterSm),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    FilterChipItem(
                        label = "Todos",
                        selected = selectedFilter == CounterFilter.ALL,
                        onClick = { onFilterSelected(CounterFilter.ALL) },
                    )
                    FilterChipItem(
                        label = "En curso",
                        selected = selectedFilter == CounterFilter.ACTIVE,
                        onClick = { onFilterSelected(CounterFilter.ACTIVE) },
                    )
                    FilterChipItem(
                        label = "Completados",
                        selected = selectedFilter == CounterFilter.COMPLETED,
                        onClick = { onFilterSelected(CounterFilter.COMPLETED) },
                    )
                }
            }

            if (counters.isEmpty()) {
                item(key = "empty_state") {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(radii.lg),
                        color = ext.cardSurface,
                        border = BorderStroke(1.dp, colorScheme.outlineVariant),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(TallyDimens.GutterLg),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(TallyDimens.GutterXs),
                        ) {
                            Text(
                                text = when (selectedFilter) {
                                    CounterFilter.ACTIVE -> "No hay contadores en curso"
                                    CounterFilter.COMPLETED -> "Aún no hay metas completadas"
                                    CounterFilter.ALL -> "Todavía no tienes contadores"
                                },
                                style = TallyTheme.typography.titleMd,
                                color = colorScheme.onSurface,
                            )
                            Text(
                                text = "Crea tu primer contador para empezar a registrar tus metas.",
                                style = TallyTheme.typography.bodySm,
                                color = colorScheme.onSurfaceVariant,
                            )
                            if (selectedFilter == CounterFilter.ALL) {
                                Spacer(modifier = Modifier.height(TallyDimens.GutterSm))
                                Surface(
                                    modifier = Modifier.tallyClickableWithScale(onClick = onCreateNew),
                                    shape = RoundedCornerShape(radii.xl),
                                    color = colorScheme.primary,
                                ) {
                                    Row(
                                        modifier = Modifier.padding(
                                            horizontal = TallyDimens.GutterLg,
                                            vertical = 12.dp,
                                        ),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    ) {
                                        Icon(
                                            imageVector = Icons.Outlined.Add,
                                            contentDescription = null,
                                            tint = colorScheme.onPrimary,
                                            modifier = Modifier.size(18.dp),
                                        )
                                        Text(
                                            text = "Crear contador",
                                            style = TallyTheme.typography.labelLg,
                                            color = colorScheme.onPrimary,
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                items(counters, key = { it.id }) { item ->
                    CounterListCard(
                        counter = item,
                        onOpen = { onOpenCounter(item.id) },
                        onQuickIncrement = { onQuickIncrement(item.id) },
                    )
                }
            }
        }

        // Bottom Navigation Bar
        TallyBottomNavBar(
            selectedTab = MainTab.COUNTERS,
            onSelectTab = onSelectTab,
        )
    }
}

@Composable
private fun FilterChipItem(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
) {
    val colorScheme = MaterialTheme.colorScheme

    Surface(
        modifier = Modifier.tallyClickableWithScale(onClick = onClick),
        shape = CircleShape,
        color = if (selected) colorScheme.primary else colorScheme.surfaceContainer,
        border = if (selected) null else BorderStroke(1.dp, colorScheme.outlineVariant),
    ) {
        Text(
            text = label,
            style = TallyTheme.typography.labelSm,
            color = if (selected) colorScheme.onPrimary else colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = TallyDimens.GutterMd, vertical = 6.dp),
        )
    }
}

@Composable
private fun CounterListCard(
    counter: CounterItem,
    onOpen: () -> Unit,
    onQuickIncrement: () -> Unit,
) {
    val colorScheme = MaterialTheme.colorScheme
    val ext = TallyTheme.extendedColors
    val radii = TallyTheme.radii
    val reached = counter.isGoalReached

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(radii.lg),
        color = ext.cardSurface,
        border = BorderStroke(1.dp, colorScheme.outlineVariant),
    ) {
        Column(
            modifier = Modifier.padding(TallyDimens.GutterMd),
            verticalArrangement = Arrangement.spacedBy(TallyDimens.GutterMd),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(radii.md))
                        .clickable(onClick = onOpen)
                        .padding(end = TallyDimens.GutterMd),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Text(
                        text = counter.title,
                        style = TallyTheme.typography.titleMd,
                        color = colorScheme.onSurface,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(TallyDimens.GutterSm),
                    ) {
                        Text(
                            text = "${counter.count} / ${counter.goal}",
                            style = TallyTheme.typography.monoMd,
                            color = colorScheme.onSurface,
                        )
                        if (reached) {
                            Box(
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .background(colorScheme.tertiary)
                                    .padding(horizontal = 8.dp, vertical = 3.dp),
                            ) {
                                Text(
                                    text = "¡Meta alcanzada!",
                                    style = TallyTheme.typography.labelSm,
                                    color = colorScheme.onTertiary,
                                )
                            }
                        } else {
                            Text(
                                text = "${counter.progressPercent}%",
                                style = TallyTheme.typography.bodySm,
                                color = colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }

                // Quick +1 / +step Button
                Surface(
                    modifier = Modifier
                        .widthIn(min = 56.dp)
                        .height(48.dp)
                        .tallyClickableWithScale(onClick = onQuickIncrement),
                    shape = RoundedCornerShape(radii.xl),
                    color = if (reached) colorScheme.tertiary else colorScheme.primary,
                ) {
                    Box(
                        modifier = Modifier.padding(horizontal = TallyDimens.GutterMd),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = "+${counter.step}",
                            style = TallyTheme.typography.monoMd,
                            color = if (reached) colorScheme.onTertiary else colorScheme.onPrimary,
                        )
                    }
                }
            }

            TallyProgressBar(
                progress = counter.progressFraction,
                isGoalReached = reached,
                height = 8.dp,
            )
        }
    }
}
