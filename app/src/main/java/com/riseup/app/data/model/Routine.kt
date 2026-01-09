package com.riseup.app.data.model

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable
data class Routine(
    val id: String = "",
    val user_id: String = "",
    val name: String = "",
    val type: String = "morning", // morning or evening
    val scheduled_time: String = "07:00:00",
    val is_active: Boolean = true,
    val steps: List<RoutineStep> = emptyList(),
    val created_at: String = "",
    val updated_at: String = ""
)

@Serializable
data class RoutineStep(
    val id: String = "",
    val routine_id: String = "",
    val name: String = "",
    val description: String = "",
    val order_index: Int = 0,
    val duration_minutes: Int = 5
)

@Serializable
data class RoutineCompletion(
    val id: String = "",
    val user_id: String = "",
    val routine_id: String = "",
    val completed_at: String = "",
    val completion_time_minutes: Int = 0
)
