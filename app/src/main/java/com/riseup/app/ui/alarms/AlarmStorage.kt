package com.riseup.app.ui.alarms

import android.content.Context
import android.content.SharedPreferences
import com.riseup.app.data.model.Alarm
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

/**
 * Gestionnaire de persistance locale des alarmes
 */
object AlarmStorage {
    private const val PREFS_NAME = "riseup_alarms"
    private const val KEY_ALARMS = "alarms_list"
    
    private val json = Json { 
        ignoreUnknownKeys = true
        encodeDefaults = true
    }
    
    fun saveAlarms(context: Context, alarms: List<Alarm>) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val alarmsJson = json.encodeToString(alarms)
        prefs.edit().putString(KEY_ALARMS, alarmsJson).apply()
    }
    
    fun loadAlarms(context: Context): List<Alarm> {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val alarmsJson = prefs.getString(KEY_ALARMS, null) ?: return emptyList()
        
        return try {
            json.decodeFromString<List<Alarm>>(alarmsJson)
        } catch (e: Exception) {
            emptyList()
        }
    }
    
    fun addAlarm(context: Context, alarm: Alarm) {
        val currentAlarms = loadAlarms(context).toMutableList()
        currentAlarms.add(alarm)
        saveAlarms(context, currentAlarms)
    }
    
    fun updateAlarm(context: Context, alarmId: String, updatedAlarm: Alarm) {
        val alarms = loadAlarms(context).map { 
            if (it.id == alarmId) updatedAlarm else it 
        }
        saveAlarms(context, alarms)
    }
    
    fun deleteAlarm(context: Context, alarmId: String) {
        val alarms = loadAlarms(context).filter { it.id != alarmId }
        saveAlarms(context, alarms)
    }
}
