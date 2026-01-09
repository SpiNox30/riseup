package com.riseup.app.data.repository

import com.riseup.app.SClient

import com.riseup.app.data.model.SleepSession
import com.riseup.app.data.model.SleepInsight
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Columns
import kotlinx.serialization.json.Json
import kotlinx.serialization.builtins.ListSerializer

object SleepRepository {

    private val supabase = SClient.supabase

    suspend fun getSleepSessions(userId: String, limit: Int = 30): List<SleepSession> {
        return try {
            val response = supabase.from("sleep_sessions")
                .select(Columns.raw("id, user_id, bed_time, wake_time, duration_minutes, sleep_cycles, quality, notes, created_at")) {
                    filter {
                        eq("user_id", userId)
                    }
                    limit(limit.toLong())
                }
            
            Json.decodeFromString(
                ListSerializer(SleepSession.serializer()),
                response.data
            )
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun getLastSleepSession(userId: String): SleepSession? {
        val sessions = getSleepSessions(userId, 1)
        return sessions.firstOrNull()
    }

    suspend fun startSleepSession(userId: String, bedTime: String): Boolean {
        return try {
            val session = SleepSession(
                user_id = userId,
                bed_time = bedTime
            )
            supabase.from("sleep_sessions").insert(session)
            true
        } catch (e: Exception) {
            false
        }
    }

    suspend fun endSleepSession(sessionId: String, wakeTime: String, quality: Int, notes: String): Boolean {
        return try {
            supabase.from("sleep_sessions").update(
                mapOf(
                    "wake_time" to wakeTime,
                    "quality" to quality,
                    "notes" to notes
                )
            ) {
                filter {
                    eq("id", sessionId)
                }
            }
            true
        } catch (e: Exception) {
            false
        }
    }

    suspend fun getInsights(userId: String, limit: Int = 10): List<SleepInsight> {
        return try {
            val response = supabase.from("sleep_insights")
                .select(Columns.raw("id, user_id, insight_type, title, message, icon, created_at")) {
                    filter {
                        eq("user_id", userId)
                    }
                    limit(limit.toLong())
                }
            
            Json.decodeFromString(
                ListSerializer(SleepInsight.serializer()),
                response.data
            )
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun getAverageSleepDuration(userId: String, days: Int = 7): Int {
        // This would ideally be a SQL aggregate query
        val sessions = getSleepSessions(userId, days)
        if (sessions.isEmpty()) return 0
        return sessions.map { it.duration_minutes }.average().toInt()
    }

    suspend fun getAverageSleepQuality(userId: String, days: Int = 7): Float {
        val sessions = getSleepSessions(userId, days)
        if (sessions.isEmpty()) return 0f
        return sessions.map { it.quality }.average().toFloat()
    }
}
