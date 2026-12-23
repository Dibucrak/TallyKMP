package com.tallykmp.app.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.automirrored.outlined.TrendingUp
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.Flag
import androidx.compose.material.icons.outlined.LightMode
import androidx.compose.material.icons.outlined.Tune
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
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.tallykmp.app.model.CounterItem
import com.tallykmp.app.ui.theme.TallyDimens
import com.tallykmp.app.ui.theme.TallyTheme

val TallyProgressEasing = CubicBezierEasing(0.2f, 0f, 0f, 1f)

fun Modifier.tallyClickableWithScale(
    enabled: Boolean = true,
    pressedScale: Float = 0.95f,
    role: Role? = Role.Button,
    onClick: () -> Unit,
): Modifier = composed {
    val tapDuration = TallyTheme.motion.tapPressDurationMs
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed && enabled) pressedScale else 1f,
        animationSpec = tween(durationMillis = tapDuration, easing = FastOutSlowInEasing),
        label = "tallyPressScale",
    )
    this
        .graphicsLayer {
            scaleX = scale
            scaleY = scale
        }
        .clickable(
            interactionSource = interactionSource,
            indication = null,
            enabled = enabled,
            role = role,
            onClick = onClick,
        )
}

@Composable
fun TallyCircleIconButton(
    icon: ImageVector,
    contentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    size: Dp = 40.dp,
    iconSize: Dp = 18.dp,
) {
    val colorScheme = MaterialTheme.colorScheme
    val ext = TallyTheme.extendedColors

    Surface(
        modifier = modifier
            .size(size)
            .tallyClickableWithScale(onClick = onClick),
        shape = CircleShape,
        color = ext.controlSurface,
        border = BorderStroke(1.dp, colorScheme.outlineVariant),
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                imageVector = icon,
                contentDescription = contentDescription,
                tint = colorScheme.onSurface,
                modifier = Modifier.size(iconSize),
            )
        }
    }
}

@Composable
fun TallyThemeToggleButton(
    isDark: Boolean,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier,
) {
    TallyCircleIconButton(
        icon = if (isDark) Icons.Outlined.LightMode else Icons.Outlined.DarkMode,
        contentDescription = "Cambiar tema claro u oscuro",
        onClick = onToggle,
        modifier = modifier,
    )
}

@Composable
fun TallyBackPillButton(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colorScheme = MaterialTheme.colorScheme
    val ext = TallyTheme.extendedColors

    Surface(
        modifier = modifier.tallyClickableWithScale(onClick = onClick),
        shape = CircleShape,
        color = ext.controlSurface,
        border = BorderStroke(1.dp, colorScheme.outlineVariant),
    ) {
        Row(
            modifier = Modifier.padding(
                horizontal = TallyDimens.GutterMd,
                vertical = TallyDimens.GutterSm,
            ),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                contentDescription = null,
                tint = colorScheme.onSurface,
                modifier = Modifier.size(18.dp),
            )
            Text(
                text = label,
                style = TallyTheme.typography.labelLg,
                color = colorScheme.onSurface,
            )
        }
    }
}

@Composable
fun TallyProgressBar(
    progress: Float,
    isGoalReached: Boolean,
    height: Dp,
    modifier: Modifier = Modifier,
) {
    val colorScheme = MaterialTheme.colorScheme
    val ext = TallyTheme.extendedColors
    val fillDuration = TallyTheme.motion.progressFillDurationMs

    val animatedProgress by animateFloatAsState(
        targetValue = progress.coerceIn(0f, 1f),
        animationSpec = tween(durationMillis = fillDuration, easing = TallyProgressEasing),
        label = "progressFill",
    )
    val fillColor by animateColorAsState(
        targetValue = if (isGoalReached) colorScheme.tertiary else ext.progressActiveFill,
        animationSpec = tween(durationMillis = fillDuration, easing = TallyProgressEasing),
        label = "progressColor",
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .clip(CircleShape)
            .background(colorScheme.surfaceContainerHigh),
    ) {
        if (animatedProgress > 0f) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(animatedProgress)
                    .fillMaxHeight()
                    .clip(CircleShape)
                    .background(fillColor),
            )
        }
    }
}

