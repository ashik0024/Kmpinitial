package org.example.projecttest

import platform.Foundation.NSLog

actual fun logDebug(tag: String, message: String) {
    NSLog("%s: %s", tag, message)
}