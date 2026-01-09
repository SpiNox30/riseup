package com.riseup.app.ui.stats

import com.riseup.app.SClient

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.riseup.app.data.model.SleepInsight
import com.riseup.app.data.model.SleepSession
import com.riseup.app.data.repository.SleepRepository
import io.github.jan.supabase.gotrue.auth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class StatisticsViewModel : ViewModel() {

    private val _sessions = MutableStateFlow<List<SleepSession>>(emptyList())
    val sessions: StateFlow<List<SleepSession>> = _sessions

    private val _insights = MutableStateFlow<List<SleepInsight>>(emptyList())
    val insights: StateFlow<List<SleepInsight>> = _insights

    private val _avgDuration = MutableStateFlow("0h 0m")
    val avgDuration: StateFlow<String> = _avgDuration

    private val _avgQuality = MutableStateFlow(0f)
    val avgQuality: StateFlow<Float> = _avgQuality

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private var currentPeriod = 7 // days

    init {
        loadStatistics(7)
    }

    fun loadStatistics(days: Int) {
        currentPeriod = days
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val userId = SClient.supabase.auth.currentUserOrNull()?.id ?: return@launch

                // Get sessions
                val sessionsList = SleepRepository.getSleepSessions(userId, days)
                _sessions.value = sessionsList

                // Get averages
                val avgDur = SleepRepository.getAverageSleepDuration(userId, days)
                _avgDuration.value = formatDuration(avgDur)

                val avgQual = SleepRepository.getAverageSleepQuality(userId, days)
                _avgQuality.value = avgQual

                // Get insights
                _insights.value = SleepRepository.getInsights(userId, 10)

            } catch (e: Exception) {
                // Handle error
            } finally {
                _isLoading.value = false
            }
        }
    }

    private fun formatDuration(minutes: Int): String {
        val hours = minutes / 60
        val mins = minutes % 60
        return "${hours}h ${mins}m"
    }

    fun exportData() {
        // TODO: Implement PDF/CSV export (Premium feature)
    }
}
