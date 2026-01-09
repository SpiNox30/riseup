package com.riseup.app.ui.sleep

import com.riseup.app.SClient

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.riseup.app.data.model.SleepSession
import com.riseup.app.data.repository.SleepRepository
import io.github.jan.supabase.gotrue.auth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

class SleepViewModel : ViewModel() {

    private val _currentSession = MutableStateFlow<SleepSession?>(null)
    val currentSession: StateFlow<SleepSession?> = _currentSession

    private val _isTracking = MutableStateFlow(false)
    val isTracking: StateFlow<Boolean> = _isTracking

    private val _recommendedWakeTimes = MutableStateFlow<List<String>>(emptyList())
    val recommendedWakeTimes: StateFlow<List<String>> = _recommendedWakeTimes

    init {
        calculateWakeTimes()
    }

    fun startSleep() {
        viewModelScope.launch {
            try {
                val userId = SClient.supabase.auth.currentUserOrNull()?.id ?: return@launch
                val bedTime = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
                
                val success = SleepRepository.startSleepSession(userId, bedTime)
                if (success) {
                    _isTracking.value = true
                }
            } catch (e: Exception) {
                // Handle error
            }
        }
    }

    fun endSleep(quality: Int, notes: String) {
        viewModelScope.launch {
            try {
                val sessionId = _currentSession.value?.id ?: return@launch
                val wakeTime = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
                
                val success = SleepRepository.endSleepSession(sessionId, wakeTime, quality, notes)
                if (success) {
                    _isTracking.value = false
                    _currentSession.value = null
                }
            } catch (e: Exception) {
                // Handle error
            }
        }
    }

    fun calculateWakeTimes() {
        val now = LocalDateTime.now()
        val times = mutableListOf<String>()
        
        // Sleep cycles of 90 minutes + 14 minutes to fall asleep
        val cycleMinutes = 90
        val fallAsleepMinutes = 14
        
        // Calculate for 5, 6, and 7 cycles
        for (cycles in 5..7) {
            val totalMinutes = (cycles * cycleMinutes) + fallAsleepMinutes
            val wakeTime = now.plusMinutes(totalMinutes.toLong())
            times.add(wakeTime.format(DateTimeFormatter.ofPattern("HH:mm")))
        }
        
        _recommendedWakeTimes.value = times
    }
}
