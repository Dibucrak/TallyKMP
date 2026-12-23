package com.tallykmp.app.model

import kotlinx.serialization.Serializable
import kotlin.math.min
import kotlin.math.roundToInt

@Serializable
data class CounterItem(
    val id: String,
    val title: String,
    val count: Int = 0,
    val goal: Int = 10,
    val step: Int = 1,
) {
    val isGoalReached: Boolean
        get() = goal > 0 && count >= goal

    val remaining: Int
        get() = (goal - count).coerceAtLeast(0)

    val overflow: Int
        get() = (count - goal).coerceAtLeast(0)

    val progressFraction: Float
        get() = if (goal > 0) (count.toFloat() / goal.toFloat()).coerceIn(0f, 1f) else 0f

    val progressPercent: Int
        get() = if (goal > 0) min(100, ((count.toDouble() / goal.toDouble()) * 100.0).roundToInt()) else 0
}
