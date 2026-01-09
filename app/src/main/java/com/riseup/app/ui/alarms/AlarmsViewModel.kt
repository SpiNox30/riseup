package com.riseup.app.ui.alarms

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.riseup.app.SClient
import com.riseup.app.data.model.Alarm
import com.riseup.app.data.repository.AlarmRepository
import io.github.jan.supabase.gotrue.auth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.util.UUID

class AlarmsViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = AlarmRepository
    private val _alarms = MutableStateFlow<List<Alarm>>(emptyList())
    val alarms: StateFlow<List<Alarm>> = _alarms
    
    init {
        loadAlarms()
    }
    
    fun loadAlarms() {
        viewModelScope.launch {
            try {
                val user = SClient.supabase.auth.currentUserOrNull()
                
                if (user != null) {
                    val supabaseAlarms = repository.getAlarms(user.id)
                    _alarms.value = supabaseAlarms
                } else {
                    val localAlarms = AlarmStorage.loadAlarms(getApplication())
                    _alarms.value = localAlarms
                }
            } catch (e: Exception) {
                val localAlarms = AlarmStorage.loadAlarms(getApplication())
                _alarms.value = localAlarms
            }
        }
    }
    
    fun createAlarm(time: String, label: String, repeatDays: String) {
        viewModelScope.launch {
            try {
                val user = SClient.supabase.auth.currentUserOrNull()
                val userId = user?.id ?: "local_user"
                
                val newAlarm = Alarm(
                    id = UUID.randomUUID().toString(),
                    user_id = userId,
                    time = time,
                    label = label,
                    is_enabled = true,
                    repeat_days = repeatDays
                )
                
                if (user != null) {
                    repository.createAlarm(newAlarm)
                } else {
                    AlarmStorage.addAlarm(getApplication(), newAlarm)
                }
                
                loadAlarms()
            } catch (e: Exception) {
                val userId = "local_user"
                val newAlarm = Alarm(
                    id = UUID.randomUUID().toString(),
                    user_id = userId,
                    time = time,
                    label = label,
                    is_enabled = true,
                    repeat_days = repeatDays
                )
                AlarmStorage.addAlarm(getApplication(), newAlarm)
                loadAlarms()
            }
        }
    }
    
    fun toggleAlarm(alarmId: String) {
        viewModelScope.launch {
            try {
                val alarm = _alarms.value.find { it.id == alarmId } ?: return@launch
                val newEnabledState = !alarm.is_enabled
                
                val user = SClient.supabase.auth.currentUserOrNull()
                if (user != null) {
                    repository.updateAlarm(alarmId, mapOf("is_enabled" to newEnabledState))
                } else {
                    val updatedAlarm = alarm.copy(is_enabled = newEnabledState)
                    AlarmStorage.updateAlarm(getApplication(), alarmId, updatedAlarm)
                }
                
                loadAlarms()
            } catch (e: Exception) {
                val alarm = _alarms.value.find { it.id == alarmId } ?: return@launch
                val updatedAlarm = alarm.copy(is_enabled = !alarm.is_enabled)
                AlarmStorage.updateAlarm(getApplication(), alarmId, updatedAlarm)
                loadAlarms()
            }
        }
    }
    
    fun deleteAlarm(alarmId: String) {
        viewModelScope.launch {
            try {
                val user = SClient.supabase.auth.currentUserOrNull()
                if (user != null) {
                    repository.deleteAlarm(alarmId)
                } else {
                    AlarmStorage.deleteAlarm(getApplication(), alarmId)
                }
                
                loadAlarms()
            } catch (e: Exception) {
                AlarmStorage.deleteAlarm(getApplication(), alarmId)
                loadAlarms()
            }
        }
    }
}
