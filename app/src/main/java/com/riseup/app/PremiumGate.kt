package com.riseup.app

import android.content.Context

object PremiumGate {
    private const val PREFS = "riseup_prefs"
    private const val KEY_PREMIUM = "is_premium"

    fun isPremium(context: Context): Boolean {
        return context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getBoolean(KEY_PREMIUM, false)
    }

    fun setPremium(context: Context, value: Boolean) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit().putBoolean(KEY_PREMIUM, value).apply()
    }
}
