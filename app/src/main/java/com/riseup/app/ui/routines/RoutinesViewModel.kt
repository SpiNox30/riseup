package com.riseup.app.ui.routines

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.riseup.app.SClient
import com.riseup.app.data.model.Routine
import com.riseup.app.data.repository.RoutineRepository
import io.github.jan.supabase.gotrue.auth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class RoutinesViewModel : ViewModel() {
    private val repository = RoutineRepository
    private val _routines = MutableStateFlow<List<Routine>>(emptyList())
    val routines: StateFlow<List<Routine>> = _routines
    
    private val _selectedFilter = MutableStateFlow("Tous")
    val selectedFilter: StateFlow<String> = _selectedFilter
    
    init {
        loadRoutines()
    }
    
    fun loadRoutines() {
        viewModelScope.launch {
            try {
                val user = SClient.supabase.auth.currentUserOrNull()
                
                if (user != null) {
                    val supabaseRoutines = repository.getRoutines(user.id)
                    _routines.value = supabaseRoutines
                } else {
                    _routines.value = getDemoRoutines()
                }
            } catch (e: Exception) {
                _routines.value = getDemoRoutines()
            }
        }
    }
    
    fun setFilter(filter: String) {
        _selectedFilter.value = filter
    }
    
    fun getFilteredRoutines(): StateFlow<List<Routine>> {
        val filtered = MutableStateFlow<List<Routine>>(emptyList())
        viewModelScope.launch {
            _routines.collect { routines ->
                filtered.value = when (_selectedFilter.value) {
                    "Matin" -> routines.filter { it.type == "morning" }
                    "Soir" -> routines.filter { it.type == "evening" }
                    else -> routines
                }
            }
        }
        return filtered
    }
    
    private fun getDemoRoutines(): List<Routine> {
        return listOf(
            Routine(id = "1", user_id = "demo", name = "Réveil énergisant", type = "morning", scheduled_time = "06:00:00", is_active = true),
            Routine(id = "2", user_id = "demo", name = "Méditation matinale", type = "morning", scheduled_time = "06:30:00", is_active = true),
            Routine(id = "3", user_id = "demo", name = "Routine sportive", type = "morning", scheduled_time = "07:00:00", is_active = false),
            Routine(id = "4", user_id = "demo", name = "Préparation coucher", type = "evening", scheduled_time = "21:00:00", is_active = true),
            Routine(id = "5", user_id = "demo", name = "Lecture du soir", type = "evening", scheduled_time = "21:30:00", is_active = true),
            Routine(id = "6", user_id = "demo", name = "Relaxation", type = "evening", scheduled_time = "22:00:00", is_active = false)
        )
    }
}
