package com.riseup.app.data.repository

import com.riseup.app.SClient

import com.riseup.app.data.model.Alarm
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Columns
import kotlinx.serialization.json.Json
import kotlinx.serialization.builtins.ListSerializer

object AlarmRepository {

    private val supabase = SClient.supabase

    suspend fun getAlarms(userId: String): List<Alarm> {
        return try {
            val response = supabase.from("alarms")
                .select(Columns.raw("id, user_id, time, label, is_enabled, repeat_days, sound_uri, vibrate, created_at, updated_at")) {
                    filter {
                        eq("user_id", userId)
                    }
                }
            
            Json.decodeFromString(
                ListSerializer(Alarm.serializer()),
                response.data
            )
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun createAlarm(alarm: Alarm): Boolean {
        return try {
            supabase.from("alarms").insert(alarm)
            true
        } catch (e: Exception) {
            false
        }
    }

    suspend fun updateAlarm(alarmId: String, updates: Map<String, Any>): Boolean {
        return try {
            supabase.from("alarms").update(updates) {
                filter {
                    eq("id", alarmId)
                }
            }
            true
        } catch (e: Exception) {
            false
        }
    }

    suspend fun deleteAlarm(alarmId: String): Boolean {
        return try {
            supabase.from("alarms").delete {
                filter {
                    eq("id", alarmId)
                }
            }
            true
        } catch (e: Exception) {
            false
        }
    }

    suspend fun toggleAlarm(alarmId: String, enabled: Boolean): Boolean {
        return updateAlarm(alarmId, mapOf("is_enabled" to enabled))
    }
}
