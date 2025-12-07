package org.example.projecttest

actual fun logDebug(tag: String, message: String) {
    println("$tag: $message")
}