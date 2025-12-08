package org.example.projecttest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.tooling.preview.Preview
import io.ktor.client.engine.okhttp.OkHttp
import org.example.projecttest.networking.InsultApiClient
import org.example.projecttest.networking.TmDbApiClient
import org.example.projecttest.networking.createHttpClients

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            App(
                batteryLevelManager = remember {
                    BatteryLevelManager(applicationContext)
                },
                client = remember {
                    InsultApiClient(createHttpClients(OkHttp.create()))
                },
                tmDbApiClient  = remember {
                    TmDbApiClient(createHttpClients(OkHttp.create()))
                }
            )
        }
    }
}

