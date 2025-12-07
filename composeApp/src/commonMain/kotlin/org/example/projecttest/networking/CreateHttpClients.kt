package org.example.projecttest.networking

import io.ktor.client.HttpClient
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.example.projecttest.logDebug

fun createHttpClients(httpClientEngine: HttpClientEngine): HttpClient {
    return HttpClient(httpClientEngine) {
        install(Logging) {
            logger = object : Logger {
                override fun log(message: String) {
                    logDebug("Ktor", message)
                }
            }
            level = LogLevel.ALL
        }
        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true
            })
        }
    }
}