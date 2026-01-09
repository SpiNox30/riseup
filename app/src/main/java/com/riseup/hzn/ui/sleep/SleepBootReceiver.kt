package com.riseup.hzn.ui.sleep

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

/**
 * Re-planifie les rappels après un redémarrage.
 */
class SleepBootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != Intent.ACTION_BOOT_COMPLETED) return

        val prefs = SleepPrefs(context)
        prefs.getSelectedBedtime()?.let { SleepScheduleManager.scheduleDailyBedtimeReminder(context, it) }
        prefs.getWakeTime()?.let { SleepScheduleManager.scheduleDailyWakeReminder(context, it) }
    }
}
