package org.example.projecttest

actual fun logDebug(tag: String, message: String) {
    android.util.Log.d(tag, message)
}