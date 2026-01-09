package com.riseup.app

import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.NotificationManagerCompat

/**
 * Utility pour demander les permissions RTMode/batterie au runtime
 * Résout le problème "RTMode: has no permission"
 */
object PermissionHelper {

    /**
     * Vérifie et demande les permissions critiques RTMode
     */
    fun checkAndRequestRTModePermissions(activity: AppCompatActivity) {
        val missingPermissions = mutableListOf<String>()
        
        // 1) Vérifier permission batterie
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            val powerManager = activity.getSystemService(android.content.Context.POWER_SERVICE) 
                as android.os.PowerManager
            
            if (!powerManager.isIgnoringBatteryOptimizations(activity.packageName)) {
                missingPermissions.add("Optimisation batterie")
            }
        }
        
        // 2) Vérifier permission overlay
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (!Settings.canDrawOverlays(activity)) {
                missingPermissions.add("Affichage par-dessus d'autres apps")
            }
        }
        
        // 3) Vérifier permission notifications (Android 13+)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            val notifManager = NotificationManagerCompat.from(activity)
            if (!notifManager.areNotificationsEnabled()) {
                missingPermissions.add("Notifications")
            }
        }
        
        // Afficher dialogue si permissions manquantes
        if (missingPermissions.isNotEmpty()) {
            showPermissionDialog(activity, missingPermissions)
        }
    }

    /**
     * Affiche un dialogue expliquant pourquoi ces permissions sont nécessaires
     */
    private fun showPermissionDialog(
        activity: AppCompatActivity, 
        missingPermissions: List<String>
    ) {
        val message = buildString {
            append("🔒 Permissions manquantes pour RTMode :\n\n")
            missingPermissions.forEach { 
                append("• $it\n") 
            }
            append("\nCes permissions permettent à RiseUp de :\n")
            append("✓ Envoyer vos rappels de sommeil\n")
            append("✓ Fonctionner en arrière-plan\n")
            append("✓ Économiser votre batterie\n")
        }
        
        AlertDialog.Builder(activity)
            .setTitle("Permissions requises")
            .setMessage(message)
            .setPositiveButton("Autoriser") { _, _ ->
                openPermissionSettings(activity, missingPermissions)
            }
            .setNegativeButton("Plus tard", null)
            .show()
    }

    /**
     * Ouvre les pages de paramètres pour activer les permissions
     */
    private fun openPermissionSettings(
        activity: AppCompatActivity,
        missingPermissions: List<String>
    ) {
        // Priorité : Batterie > Overlay > Notifications
        when {
            missingPermissions.contains("Optimisation batterie") -> {
                openBatteryOptimizationSettings(activity)
            }
            missingPermissions.contains("Affichage par-dessus d'autres apps") -> {
                openOverlaySettings(activity)
            }
            missingPermissions.contains("Notifications") -> {
                openNotificationSettings(activity)
            }
        }
    }

    /**
     * Ouvre les paramètres d'optimisation batterie
     */
    fun openBatteryOptimizationSettings(activity: AppCompatActivity) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            try {
                val intent = Intent(Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS).apply {
                    data = Uri.parse("package:${activity.packageName}")
                }
                activity.startActivity(intent)
            } catch (e: Exception) {
                // Fallback : ouvrir paramètres batterie généraux
                activity.startActivity(Intent(Settings.ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS))
            }
        }
    }

    /**
     * Ouvre les paramètres overlay
     */
    fun openOverlaySettings(activity: AppCompatActivity) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            try {
                val intent = Intent(
                    Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:${activity.packageName}")
                )
                activity.startActivity(intent)
            } catch (e: Exception) {
                activity.startActivity(Intent(Settings.ACTION_MANAGE_APPLICATIONS_SETTINGS))
            }
        }
    }

    /**
     * Ouvre les paramètres notifications
     */
    fun openNotificationSettings(activity: AppCompatActivity) {
        try {
            val intent = Intent().apply {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    action = Settings.ACTION_APP_NOTIFICATION_SETTINGS
                    putExtra(Settings.EXTRA_APP_PACKAGE, activity.packageName)
                } else {
                    action = Settings.ACTION_APPLICATION_DETAILS_SETTINGS
                    data = Uri.parse("package:${activity.packageName}")
                }
            }
            activity.startActivity(intent)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
