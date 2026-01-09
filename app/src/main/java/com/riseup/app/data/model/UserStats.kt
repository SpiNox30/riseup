package com.riseup.app.data.model

import kotlinx.serialization.Serializable

@Serializable
data class UserGoal(
    val id: String = "",
    val user_id: String = "",
    val goal_type: String = "", // sleep_duration, sleep_quality, routine_consistency
    val target_value: Int = 0,
    val current_value: Int = 0,
    val is_active: Boolean = true,
    val created_at: String = ""
) {
    fun getProgressPercentage(): Int {
        if (target_value == 0) return 0
        return ((current_value.toFloat() / target_value) * 100).toInt().coerceIn(0, 100)
    }
}

@Serializable
data class DashboardStats(
    val streak_days: Int = 0,
    val last_sleep_duration: String = "0h 0m",
    val last_sleep_quality: Int = 3,
    val last_sleep_cycles: Int = 0,
    val today_routines: List<Routine> = emptyList(),
    val avg_sleep_duration: String = "0h 0m",
    val avg_sleep_quality: Float = 0f
)
