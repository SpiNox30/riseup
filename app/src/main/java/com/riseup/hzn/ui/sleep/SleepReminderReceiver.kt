package com.riseup.hzn.ui.sleep

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class SleepReminderReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        val prefs = SleepPrefs(context)

        when (intent.action) {
            ACTION_BEDTIME -> {
                SleepNotifications.showBedtime(context)
                prefs.getSelectedBedtime()?.let {
                    SleepScheduleManager.scheduleDailyBedtimeReminder(context, it)
                }
            }
            ACTION_WAKE -> {
                SleepNotifications.showWake(context)
                prefs.getWakeTime()?.let {
                    SleepScheduleManager.scheduleDailyWakeReminder(context, it)
                }
            }
        }
    }

    companion object {
        const val ACTION_BEDTIME = "com.riseup.hzn.ACTION_BEDTIME"
        const val ACTION_WAKE = "com.riseup.hzn.ACTION_WAKE"
    }
}
