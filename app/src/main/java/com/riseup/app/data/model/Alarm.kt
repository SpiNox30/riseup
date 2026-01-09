package com.riseup.app.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Alarm(
    val id: String = "",
    val user_id: String = "",
    val time: String = "07:00:00",
    val label: String = "",
    val is_enabled: Boolean = true,
    val repeat_days: String = "1,2,3,4,5", // 1=Mon, 7=Sun
    val sound_uri: String = "",
    val vibrate: Boolean = true,
    val created_at: String = "",
    val updated_at: String = ""
) {
    fun getRepeatDaysAsList(): List<Int> {
        return if (repeat_days.isEmpty()) emptyList()
        else repeat_days.split(",").mapNotNull { it.toIntOrNull() }
    }

    fun getDaysString(): String {
        val days = getRepeatDaysAsList()
        if (days.isEmpty()) return "Une fois"
        if (days.size == 7) return "Tous les jours"
        
        val dayNames = mapOf(
            1 to "Lun", 2 to "Mar", 3 to "Mer", 
            4 to "Jeu", 5 to "Ven", 6 to "Sam", 7 to "Dim"
        )
        return days.mapNotNull { dayNames[it] }.joinToString(", ")
    }
}
