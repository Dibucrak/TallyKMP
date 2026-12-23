package com.tallykmp.app.model

import kotlinx.serialization.Serializable

@Serializable
enum class InterfaceStyle {
    CLASSIC,
    GAMING,
}

@Serializable
enum class ThemeMode {
    LIGHT,
    DARK,
    SYSTEM,
}

@Serializable
data class AppSettings(
    val interfaceStyle: InterfaceStyle = InterfaceStyle.CLASSIC,
    val themeMode: ThemeMode = ThemeMode.LIGHT,
    val hapticFeedbackEnabled: Boolean = true,
    val goalReachedAlertEnabled: Boolean = true,
)

enum class CounterFilter {
    ALL,
    ACTIVE,
    COMPLETED,
}
