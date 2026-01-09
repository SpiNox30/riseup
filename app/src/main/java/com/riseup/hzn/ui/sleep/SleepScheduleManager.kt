package com.riseup.hzn.ui.sleep

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneId

object SleepScheduleManager {

    private const val REQ_BED = 6101
    private const val REQ_WAKE = 6102

    fun scheduleDailyBedtimeReminder(context: Context, bedtime: LocalTime) {
        scheduleExactDaily(context, bedtime, REQ_BED, SleepReminderReceiver.ACTION_BEDTIME)
    }

    fun scheduleDailyWakeReminder(context: Context, wakeTime: LocalTime) {
        scheduleExactDaily(context, wakeTime, REQ_WAKE, SleepReminderReceiver.ACTION_WAKE)
    }

    private fun scheduleExactDaily(
        context: Context,
        time: LocalTime,
        requestCode: Int,
        action: String
    ) {
        val am = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager

        val intent = Intent(context, SleepReminderReceiver::class.java).apply {
            this.action = action
        }

        val flags = PendingIntent.FLAG_UPDATE_CURRENT or
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) PendingIntent.FLAG_IMMUTABLE else 0

        val pi = PendingIntent.getBroadcast(context, requestCode, intent, flags)

        // Compute next trigger time
        val zone = ZoneId.systemDefault()
        val today = LocalDate.now(zone)
        var trigger = today.atTime(time).atZone(zone).toInstant().toEpochMilli()
        val now = System.currentTimeMillis()
        if (trigger <= now) {
            trigger = today.plusDays(1).atTime(time).atZone(zone).toInstant().toEpochMilli()
        }

        am.cancel(pi)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, trigger, pi)
        } else {
            am.setExact(AlarmManager.RTC_WAKEUP, trigger, pi)
        }
    }
}
