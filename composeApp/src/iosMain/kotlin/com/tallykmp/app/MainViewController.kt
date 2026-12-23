package com.tallykmp.app

import androidx.compose.ui.window.ComposeUIViewController
import platform.UIKit.UIViewController

fun MainViewController(
    onDarkThemeChanged: (Boolean) -> Unit = {},
): UIViewController = ComposeUIViewController {
    App(onDarkThemeChanged = onDarkThemeChanged)
}
