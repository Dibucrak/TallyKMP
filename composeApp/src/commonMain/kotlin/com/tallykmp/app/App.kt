package com.tallykmp.app

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.tallykmp.app.data.TallyRepository
import com.tallykmp.app.data.createPlatformStorage
import com.tallykmp.app.model.ThemeMode
import com.tallykmp.app.platform.PlatformBackHandler
import com.tallykmp.app.platform.createPlatformHaptics
import com.tallykmp.app.state.TallyViewModel
import com.tallykmp.app.ui.components.MainTab
import com.tallykmp.app.ui.screens.ActiveCounterScreen
import com.tallykmp.app.ui.screens.CounterListScreen
import com.tallykmp.app.ui.screens.CreateCounterScreen
import com.tallykmp.app.ui.screens.SettingsScreen
import com.tallykmp.app.ui.theme.TallyKmpTheme

sealed interface TallyRoute {
    data object CounterList : TallyRoute
    data object ActiveCounter : TallyRoute
    data object CreateCounter : TallyRoute
    data object Settings : TallyRoute
}

@Composable
fun App(
    onDarkThemeChanged: (Boolean) -> Unit = {},
) {
    val viewModel = remember {
        TallyViewModel(
            repository = TallyRepository(createPlatformStorage()),
            haptics = createPlatformHaptics(),
        )
    }
    val uiState by viewModel.uiState.collectAsState()

    var currentRoute by remember { mutableStateOf<TallyRoute>(TallyRoute.CounterList) }
    var previousRouteBeforeCreate by remember { mutableStateOf<TallyRoute>(TallyRoute.CounterList) }

    val isSystemDark = isSystemInDarkTheme()
    val isDark = when (uiState.settings.themeMode) {
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
        ThemeMode.SYSTEM -> isSystemDark
    }

    LaunchedEffect(isDark) {
        onDarkThemeChanged(isDark)
    }

    PlatformBackHandler(enabled = currentRoute != TallyRoute.CounterList) {
        currentRoute = when (currentRoute) {
            TallyRoute.CreateCounter -> previousRouteBeforeCreate
            TallyRoute.ActiveCounter, TallyRoute.Settings -> TallyRoute.CounterList
            TallyRoute.CounterList -> TallyRoute.CounterList
        }
    }

    TallyKmpTheme(
        interfaceStyle = uiState.settings.interfaceStyle,
        themeMode = uiState.settings.themeMode,
    ) {
        AnimatedContent(
            targetState = currentRoute,
            transitionSpec = {
                fadeIn(animationSpec = tween(180)) togetherWith fadeOut(animationSpec = tween(140))
            },
            label = "tallyNavigation",
        ) { route ->
            when (route) {
                TallyRoute.CounterList -> {
                    CounterListScreen(
                        counters = uiState.filteredCounters,
                        totalCount = uiState.counters.size,
                        completedCount = uiState.completedCount,
                        hudLevel = uiState.hudLevel,
                        sessionCombo = uiState.sessionCombo,
                        totalXp = uiState.totalXp,
                        selectedFilter = uiState.filter,
                        isDark = isDark,
                        onToggleTheme = { viewModel.toggleLightDarkTheme(isDark) },
                        onCreateNew = {
                            previousRouteBeforeCreate = TallyRoute.CounterList
                            currentRoute = TallyRoute.CreateCounter
                        },
                        onFilterSelected = viewModel::setFilter,
                        onOpenCounter = { id ->
                            viewModel.selectCounter(id)
                            currentRoute = TallyRoute.ActiveCounter
                        },
                        onQuickIncrement = viewModel::incrementCounter,
                        onSelectTab = { tab ->
                            currentRoute = when (tab) {
                                MainTab.COUNTERS -> TallyRoute.CounterList
                                MainTab.SETTINGS -> TallyRoute.Settings
                            }
                        },
                    )
                }

                TallyRoute.ActiveCounter -> {
                    val active = uiState.activeCounter
                    if (active != null) {
                        ActiveCounterScreen(
                            counter = active,
                            allCounters = uiState.counters,
                            sessionCombo = uiState.sessionCombo,
                            isDark = isDark,
                            onBackToList = { currentRoute = TallyRoute.CounterList },
                            onToggleTheme = { viewModel.toggleLightDarkTheme(isDark) },
                            onNavigateCreate = {
                                previousRouteBeforeCreate = TallyRoute.ActiveCounter
                                currentRoute = TallyRoute.CreateCounter
                            },
                            onSelectCounter = viewModel::selectCounter,
                            onIncrement = { viewModel.incrementCounter(active.id) },
                            onIncrementBy = { amount -> viewModel.incrementCounterBy(active.id, amount) },
                            onDecrement = { viewModel.decrementCounter(active.id) },
                            onReset = { viewModel.resetCounter(active.id) },
                            onUpdateCounter = { title, goal, step ->
                                viewModel.updateCounter(active.id, title, goal, step)
                            },
                            onDeleteCounter = {
                                viewModel.deleteCounter(active.id)
                                currentRoute = TallyRoute.CounterList
                            },
                        )
                    } else {
                        currentRoute = TallyRoute.CounterList
                    }
                }

                TallyRoute.CreateCounter -> {
                    CreateCounterScreen(
                        isDark = isDark,
                        onToggleTheme = { viewModel.toggleLightDarkTheme(isDark) },
                        onCancel = { currentRoute = previousRouteBeforeCreate },
                        onCreate = { title, goal, step ->
                            val created = viewModel.createCounter(title, goal, step)
                            if (created != null) {
                                currentRoute = TallyRoute.ActiveCounter
                            }
                        },
                    )
                }

                TallyRoute.Settings -> {
                    SettingsScreen(
                        settings = uiState.settings,
                        isDark = isDark,
                        onToggleTheme = { viewModel.toggleLightDarkTheme(isDark) },
                        onSelectInterfaceStyle = viewModel::setInterfaceStyle,
                        onSelectThemeMode = viewModel::setThemeMode,
                        onToggleHapticFeedback = viewModel::setHapticFeedbackEnabled,
                        onToggleGoalReachedAlert = viewModel::setGoalReachedAlertEnabled,
                        onSelectTab = { tab ->
                            currentRoute = when (tab) {
                                MainTab.COUNTERS -> TallyRoute.CounterList
                                MainTab.SETTINGS -> TallyRoute.Settings
                            }
                        },
                    )
                }
            }
        }
    }
}
