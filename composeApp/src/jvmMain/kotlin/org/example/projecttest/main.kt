package org.example.projecttest

import androidx.compose.runtime.remember
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import io.ktor.client.engine.okhttp.OkHttp
import org.example.projecttest.networking.InsultApiClient
import org.example.projecttest.networking.createHttpClients

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "KotlinProjectTest",
    ) {
        App( batteryLevelManager = remember {
            BatteryLevelManager()
        }
//            ,
//            client = remember {
//                InsultApiClient(createHttpClients(OkHttp.create ()))
//            }
        )
    }
}