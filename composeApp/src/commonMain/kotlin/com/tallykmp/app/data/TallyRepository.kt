package com.tallykmp.app.data

import com.tallykmp.app.model.AppSettings
import com.tallykmp.app.model.CounterItem
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

@Serializable
data class PersistedTallyState(
    val counters: List<CounterItem>,
    val activeCounterId: String,
    val settings: AppSettings,
)

class TallyRepository(
    private val storage: KeyValueStorage,
) {
    private val json = Json {
        ignoreUnknownKeys = true
        encodeDefaults = true
    }

    fun loadState(): PersistedTallyState {
        val raw = storage.getString(STORAGE_KEY)
        if (!raw.isNullOrBlank()) {
            runCatching {
                return json.decodeFromString<PersistedTallyState>(raw)
            }
        }
        return defaultState()
    }

    fun saveState(state: PersistedTallyState) {
        runCatching {
            storage.putString(STORAGE_KEY, json.encodeToString(state))
        }
    }

    companion object {
        private const val STORAGE_KEY = "tally_kmp_state_v1"

        fun defaultCounters(): List<CounterItem> = emptyList()

        fun defaultState(): PersistedTallyState = PersistedTallyState(
            counters = defaultCounters(),
            activeCounterId = "",
            settings = AppSettings(),
        )
    }
}
