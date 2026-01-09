package com.riseup.hzn.ui.sleep

import android.content.Context
import java.time.LocalTime

class SleepPrefs(context: Context) {

    private val prefs = context.getSharedPreferences("riseup_sleep", Context.MODE_PRIVATE)

    fun setWakeTime(time: LocalTime) {
        prefs.edit().putString(KEY_WAKE, time.toString()).apply()
    }

    fun getWakeTime(): LocalTime? {
        val v = prefs.getString(KEY_WAKE, null) ?: return null
        return runCatching { LocalTime.parse(v) }.getOrNull()
    }

    fun setSelectedBedtime(time: LocalTime) {
        prefs.edit().putString(KEY_BED, time.toString()).apply()
    }

    fun getSelectedBedtime(): LocalTime? {
        val v = prefs.getString(KEY_BED, null) ?: return null
        return runCatching { LocalTime.parse(v) }.getOrNull()
    }

    companion object {
        private const val KEY_WAKE = "wake_time"
        private const val KEY_BED = "bed_time"
    }
}
