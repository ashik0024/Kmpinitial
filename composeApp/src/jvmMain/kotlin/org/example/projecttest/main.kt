package org.example.projecttest

import androidx.compose.runtime.remember
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "KotlinProjectTest",
    ) {
        App( batteryLevelManager = remember {
            BatteryLevelManager()
        })
    }
}