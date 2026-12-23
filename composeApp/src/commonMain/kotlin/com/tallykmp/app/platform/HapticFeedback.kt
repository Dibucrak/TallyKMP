package com.tallykmp.app.platform

interface TallyHaptics {
    fun performTap()
    fun performGoalReached()
}

expect fun createPlatformHaptics(): TallyHaptics
