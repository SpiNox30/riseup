package com.riseup.app.data.model

import kotlinx.serialization.Serializable

@Serializable
data class SleepSession(
    val id: String = "",
    val user_id: String = "",
    val bed_time: String = "",
    val wake_time: String? = null,
    val duration_minutes: Int = 0,
    val sleep_cycles: Int = 0,
    val quality: Int = 3, // 1-5 scale
    val notes: String = "",
    val created_at: String = ""
) {
    fun getQualityString(): String {
        return when (quality) {
            1 -> "Très mauvaise"
            2 -> "Mauvaise"
            3 -> "Moyenne"
            4 -> "Bonne"
            5 -> "Excellente"
            else -> "N/A"
        }
    }

    fun getQualityEmoji(): String {
        return when (quality) {
            1 -> "😫"
            2 -> "😕"
            3 -> "😐"
            4 -> "😊"
            5 -> "😴"
            else -> "❓"
        }
    }

    fun getDurationFormatted(): String {
        val hours = duration_minutes / 60
        val mins = duration_minutes % 60
        return "${hours}h ${mins}m"
    }
}

@Serializable
data class SleepInsight(
    val id: String = "",
    val user_id: String = "",
    val insight_type: String = "", // pattern, recommendation, achievement, alert
    val title: String = "",
    val message: String = "",
    val icon: String = "💡",
    val created_at: String = ""
)
