package org.example.projecttest

import android.annotation.SuppressLint
import android.content.Context
import android.os.BatteryManager

actual class BatteryLevelManager(
    private val context: Context
) {
    actual fun getBatteryLevel(): Int {
        val batteryManager = context.getSystemService(Context.BATTERY_SERVICE) as BatteryManager
        val level = batteryManager.getIntProperty(BatteryManager.BATTERY_PROPERTY_CAPACITY)
        return level
    }
}