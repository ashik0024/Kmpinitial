package org.example.projecttest

import androidx.compose.runtime.remember
import androidx.compose.ui.window.ComposeUIViewController

fun MainViewController() = ComposeUIViewController {
    App(
        batteryLevelManager = remember {
            BatteryLevelManager()
        }  // no Context required
    )
}