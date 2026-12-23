package com.tallykmp.app

import com.tallykmp.app.data.KeyValueStorage
import com.tallykmp.app.data.TallyRepository
import com.tallykmp.app.model.CounterFilter
import com.tallykmp.app.model.InterfaceStyle
import com.tallykmp.app.model.ThemeMode
import com.tallykmp.app.platform.TallyHaptics
import com.tallykmp.app.state.TallyViewModel
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

private class InMemoryStorage : KeyValueStorage {
    private val map = mutableMapOf<String, String>()
    override fun getString(key: String): String? = map[key]
    override fun putString(key: String, value: String) {
        map[key] = value
    }
}

private class FakeHaptics : TallyHaptics {
    var tapCount = 0
    var goalReachedCount = 0
    override fun performTap() {
        tapCount += 1
    }

    override fun performGoalReached() {
        goalReachedCount += 1
    }
}

class TallyViewModelTest {

    @Test
    fun startsWithEmptyCounterList() {
        val storage = InMemoryStorage()
        val vm = TallyViewModel(TallyRepository(storage), FakeHaptics())

        val state = vm.uiState.value
        assertTrue(state.counters.isEmpty())
        assertEquals(0, state.completedCount)
        assertNull(state.activeCounter)
        assertEquals(InterfaceStyle.CLASSIC, state.settings.interfaceStyle)
        assertEquals(1, state.hudLevel)
        assertEquals(0, state.totalXp)
    }

    @Test
    fun incrementAndQuickMultipliersTriggerGoalHapticAndCombo() {
        val storage = InMemoryStorage()
        val haptics = FakeHaptics()
        val vm = TallyViewModel(TallyRepository(storage), haptics)

        val created = vm.createCounter(title = "Partidas ganadas", goal = 10, step = 1)
        assertNotNull(created)

        vm.incrementCounterBy(created.id, 2) // 2 / 10
        assertEquals(2, vm.uiState.value.activeCounter?.count)
        assertEquals(2, vm.uiState.value.sessionCombo)
        assertEquals(1, haptics.tapCount)
        assertEquals(0, haptics.goalReachedCount)

        vm.incrementCounterBy(created.id, 5) // 7 / 10
        assertEquals(7, vm.uiState.value.activeCounter?.count)
        assertEquals(3, vm.uiState.value.sessionCombo)

        vm.incrementCounterBy(created.id, 10) // 17 / 10 -> crosses goal!
        assertEquals(17, vm.uiState.value.activeCounter?.count)
        assertEquals(4, vm.uiState.value.sessionCombo)
        assertEquals(1, haptics.goalReachedCount)
        assertTrue(vm.uiState.value.activeCounter!!.isGoalReached)
        assertEquals(220, vm.uiState.value.totalXp) // 17*10 + 50 bonus
        assertEquals(3, vm.uiState.value.hudLevel) // (220 / 100) + 1
    }

    @Test
    fun stepDecrementResetAndDeleteToEmpty() {
        val storage = InMemoryStorage()
        val vm = TallyViewModel(TallyRepository(storage), FakeHaptics())

        val created = vm.createCounter(title = "Flexiones", goal = 50, step = 5)!!
        vm.incrementCounter(created.id)
        vm.incrementCounter(created.id)
        assertEquals(10, vm.uiState.value.activeCounter?.count)
        assertEquals(3, vm.uiState.value.sessionCombo)

        vm.decrementCounter(created.id)
        assertEquals(5, vm.uiState.value.activeCounter?.count)

        vm.resetCounter(created.id)
        assertEquals(0, vm.uiState.value.activeCounter?.count)
        assertEquals(1, vm.uiState.value.sessionCombo)

        vm.decrementCounter(created.id)
        assertEquals(0, vm.uiState.value.activeCounter?.count)

        vm.deleteCounter(created.id)
        assertTrue(vm.uiState.value.counters.isEmpty())
        assertNull(vm.uiState.value.activeCounter)
    }

    @Test
    fun gamingStyleThemeFiltersAndPersistenceRoundTripCorrectly() {
        val storage = InMemoryStorage()
        val vm1 = TallyViewModel(TallyRepository(storage), FakeHaptics())

        val c1 = vm1.createCounter(title = "Personas en sala", goal = 40, step = 1)!!
        val c2 = vm1.createCounter(title = "Cajas revisadas", goal = 2, step = 2)!!
        vm1.incrementCounter(c2.id) // 2 / 2 -> completed

        vm1.setFilter(CounterFilter.COMPLETED)
        assertEquals(1, vm1.uiState.value.filteredCounters.size)
        assertEquals("Cajas revisadas", vm1.uiState.value.filteredCounters.first().title)

        vm1.setFilter(CounterFilter.ACTIVE)
        assertEquals(1, vm1.uiState.value.filteredCounters.size)
        assertEquals("Personas en sala", vm1.uiState.value.filteredCounters.first().title)

        vm1.setInterfaceStyle(InterfaceStyle.GAMING)
        vm1.setThemeMode(ThemeMode.DARK)
        vm1.setHapticFeedbackEnabled(false)
        vm1.updateCounter(c1.id, "Personas en auditorio", 50, 5)

        // Reload from storage into a brand-new ViewModel
        val vm2 = TallyViewModel(TallyRepository(storage), FakeHaptics())
        assertEquals(InterfaceStyle.GAMING, vm2.uiState.value.settings.interfaceStyle)
        assertEquals(ThemeMode.DARK, vm2.uiState.value.settings.themeMode)
        assertFalse(vm2.uiState.value.settings.hapticFeedbackEnabled)
        val reloadedC1 = vm2.uiState.value.counters.first { it.id == c1.id }
        assertEquals("Personas en auditorio", reloadedC1.title)
        assertEquals(50, reloadedC1.goal)
        assertEquals(5, reloadedC1.step)
    }
}
