package com.tallykmp.app.state

import com.tallykmp.app.data.PersistedTallyState
import com.tallykmp.app.data.TallyRepository
import com.tallykmp.app.model.AppSettings
import com.tallykmp.app.model.CounterFilter
import com.tallykmp.app.model.CounterItem
import com.tallykmp.app.model.InterfaceStyle
import com.tallykmp.app.model.ThemeMode
import com.tallykmp.app.platform.TallyHaptics
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class TallyUiState(
    val counters: List<CounterItem> = emptyList(),
    val activeCounterId: String = "",
    val filter: CounterFilter = CounterFilter.ALL,
    val settings: AppSettings = AppSettings(),
    val sessionCombo: Int = 1,
) {
    val activeCounter: CounterItem?
        get() = counters.firstOrNull { it.id == activeCounterId } ?: counters.firstOrNull()

    val completedCount: Int
        get() = counters.count { it.isGoalReached }

    val totalXp: Int
        get() = counters.sumOf { (it.count * 10) + if (it.isGoalReached) 50 else 0 }

    val hudLevel: Int
        get() = (totalXp / 100) + 1

    val filteredCounters: List<CounterItem>
        get() = when (filter) {
            CounterFilter.ALL -> counters
            CounterFilter.ACTIVE -> counters.filter { !it.isGoalReached }
            CounterFilter.COMPLETED -> counters.filter { it.isGoalReached }
        }
}

class TallyViewModel(
    private val repository: TallyRepository,
    private val haptics: TallyHaptics,
) {
    private val initial = repository.loadState()
    private val _uiState = MutableStateFlow(
        TallyUiState(
            counters = initial.counters,
            activeCounterId = initial.activeCounterId,
            filter = CounterFilter.ALL,
            settings = initial.settings,
            sessionCombo = 1,
        ),
    )
    val uiState: StateFlow<TallyUiState> = _uiState.asStateFlow()

    private var nextIdSeq: Long = (initial.counters.size + 1).toLong()

    fun selectCounter(id: String) {
        updateAndPersist { state ->
            if (state.counters.any { it.id == id }) {
                state.copy(
                    activeCounterId = id,
                    sessionCombo = 1,
                )
            } else {
                state
            }
        }
    }

    fun setFilter(filter: CounterFilter) {
        _uiState.update { it.copy(filter = filter) }
    }

    fun incrementCounter(id: String) {
        val target = _uiState.value.counters.firstOrNull { it.id == id } ?: return
        incrementCounterBy(id, target.step)
    }

    fun incrementCounterBy(id: String, amount: Int) {
        if (amount <= 0) return
        val currentState = _uiState.value
        val target = currentState.counters.firstOrNull { it.id == id } ?: return
        val wasReached = target.isGoalReached
        val updatedItem = target.copy(count = (target.count + amount).coerceAtMost(999_999))
        val justReachedGoal = !wasReached && updatedItem.isGoalReached

        updateAndPersist { state ->
            state.copy(
                counters = state.counters.map { if (it.id == id) updatedItem else it },
                sessionCombo = state.sessionCombo + 1,
            )
        }

        triggerHapticsForIncrement(justReachedGoal, currentState.settings)
    }

    fun decrementCounter(id: String) {
        val currentState = _uiState.value
        val target = currentState.counters.firstOrNull { it.id == id } ?: return
        if (target.count <= 0) return

        val updatedItem = target.copy(count = (target.count - target.step).coerceAtLeast(0))
        updateAndPersist { state ->
            state.copy(
                counters = state.counters.map { if (it.id == id) updatedItem else it },
            )
        }

        if (currentState.settings.hapticFeedbackEnabled) {
            haptics.performTap()
        }
    }

    fun resetCounter(id: String) {
        val currentState = _uiState.value
        updateAndPersist { state ->
            state.copy(
                counters = state.counters.map { if (it.id == id) it.copy(count = 0) else it },
                sessionCombo = 1,
            )
        }
        if (currentState.settings.hapticFeedbackEnabled) {
            haptics.performTap()
        }
    }

    fun createCounter(title: String, goal: Int, step: Int = 1): CounterItem? {
        val cleanTitle = title.trim()
        val cleanGoal = goal.coerceIn(1, 99_999)
        val cleanStep = step.coerceIn(1, 1000)
        if (cleanTitle.isEmpty()) return null

        val existingIds = _uiState.value.counters.mapTo(mutableSetOf()) { it.id }
        var candidate = "c$nextIdSeq"
        while (candidate in existingIds) {
            nextIdSeq += 1
            candidate = "c$nextIdSeq"
        }
        nextIdSeq += 1

        val newItem = CounterItem(
            id = candidate,
            title = cleanTitle,
            count = 0,
            goal = cleanGoal,
            step = cleanStep,
        )

        updateAndPersist { state ->
            state.copy(
                counters = state.counters + newItem,
                activeCounterId = newItem.id,
                sessionCombo = 1,
            )
        }
        return newItem
    }

    fun updateCounter(id: String, title: String, goal: Int, step: Int? = null): Boolean {
        val cleanTitle = title.trim()
        val cleanGoal = goal.coerceIn(1, 99_999)
        if (cleanTitle.isEmpty()) return false

        updateAndPersist { state ->
            state.copy(
                counters = state.counters.map { item ->
                    if (item.id == id) {
                        item.copy(
                            title = cleanTitle,
                            goal = cleanGoal,
                            step = step?.coerceIn(1, 1000) ?: item.step,
                        )
                    } else {
                        item
                    }
                },
            )
        }
        return true
    }

    fun deleteCounter(id: String) {
        updateAndPersist { state ->
            val remaining = state.counters.filterNot { it.id == id }
            val nextActive = if (state.activeCounterId == id) {
                remaining.firstOrNull()?.id.orEmpty()
            } else {
                state.activeCounterId
            }
            state.copy(
                counters = remaining,
                activeCounterId = nextActive,
                sessionCombo = 1,
            )
        }
    }

    fun setInterfaceStyle(style: InterfaceStyle) {
        updateAndPersist { state ->
            state.copy(settings = state.settings.copy(interfaceStyle = style))
        }
    }

    fun setThemeMode(mode: ThemeMode) {
        updateAndPersist { state ->
            state.copy(settings = state.settings.copy(themeMode = mode))
        }
    }

    fun toggleLightDarkTheme(isCurrentlyDark: Boolean) {
        setThemeMode(if (isCurrentlyDark) ThemeMode.LIGHT else ThemeMode.DARK)
    }

    fun setHapticFeedbackEnabled(enabled: Boolean) {
        updateAndPersist { state ->
            state.copy(settings = state.settings.copy(hapticFeedbackEnabled = enabled))
        }
    }

    fun setGoalReachedAlertEnabled(enabled: Boolean) {
        updateAndPersist { state ->
            state.copy(settings = state.settings.copy(goalReachedAlertEnabled = enabled))
        }
    }

    private fun triggerHapticsForIncrement(justReachedGoal: Boolean, settings: AppSettings) {
        if (justReachedGoal && settings.goalReachedAlertEnabled) {
            haptics.performGoalReached()
        } else if (settings.hapticFeedbackEnabled) {
            haptics.performTap()
        }
    }

    private fun updateAndPersist(transform: (TallyUiState) -> TallyUiState) {
        var nextState: TallyUiState? = null
        _uiState.update { current ->
            transform(current).also { nextState = it }
        }
        nextState?.let { state ->
            repository.saveState(
                PersistedTallyState(
                    counters = state.counters,
                    activeCounterId = state.activeCounterId,
                    settings = state.settings,
                ),
            )
        }
    }
}
