package com.riseup.hzn.ui.sleep

import java.time.LocalTime

object SleepTimeCalc {
    /**
     * Suggest bedtimes based on sleep cycles.
     * One cycle = 90 minutes.
     * We add fallAsleepMinutes before the first cycle so the user actually falls asleep.
     */
    fun suggestBedtimes(
        wake: LocalTime,
        cycles: List<Int>,
        fallAsleepMinutes: Int
    ): List<LocalTime> {
        return cycles.map { c ->
            val total = c * 90 + fallAsleepMinutes
            wake.minusMinutes(total.toLong())
        }
    }
}
