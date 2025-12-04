
package org.example.projecttest

import platform.UIKit.UIDevice

actual class BatteryLevelManager {
    actual fun getBatteryLevel(): Int {
        val device = UIDevice.currentDevice
        
        // Correct setter for Kotlin/Native
        device.setBatteryMonitoringEnabled(true)
        
        val level = device.batteryLevel  // 0.0..1.0, or -1.0 if unavailable
        if (level < 0.0) return -1
        
        return (level * 100).toInt()
    }
}


