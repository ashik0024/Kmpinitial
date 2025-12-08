package org.example.projecttest

import androidx.compose.runtime.remember
import androidx.compose.ui.window.ComposeUIViewController
import io.ktor.client.engine.darwin.Darwin
import org.example.projecttest.networking.InsultApiClient
import org.example.projecttest.networking.TmDbApiClient
import org.example.projecttest.networking.createHttpClients

fun MainViewController() = ComposeUIViewController {
    App(
        batteryLevelManager = remember {
            BatteryLevelManager()
        } , // no Context required
        client = remember {
            InsultApiClient(createHttpClients(Darwin.create ()))
        },
        tmDbApiClient  = remember {
            TmDbApiClient(createHttpClients(Darwin.create()))
        }
    )
}