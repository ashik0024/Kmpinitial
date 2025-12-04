package org.example.projecttest
import java.io.BufferedReader
import java.io.InputStreamReader

actual class BatteryLevelManager {
    
    actual  fun getBatteryLevel(): Int {
        val os = System.getProperty("os.name").lowercase()
        
        return try {
            when {
                os.contains("windows") -> getWindowsBatteryLevel()
                os.contains("mac") -> getMacBatteryLevel()
                os.contains("linux") -> getLinuxBatteryLevel()
                else -> -1
            }
        } catch (e: Exception) {
            -1
        }
    }
    
    private fun getWindowsBatteryLevel(): Int {
        val process = Runtime.getRuntime().exec("WMIC Path Win32_Battery Get EstimatedChargeRemaining")
        val reader = BufferedReader(InputStreamReader(process.inputStream))
        reader.readLine() // skip header
        val line = reader.readLine()
        return line?.trim()?.toIntOrNull() ?: -1
    }
    
    private fun getMacBatteryLevel(): Int {
        val process = Runtime.getRuntime().exec(arrayOf("bash", "-c", "pmset -g batt | grep -Eo '\\d+%' | tr -d '%'"))
        val reader = BufferedReader(InputStreamReader(process.inputStream))
        val line = reader.readLine()
        return line?.trim()?.toIntOrNull() ?: -1
    }
    
    private fun getLinuxBatteryLevel(): Int {
        val process = Runtime.getRuntime().exec(arrayOf("bash", "-c", "cat /sys/class/power_supply/BAT0/capacity"))
        val reader = BufferedReader(InputStreamReader(process.inputStream))
        val line = reader.readLine()
        return line?.trim()?.toIntOrNull() ?: -1
    }
}
