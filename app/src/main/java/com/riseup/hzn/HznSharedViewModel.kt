package com.riseup.hzn

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.map

class HznSharedViewModel : ViewModel() {

    enum class Mood { ENERGIQUE, ZEN, FATIGUE, TRISTE, BOOSTE }

    private val _selectedMood = MutableLiveData<Mood?>(null)
    val selectedMood: LiveData<Mood?> = _selectedMood

    fun selectMood(mood: Mood) { _selectedMood.value = mood }

    data class RoutineItem(val title: String, val desc: String)

    // Génère la routine en fonction de l’humeur sélectionnée
    val routine: LiveData<List<RoutineItem>> = _selectedMood.map { mood ->
        when (mood) {
            Mood.ENERGIQUE -> listOf(
                RoutineItem("S'entraîner 20 min", "Échauffement + HIIT léger"),
                RoutineItem("Planifier la journée", "3 objectifs prioritaires"),
                RoutineItem("Hydratation", "Boire 500 ml d'eau"),
            )
            Mood.ZEN -> listOf(
                RoutineItem("Respiration 4-7-8", "5 minutes"),
                RoutineItem("Lecture calme", "10 minutes"),
                RoutineItem("Balade", "15 minutes dehors"),
            )
            Mood.FATIGUE -> listOf(
                RoutineItem("Étirements doux", "5 minutes"),
                RoutineItem("Sieste power nap", "15–20 minutes"),
                RoutineItem("Eau + snack", "Eau + fruit/oléagineux"),
            )
            Mood.TRISTE -> listOf(
                RoutineItem("Gratitude", "Note 3 choses positives"),
                RoutineItem("Parler à un proche", "Un petit message"),
                RoutineItem("Marche", "10 minutes au calme"),
            )
            Mood.BOOSTE -> listOf(
                RoutineItem("Sprint focus", "Pomodoro 25 min"),
                RoutineItem("Projet perso", "30 minutes"),
                RoutineItem("Encourager quelqu'un", "Dans la communauté"),
            )
            null -> emptyList()
        }
    }
}