@Composable
fun GoalStatusBadge(
    counter: CounterItem,
    modifier: Modifier = Modifier,
) {
    val colorScheme = MaterialTheme.colorScheme
    val fillDuration = TallyTheme.motion.progressFillDurationMs
    val reached = counter.isGoalReached

    val bgColor by animateColorAsState(
        targetValue = if (reached) colorScheme.tertiary else colorScheme.surfaceContainer,
        animationSpec = tween(durationMillis = fillDuration, easing = TallyProgressEasing),
        label = "statusBg",
    )
    val fgColor by animateColorAsState(
        targetValue = if (reached) colorScheme.onTertiary else colorScheme.onSurfaceVariant,
        animationSpec = tween(durationMillis = fillDuration, easing = TallyProgressEasing),
        label = "statusFg",
    )

    val text = when {
        counter.count == counter.goal -> "¡Meta alcanzada!"
        counter.count > counter.goal -> "¡Meta superada (+${counter.overflow})!"
        else -> "Faltan ${counter.remaining} para la meta"
    }

    Row(
        modifier = modifier
            .clip(CircleShape)
            .background(bgColor)
            .padding(horizontal = TallyDimens.GutterMd, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Icon(
            imageVector = if (reached) Icons.Outlined.CheckCircle else Icons.AutoMirrored.Outlined.TrendingUp,
            contentDescription = null,
            tint = fgColor,
            modifier = Modifier.size(16.dp),
        )
        Text(
            text = text,
            style = TallyTheme.typography.labelSm,
            color = fgColor,
        )
    }
}

@Composable
fun TallyTextInput(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
    leadingIcon: ImageVector? = null,
    textStyle: TextStyle = TallyTheme.typography.bodyMd,
    keyboardType: KeyboardType = KeyboardType.Text,
    singleLine: Boolean = true,
) {
    val colorScheme = MaterialTheme.colorScheme
    val ext = TallyTheme.extendedColors
    val radii = TallyTheme.radii

    BasicTextField(
        value = value,
        onValueChange = onValueChange,
        singleLine = singleLine,
        textStyle = textStyle.copy(color = colorScheme.onSurface),
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        cursorBrush = SolidColor(colorScheme.primary),
        decorationBox = { innerTextField ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(radii.md))
                    .background(ext.inputSurface)
                    .border(
                        width = 1.dp,
                        color = colorScheme.outlineVariant,
                        shape = RoundedCornerShape(radii.md),
                    )
                    .padding(horizontal = TallyDimens.GutterMd, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                if (leadingIcon != null) {
                    Icon(
                        imageVector = leadingIcon,
                        contentDescription = null,
                        tint = colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(18.dp),
                    )
                }
                Box(modifier = Modifier.weight(1f)) {
                    if (value.isEmpty()) {
                        Text(
                            text = placeholder,
                            style = textStyle,
                            color = colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                    innerTextField()
                }
            }
        },
        modifier = modifier,
    )
}

@Composable
fun TallyCheckbox(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colorScheme = MaterialTheme.colorScheme
    val radii = TallyTheme.radii
    val bgColor by animateColorAsState(
        targetValue = if (checked) colorScheme.primary else colorScheme.surfaceContainer,
        animationSpec = tween(durationMillis = 120),
        label = "checkboxBg",
    )

    Box(
        modifier = modifier
            .size(22.dp)
            .clip(RoundedCornerShape(radii.sm))
            .background(bgColor)
            .border(
                width = if (checked) 0.dp else 1.dp,
                color = if (checked) Color.Transparent else colorScheme.outlineVariant,
                shape = RoundedCornerShape(radii.sm),
            )
            .clickable(role = Role.Checkbox) { onCheckedChange(!checked) },
        contentAlignment = Alignment.Center,
    ) {
        if (checked) {
            Icon(
                imageVector = Icons.Outlined.Check,
                contentDescription = null,
                tint = colorScheme.onPrimary,
                modifier = Modifier.size(15.dp),
            )
        }
    }
}

@Composable
fun CounterOneIcon(
    tint: Color,
    modifier: Modifier = Modifier,
) {
    Canvas(modifier = modifier.size(22.dp)) {
        val strokePx = 1.9.dp.toPx()
        val radius = (size.minDimension - strokePx) / 2f
        val center = Offset(size.width / 2f, size.height / 2f)

        drawCircle(
            color = tint,
            radius = radius,
            center = center,
            style = Stroke(width = strokePx),
        )

        val topY = center.y - radius * 0.42f
        val bottomY = center.y + radius * 0.44f
        val stemX = center.x + radius * 0.04f

        drawLine(
            color = tint,
            start = Offset(stemX, topY),
            end = Offset(stemX, bottomY),
            strokeWidth = strokePx,
            cap = StrokeCap.Round,
        )
        drawLine(
            color = tint,
            start = Offset(stemX - radius * 0.28f, topY + radius * 0.22f),
            end = Offset(stemX, topY),
            strokeWidth = strokePx,
            cap = StrokeCap.Round,
        )
    }
}

enum class MainTab {
    COUNTERS,
    SETTINGS,
}

@Composable
fun TallyBottomNavBar(
    selectedTab: MainTab,
    onSelectTab: (MainTab) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colorScheme = MaterialTheme.colorScheme
    val ext = TallyTheme.extendedColors

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(ext.cardSurface),
    ) {
        HorizontalDivider(thickness = 1.dp, color = colorScheme.outlineVariant)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = TallyDimens.GutterLg, vertical = TallyDimens.GutterSm),
            horizontalArrangement = Arrangement.spacedBy(TallyDimens.GutterMd),
        ) {
            BottomNavTabItem(
                label = "Contadores",
                selected = selectedTab == MainTab.COUNTERS,
                onClick = { onSelectTab(MainTab.COUNTERS) },
                modifier = Modifier.weight(1f),
                icon = { tint -> CounterOneIcon(tint = tint) },
            )
            BottomNavTabItem(
                label = "Ajustes",
                selected = selectedTab == MainTab.SETTINGS,
                onClick = { onSelectTab(MainTab.SETTINGS) },
                modifier = Modifier.weight(1f),
                icon = { tint ->
                    Icon(
                        imageVector = Icons.Outlined.Tune,
                        contentDescription = null,
                        tint = tint,
                        modifier = Modifier.size(22.dp),
                    )
                },
            )
        }
    }
}

