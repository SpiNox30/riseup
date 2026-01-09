package com.riseup.hzn.ui.sleep

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.riseup.app.R
import com.riseup.hzn.HorizonMainActivity

object SleepNotifications {

    private const val CHANNEL_ID = "riseup_sleep"

    private fun ensureChannel(context: Context) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return
        val mgr = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        if (mgr.getNotificationChannel(CHANNEL_ID) != null) return

        val channel = NotificationChannel(
            CHANNEL_ID,
            context.getString(R.string.hzn_sleep_channel_name),
            NotificationManager.IMPORTANCE_DEFAULT
        ).apply {
            description = context.getString(R.string.hzn_sleep_channel_desc)
        }
        mgr.createNotificationChannel(channel)
    }

    fun showBedtime(context: Context) {
        ensureChannel(context)
        val pending = openAppPendingIntent(context)
        val n = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.mipmap.ic_launcher)
            .setContentTitle(context.getString(R.string.hzn_sleep_notif_bed_title))
            .setContentText(context.getString(R.string.hzn_sleep_notif_bed_text))
            .setAutoCancel(true)
            .setContentIntent(pending)
            .build()

        NotificationManagerCompat.from(context).notify(7101, n)
    }

    fun showWake(context: Context) {
        ensureChannel(context)
        val pending = openAppPendingIntent(context)
        val n = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.mipmap.ic_launcher)
            .setContentTitle(context.getString(R.string.hzn_sleep_notif_wake_title))
            .setContentText(context.getString(R.string.hzn_sleep_notif_wake_text))
            .setAutoCancel(true)
            .setContentIntent(pending)
            .build()

        NotificationManagerCompat.from(context).notify(7102, n)
    }

    private fun openAppPendingIntent(context: Context): PendingIntent {
        val intent = Intent(context, HorizonMainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        val flags = PendingIntent.FLAG_UPDATE_CURRENT or
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) PendingIntent.FLAG_IMMUTABLE else 0
        return PendingIntent.getActivity(context, 0, intent, flags)
    }
}
