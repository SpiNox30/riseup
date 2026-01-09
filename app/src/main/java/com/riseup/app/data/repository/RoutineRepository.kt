package com.riseup.app.data.repository

import com.riseup.app.SClient

import com.riseup.app.data.model.Routine
import com.riseup.app.data.model.RoutineStep
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Columns
import kotlinx.serialization.json.Json
import kotlinx.serialization.builtins.ListSerializer

object RoutineRepository {

    private val supabase = SClient.supabase

    suspend fun getRoutines(userId: String): List<Routine> {
        return try {
            val response = supabase.from("routines")
                .select(Columns.raw("id, user_id, name, type, scheduled_time, is_active, created_at, updated_at")) {
                    filter {
                        eq("user_id", userId)
                    }
                }
            
            Json.decodeFromString(
                ListSerializer(Routine.serializer()),
                response.data
            )
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun getRoutineById(routineId: String): Routine? {
        return try {
            val response = supabase.from("routines")
                .select(Columns.raw("id, user_id, name, type, scheduled_time, is_active, created_at, updated_at")) {
                    filter {
                        eq("id", routineId)
                    }
                }
            
            val routines = Json.decodeFromString(
                ListSerializer(Routine.serializer()),
                response.data
            )
            routines.firstOrNull()
        } catch (e: Exception) {
            null
        }
    }

    suspend fun getRoutineSteps(routineId: String): List<RoutineStep> {
        return try {
            val response = supabase.from("routine_steps")
                .select(Columns.raw("id, routine_id, name, description, order_index, duration_minutes")) {
                    filter {
                        eq("routine_id", routineId)
                    }
                }
            
            Json.decodeFromString(
                ListSerializer(RoutineStep.serializer()),
                response.data
            )
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun createRoutine(routine: Routine): Boolean {
        return try {
            supabase.from("routines").insert(routine)
            true
        } catch (e: Exception) {
            false
        }
    }

    suspend fun updateRoutine(routineId: String, updates: Map<String, Any>): Boolean {
        return try {
            supabase.from("routines").update(updates) {
                filter {
                    eq("id", routineId)
                }
            }
            true
        } catch (e: Exception) {
            false
        }
    }

    suspend fun deleteRoutine(routineId: String): Boolean {
        return try {
            supabase.from("routines").delete {
                filter {
                    eq("id", routineId)
                }
            }
            true
        } catch (e: Exception) {
            false
        }
    }
}