@Composable
private fun BottomNavTabItem(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: @Composable (Color) -> Unit,
) {
    val colorScheme = MaterialTheme.colorScheme
    val ext = TallyTheme.extendedColors
    val radii = TallyTheme.radii
    val tint = if (selected) colorScheme.primary else colorScheme.onSurfaceVariant
    val bgColor = if (selected) ext.navActiveBackground else Color.Transparent

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(radii.xl))
            .background(bgColor)
            .clickable(role = Role.Tab, onClick = onClick)
            .padding(vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        icon(tint)
        Text(
            text = label,
            style = TallyTheme.typography.labelSm,
            color = tint,
        )
    }
}

@Composable
fun EditCounterDialog(
    counter: CounterItem,
    canDelete: Boolean,
    onDismiss: () -> Unit,
    onSave: (title: String, goal: Int, step: Int) -> Unit,
    onDelete: () -> Unit,
) {
    val colorScheme = MaterialTheme.colorScheme
    val ext = TallyTheme.extendedColors
    val radii = TallyTheme.radii

    var titleText by remember(counter.id) { mutableStateOf(counter.title) }
    var goalText by remember(counter.id) { mutableStateOf(counter.goal.toString()) }
    var selectedStep by remember(counter.id) { mutableStateOf(counter.step) }

    val parsedGoal = goalText.toIntOrNull()
    val isValid = titleText.trim().isNotEmpty() && parsedGoal != null && parsedGoal in 1..99_999

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = TallyDimens.GutterMd),
            shape = RoundedCornerShape(radii.xl),
            color = ext.cardSurface,
            border = BorderStroke(1.dp, colorScheme.outlineVariant),
        ) {
            Column(
                modifier = Modifier.padding(TallyDimens.GutterLg),
                verticalArrangement = Arrangement.spacedBy(TallyDimens.GutterLg),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Editar contador",
                            style = TallyTheme.typography.headlineMd,
                            color = colorScheme.onSurface,
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "Define el título y la meta objetivo.",
                            style = TallyTheme.typography.bodySm,
                            color = colorScheme.onSurfaceVariant,
                        )
                    }
                    Surface(
                        modifier = Modifier
                            .size(32.dp)
                            .tallyClickableWithScale(onClick = onDismiss),
                        shape = CircleShape,
                        color = colorScheme.surfaceContainer,
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Outlined.Close,
                                contentDescription = "Cerrar diálogo",
                                tint = colorScheme.onSurface,
                                modifier = Modifier.size(18.dp),
                            )
                        }
                    }
                }

                Column(verticalArrangement = Arrangement.spacedBy(TallyDimens.GutterMd)) {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "¿Qué quieres contar?",
                            style = TallyTheme.typography.labelSm,
                            color = colorScheme.onSurfaceVariant,
                        )
                        TallyTextInput(
                            value = titleText,
                            onValueChange = { titleText = it },
                            placeholder = "Ej. Personas en sala",
                        )
                    }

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
                            placeholder = "40",
                            leadingIcon = Icons.Outlined.Flag,
                            textStyle = TallyTheme.typography.monoMd,
                            keyboardType = KeyboardType.Number,
                        )
                    }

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

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    if (canDelete) {
                        Surface(
                            modifier = Modifier.tallyClickableWithScale(onClick = onDelete),
                            shape = RoundedCornerShape(radii.md),
                            color = colorScheme.errorContainer.copy(alpha = 0.55f),
                        ) {
                            Box(
                                modifier = Modifier.padding(10.dp),
                                contentAlignment = Alignment.Center,
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.DeleteOutline,
                                    contentDescription = "Eliminar contador",
                                    tint = colorScheme.error,
                                    modifier = Modifier.size(20.dp),
                                )
                            }
                        }
                    } else {
                        Spacer(modifier = Modifier.width(1.dp))
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(TallyDimens.GutterSm)) {
                        Surface(
                            modifier = Modifier.tallyClickableWithScale(onClick = onDismiss),
                            shape = RoundedCornerShape(radii.xl),
                            color = colorScheme.surfaceContainer,
                        ) {
                            Text(
                                text = "Cancelar",
                                style = TallyTheme.typography.labelLg,
                                color = colorScheme.onSurface,
                                modifier = Modifier.padding(
                                    horizontal = TallyDimens.GutterMd,
                                    vertical = 10.dp,
                                ),
                            )
                        }
                        Surface(
                            modifier = Modifier.tallyClickableWithScale(
                                enabled = isValid,
                                onClick = {
                                    val validGoal = parsedGoal
                                    if (isValid && validGoal != null) {
                                        onSave(titleText.trim(), validGoal, selectedStep)
                                    }
                                },
                            ),
                            shape = RoundedCornerShape(radii.xl),
                            color = if (isValid) colorScheme.primary else colorScheme.primary.copy(alpha = 0.4f),
                        ) {
                            Text(
                                text = "Guardar meta",
                                style = TallyTheme.typography.labelLg,
                                color = colorScheme.onPrimary,
                                modifier = Modifier.padding(
                                    horizontal = TallyDimens.GutterMd,
                                    vertical = 10.dp,
                                ),
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CounterSwitcherDialog(
    counters: List<CounterItem>,
    activeCounterId: String,
    onSelect: (String) -> Unit,
    onCreateNew: () -> Unit,
    onDismiss: () -> Unit,
) {
    val colorScheme = MaterialTheme.colorScheme
    val ext = TallyTheme.extendedColors
    val radii = TallyTheme.radii

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = TallyDimens.GutterMd),
            shape = RoundedCornerShape(radii.xl),
            color = ext.cardSurface,
            border = BorderStroke(1.dp, colorScheme.outlineVariant),
        ) {
            Column(
                modifier = Modifier.padding(TallyDimens.GutterLg),
                verticalArrangement = Arrangement.spacedBy(TallyDimens.GutterMd),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "Tus contadores",
                        style = TallyTheme.typography.headlineMd,
                        color = colorScheme.onSurface,
                    )
                    Surface(
                        modifier = Modifier
                            .size(32.dp)
                            .tallyClickableWithScale(onClick = onDismiss),
                        shape = CircleShape,
                        color = colorScheme.surfaceContainer,
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Outlined.Close,
                                contentDescription = "Cerrar lista",
                                tint = colorScheme.onSurface,
                                modifier = Modifier.size(18.dp),
                            )
                        }
                    }
                }

                LazyColumn(
                    modifier = Modifier.heightIn(max = 288.dp),
                    verticalArrangement = Arrangement.spacedBy(TallyDimens.GutterSm),
                ) {
                    items(counters, key = { it.id }) { item ->
                        val isActive = item.id == activeCounterId
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .tallyClickableWithScale { onSelect(item.id) },
                            shape = RoundedCornerShape(radii.lg),
                            color = if (isActive) ext.navActiveBackground else ext.controlSurface,
                            border = BorderStroke(
                                width = 1.dp,
                                color = if (isActive) colorScheme.primary else colorScheme.outlineVariant,
                            ),
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(TallyDimens.GutterMd),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(2.dp),
                                ) {
                                    Text(
                                        text = item.title,
                                        style = TallyTheme.typography.titleMd,
                                        color = colorScheme.onSurface,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                    Text(
                                        text = if (item.isGoalReached) "Meta alcanzada" else "Meta: ${item.goal}",
                                        style = TallyTheme.typography.bodySm,
                                        color = if (item.isGoalReached) colorScheme.tertiary else colorScheme.onSurfaceVariant,
                                    )
                                }
                                Spacer(modifier = Modifier.width(TallyDimens.GutterSm))
                                Text(
                                    text = "${item.count} / ${item.goal}",
                                    style = TallyTheme.typography.monoMd,
                                    color = if (item.isGoalReached) colorScheme.tertiary else colorScheme.primary,
                                )
                            }
                        }
                    }
                }

                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .tallyClickableWithScale(onClick = onCreateNew),
                    shape = RoundedCornerShape(radii.xl),
                    color = colorScheme.primary,
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 12.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Add,
                            contentDescription = null,
                            tint = colorScheme.onPrimary,
                            modifier = Modifier.size(20.dp),
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Nuevo contador",
                            style = TallyTheme.typography.labelLg,
                            color = colorScheme.onPrimary,
                        )
                    }
                }
            }
        }
    }
}
