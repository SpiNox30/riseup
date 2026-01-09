package com.riseup.app.billing

import android.app.Activity
import android.content.Context
import android.util.Log
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

/**
 * ✅ Stub NO-OP (compile direct)
 * Le module Google Billing n'est pas branché pour l'instant.
 * Quand tu voudras l'activer, on remet la vraie implémentation + la dépendance billing.
 */
object BillingManager {

    private const val TAG = "BillingManager"

    // Placeholder IDs — à remplacer quand tu seras prêt à tester via Play
    const val SKU_PREMIUM_YEAR = "premium_year"
    const val SKU_PREMIUM_MONTH = "premium_month"
    const val SKU_ADDON_QUOTES = "addon_quotes"
    const val SKU_ADDON_ROUTINE = "addon_routine"
    const val SKU_ADDON_THEME = "addon_theme"

    private val _isPremium = MutableStateFlow(false)
    val isPremium: StateFlow<Boolean> = _isPremium

    fun init(context: Context) {
        Log.w(TAG, "BillingManager stub: Billing non activé (compile mode).")
        // No-op
    }

    fun launchPurchase(activity: Activity, sku: String) {
        Log.w(TAG, "BillingManager stub: tentative d'achat ignorée. sku=$sku")
        // No-op
    }

    fun getFormattedPrice(sku: String): String? {
        // Prix inconnu en mode stub
        return null
    }
}
