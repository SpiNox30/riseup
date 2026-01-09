# ==========================================
# RISEUP ANDROID - CORRECTION TOTALE
# VERSION DEMO COMPLÈTE
# ==========================================

Write-Host "============================================" -ForegroundColor Cyan
Write-Host "   RISEUP ANDROID - CORRECTION TOTALE" -ForegroundColor Cyan
Write-Host "   VERSION DEMO COMPLÈTE" -ForegroundColor Yellow
Write-Host "============================================`n" -ForegroundColor Cyan

# ==========================================
# 1. DashboardFragment.kt
# ==========================================
Write-Host "[1/8] Correction de DashboardFragment.kt..." -ForegroundColor Yellow

$dashboardContent = @'
package com.riseup.app.ui.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.card.MaterialCardView
import com.riseup.app.R
import com.riseup.app.data.models.Routine

class DashboardFragment : Fragment() {

    private lateinit var rvTodayRoutines: RecyclerView
    private lateinit var cardNewAlarm: MaterialCardView
    private lateinit var cardStartSleep: MaterialCardView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_dashboard, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        rvTodayRoutines = view.findViewById(R.id.rvTodayRoutines)
        cardNewAlarm = view.findViewById(R.id.cardNewAlarm)
        cardStartSleep = view.findViewById(R.id.cardStartSleep)

        setupRecyclerView()
        setupClickListeners()
        
        Toast.makeText(context, "✅ Dashboard chargé avec données DEMO", Toast.LENGTH_SHORT).show()
    }

    private fun setupRecyclerView() {
        val demoRoutines = listOf(
            Routine(id = "1", name = "🌅 Routine Matin", type = "morning", isActive = true, userId = "demo"),
            Routine(id = "2", name = "🌙 Routine Soir", type = "evening", isActive = true, userId = "demo"),
            Routine(id = "3", name = "💪 Exercice", type = "morning", isActive = false, userId = "demo")
        )

        rvTodayRoutines.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = RoutineAdapter(demoRoutines) { routine ->
                Toast.makeText(context, "📋 Routine: ${routine.name}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun setupClickListeners() {
        cardNewAlarm.setOnClickListener {
            Toast.makeText(context, "⏰ Créer une nouvelle alarme", Toast.LENGTH_LONG).show()
        }

        cardStartSleep.setOnClickListener {
            Toast.makeText(context, "😴 Démarrer le suivi du sommeil", Toast.LENGTH_LONG).show()
        }
    }
}
'@

Set-Content -Path "app\src\main\java\com\riseup\app\ui\dashboard\DashboardFragment.kt" -Value $dashboardContent -Encoding UTF8 -NoNewline
Write-Host "✅ DashboardFragment.kt corrigé" -ForegroundColor Green

# ==========================================
# 2. RoutineAdapter.kt (NOUVEAU)
# ==========================================
Write-Host "`n[2/8] Création de RoutineAdapter.kt..." -ForegroundColor Yellow

$routineAdapterContent = @'
package com.riseup.app.ui.dashboard

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.riseup.app.R
import com.riseup.app.data.models.Routine

class RoutineAdapter(
    private val routines: List<Routine>,
    private val onRoutineClick: (Routine) -> Unit
) : RecyclerView.Adapter<RoutineAdapter.RoutineViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RoutineViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_routine_card, parent, false)
        return RoutineViewHolder(view)
    }

    override fun onBindViewHolder(holder: RoutineViewHolder, position: Int) {
        holder.bind(routines[position])
    }

    override fun getItemCount() = routines.size

    inner class RoutineViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvRoutineName: TextView = itemView.findViewById(R.id.tvRoutineName)
        private val tvRoutineTime: TextView = itemView.findViewById(R.id.tvRoutineTime)
        private val ivRoutineIcon: ImageView = itemView.findViewById(R.id.ivRoutineIcon)

        fun bind(routine: Routine) {
            tvRoutineName.text = routine.name
            tvRoutineTime.text = if (routine.isActive) "✅ Active" else "⏸️ Inactive"
            
            val iconRes = when (routine.type) {
                "morning" -> R.drawable.ic_sun
                "evening" -> R.drawable.ic_moon
                else -> R.drawable.ic_star
            }
            ivRoutineIcon.setImageResource(iconRes)

            itemView.setOnClickListener {
                onRoutineClick(routine)
            }
        }
    }
}
'@

Set-Content -Path "app\src\main\java\com\riseup\app\ui\dashboard\RoutineAdapter.kt" -Value $routineAdapterContent -Encoding UTF8 -NoNewline
Write-Host "✅ RoutineAdapter.kt créé" -ForegroundColor Green

# ==========================================
# 3. RoutinesFragment.kt
# ==========================================
Write-Host "`n[3/8] Correction de RoutinesFragment.kt..." -ForegroundColor Yellow

$routinesFragmentContent = @'
package com.riseup.app.ui.routines

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.chip.Chip
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.riseup.app.R
import com.riseup.app.data.models.Routine
import com.riseup.app.ui.dashboard.RoutineAdapter

class RoutinesFragment : Fragment() {

    private lateinit var rvRoutines: RecyclerView
    private lateinit var fabAddRoutine: FloatingActionButton
    private lateinit var chipAll: Chip
    private lateinit var chipMorning: Chip
    private lateinit var chipEvening: Chip

    private var allRoutines = listOf<Routine>()
    private var currentFilter = "all"

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_routines, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        rvRoutines = view.findViewById(R.id.rvRoutines)
        fabAddRoutine = view.findViewById(R.id.fabAddRoutine)
        chipAll = view.findViewById(R.id.chipAll)
        chipMorning = view.findViewById(R.id.chipMorning)
        chipEvening = view.findViewById(R.id.chipEvening)

        loadDemoData()
        setupRecyclerView()
        setupChipFilters()
        setupClickListeners()

        Toast.makeText(context, "✅ Routines chargées (DEMO)", Toast.LENGTH_SHORT).show()
    }

    private fun loadDemoData() {
        allRoutines = listOf(
            Routine(id = "1", name = "🌅 Réveil énergique", type = "morning", isActive = true, userId = "demo"),
            Routine(id = "2", name = "🥗 Petit déjeuner sain", type = "morning", isActive = true, userId = "demo"),
            Routine(id = "3", name = "💪 Sport matinal", type = "morning", isActive = false, userId = "demo"),
            Routine(id = "4", name = "📖 Lecture du soir", type = "evening", isActive = true, userId = "demo"),
            Routine(id = "5", name = "🧘 Méditation", type = "evening", isActive = true, userId = "demo"),
            Routine(id = "6", name = "🌙 Coucher 22h", type = "evening", isActive = false, userId = "demo")
        )
    }

    private fun setupRecyclerView() {
        rvRoutines.layoutManager = LinearLayoutManager(context)
        applyFilter()
    }

    private fun setupChipFilters() {
        chipAll.setOnClickListener {
            currentFilter = "all"
            applyFilter()
            Toast.makeText(context, "📋 Affichage: Toutes les routines", Toast.LENGTH_SHORT).show()
        }

        chipMorning.setOnClickListener {
            currentFilter = "morning"
            applyFilter()
            Toast.makeText(context, "🌅 Affichage: Routines du matin", Toast.LENGTH_SHORT).show()
        }

        chipEvening.setOnClickListener {
            currentFilter = "evening"
            applyFilter()
            Toast.makeText(context, "🌙 Affichage: Routines du soir", Toast.LENGTH_SHORT).show()
        }
    }

    private fun applyFilter() {
        val filteredRoutines = when (currentFilter) {
            "morning" -> allRoutines.filter { it.type == "morning" }
            "evening" -> allRoutines.filter { it.type == "evening" }
            else -> allRoutines
        }

        rvRoutines.adapter = RoutineAdapter(filteredRoutines) { routine ->
            Toast.makeText(context, "✏️ Éditer: ${routine.name}", Toast.LENGTH_LONG).show()
        }
    }

    private fun setupClickListeners() {
        fabAddRoutine.setOnClickListener {
            Toast.makeText(context, "➕ Créer une nouvelle routine", Toast.LENGTH_LONG).show()
        }
    }
}
'@

Set-Content -Path "app\src\main\java\com\riseup\app\ui\routines\RoutinesFragment.kt" -Value $routinesFragmentContent -Encoding UTF8 -NoNewline
Write-Host "✅ RoutinesFragment.kt corrigé" -ForegroundColor Green

# ==========================================
# 4. AlarmsFragment.kt
# ==========================================
Write-Host "`n[4/8] Correction de AlarmsFragment.kt..." -ForegroundColor Yellow

$alarmsFragmentContent = @'
package com.riseup.app.ui.alarms

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.riseup.app.R
import com.riseup.app.data.models.Alarm

class AlarmsFragment : Fragment() {

    private lateinit var rvAlarms: RecyclerView
    private lateinit var fabAddAlarm: FloatingActionButton

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_alarms, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        rvAlarms = view.findViewById(R.id.rvAlarms)
        fabAddAlarm = view.findViewById(R.id.fabAddAlarm)

        setupRecyclerView()
        setupClickListeners()

        Toast.makeText(context, "✅ Alarmes chargées (DEMO)", Toast.LENGTH_SHORT).show()
    }

    private fun setupRecyclerView() {
        val demoAlarms = listOf(
            Alarm(
                id = "1",
                time = "06:30",
                isEnabled = true,
                repeatDays = listOf(1, 2, 3, 4, 5),
                label = "Réveil travail",
                userId = "demo"
            ),
            Alarm(
                id = "2",
                time = "08:00",
                isEnabled = false,
                repeatDays = listOf(6, 0),
                label = "Réveil week-end",
                userId = "demo"
            ),
            Alarm(
                id = "3",
                time = "22:00",
                isEnabled = true,
                repeatDays = listOf(0, 1, 2, 3, 4, 5, 6),
                label = "Rappel coucher",
                userId = "demo"
            )
        )

        rvAlarms.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = AlarmAdapter(
                demoAlarms,
                onAlarmClick = { alarm ->
                    Toast.makeText(context, "✏️ Éditer: ${alarm.label ?: alarm.time}", Toast.LENGTH_LONG).show()
                },
                onAlarmToggle = { alarm, enabled ->
                    val status = if (enabled) "activée" else "désactivée"
                    Toast.makeText(context, "⏰ Alarme ${alarm.time} $status", Toast.LENGTH_SHORT).show()
                }
            )
        }
    }

    private fun setupClickListeners() {
        fabAddAlarm.setOnClickListener {
            Toast.makeText(context, "➕ Créer une nouvelle alarme", Toast.LENGTH_LONG).show()
        }
    }
}
'@

Set-Content -Path "app\src\main\java\com\riseup\app\ui\alarms\AlarmsFragment.kt" -Value $alarmsFragmentContent -Encoding UTF8 -NoNewline
Write-Host "✅ AlarmsFragment.kt corrigé" -ForegroundColor Green

# ==========================================
# 5. AlarmAdapter.kt (NOUVEAU)
# ==========================================
Write-Host "`n[5/8] Création de AlarmAdapter.kt..." -ForegroundColor Yellow

$alarmAdapterContent = @'
package com.riseup.app.ui.alarms

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Switch
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.riseup.app.R
import com.riseup.app.data.models.Alarm

class AlarmAdapter(
    private val alarms: List<Alarm>,
    private val onAlarmClick: (Alarm) -> Unit,
    private val onAlarmToggle: (Alarm, Boolean) -> Unit
) : RecyclerView.Adapter<AlarmAdapter.AlarmViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AlarmViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_alarm, parent, false)
        return AlarmViewHolder(view)
    }

    override fun onBindViewHolder(holder: AlarmViewHolder, position: Int) {
        holder.bind(alarms[position])
    }

    override fun getItemCount() = alarms.size

    inner class AlarmViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvAlarmTime: TextView = itemView.findViewById(R.id.tvAlarmTime)
        private val tvAlarmLabel: TextView = itemView.findViewById(R.id.tvAlarmLabel)
        private val tvRepeatDays: TextView = itemView.findViewById(R.id.tvRepeatDays)
        private val switchAlarm: Switch = itemView.findViewById(R.id.switchAlarm)

        fun bind(alarm: Alarm) {
            tvAlarmTime.text = alarm.time
            tvAlarmLabel.text = alarm.label ?: "Alarme"
            
            val daysMap = mapOf<String, String>(
                "1" to "Lun",
                "2" to "Mar",
                "3" to "Mer",
                "4" to "Jeu",
                "5" to "Ven",
                "6" to "Sam",
                "0" to "Dim"
            )
            
            val daysText = if (alarm.repeatDays.isEmpty()) {
                "Une fois"
            } else if (alarm.repeatDays.size == 7) {
                "Tous les jours"
            } else {
                alarm.repeatDays.joinToString(", ") { 
                    daysMap[it.toString()] ?: ""
                }
            }
            tvRepeatDays.text = daysText

            switchAlarm.isChecked = alarm.isEnabled
            switchAlarm.setOnCheckedChangeListener { _, isChecked ->
                onAlarmToggle(alarm, isChecked)
            }

            itemView.setOnClickListener {
                onAlarmClick(alarm)
            }
        }
    }
}
'@

Set-Content -Path "app\src\main\java\com\riseup\app\ui\alarms\AlarmAdapter.kt" -Value $alarmAdapterContent -Encoding UTF8 -NoNewline
Write-Host "✅ AlarmAdapter.kt créé" -ForegroundColor Green

# ==========================================
# 6. SleepTrackerFragment.kt
# ==========================================
Write-Host "`n[6/8] Correction de SleepTrackerFragment.kt..." -ForegroundColor Yellow

$sleepFragmentContent = @'
package com.riseup.app.ui.sleep

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.riseup.app.R

class SleepTrackerFragment : Fragment() {

    private lateinit var btnStartSleep: Button

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_sleep_tracker, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        btnStartSleep = view.findViewById(R.id.btnStartSleep)

        btnStartSleep.setOnClickListener {
            Toast.makeText(
                context,
                "😴 Suivi du sommeil démarré !\n" +
                "⏱️ Durée, cycles et qualité seront enregistrés.\n" +
                "(Fonctionnalité DEMO)",
                Toast.LENGTH_LONG
            ).show()
        }

        Toast.makeText(context, "✅ Sleep Tracker chargé (DEMO)", Toast.LENGTH_SHORT).show()
    }
}
'@

Set-Content -Path "app\src\main\java\com\riseup\app\ui\sleep\SleepTrackerFragment.kt" -Value $sleepFragmentContent -Encoding UTF8 -NoNewline
Write-Host "✅ SleepTrackerFragment.kt corrigé" -ForegroundColor Green

# ==========================================
# 7. StatisticsFragment.kt
# ==========================================
Write-Host "`n[7/8] Correction de StatisticsFragment.kt..." -ForegroundColor Yellow

$statsFragmentContent = @'
package com.riseup.app.ui.stats

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.riseup.app.R

class StatisticsFragment : Fragment() {

    private lateinit var tvTotalRoutines: TextView
    private lateinit var tvActiveAlarms: TextView
    private lateinit var tvAvgSleep: TextView
    private lateinit var tvStreak: TextView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_statistics, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        tvTotalRoutines = view.findViewById(R.id.tvTotalRoutines)
        tvActiveAlarms = view.findViewById(R.id.tvActiveAlarms)
        tvAvgSleep = view.findViewById(R.id.tvAvgSleep)
        tvStreak = view.findViewById(R.id.tvStreak)

        loadDemoStats()

        Toast.makeText(context, "✅ Statistiques chargées (DEMO)", Toast.LENGTH_SHORT).show()
    }

    private fun loadDemoStats() {
        tvTotalRoutines.text = "6 routines"
        tvActiveAlarms.text = "2 alarmes actives"
        tvAvgSleep.text = "7h 30m"
        tvStreak.text = "12 jours 🔥"
    }
}
'@

Set-Content -Path "app\src\main\java\com\riseup\app\ui\stats\StatisticsFragment.kt" -Value $statsFragmentContent -Encoding UTF8 -NoNewline
Write-Host "✅ StatisticsFragment.kt corrigé" -ForegroundColor Green

# ==========================================
# 8. ProfileFragment.kt
# ==========================================
Write-Host "`n[8/8] Correction de ProfileFragment.kt..." -ForegroundColor Yellow

$profileFragmentContent = @'
package com.riseup.app.ui.profile

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.riseup.app.HomeActivity
import com.riseup.app.R
import com.riseup.app.utils.SClient
import io.github.jan.supabase.gotrue.auth
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class ProfileFragment : Fragment() {

    private lateinit var tvUserName: TextView
    private lateinit var tvUserEmail: TextView
    private lateinit var btnUpgrade: Button
    private lateinit var btnSignOut: Button

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_profile, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        tvUserName = view.findViewById(R.id.tvUserName)
        tvUserEmail = view.findViewById(R.id.tvUserEmail)
        btnUpgrade = view.findViewById(R.id.btnUpgrade)
        btnSignOut = view.findViewById(R.id.btnSignOut)

        loadUserInfo()
        setupClickListeners()

        Toast.makeText(context, "✅ Profil chargé (DEMO)", Toast.LENGTH_SHORT).show()
    }

    private fun loadUserInfo() {
        try {
            val user = SClient.supabase.auth.currentUserOrNull()
            if (user != null) {
                tvUserName.text = user.email?.split("@")?.get(0) ?: "Utilisateur"
                tvUserEmail.text = user.email ?: "demo@riseup.app"
            } else {
                tvUserName.text = "Utilisateur DEMO"
                tvUserEmail.text = "demo@riseup.app"
            }
        } catch (e: Exception) {
            tvUserName.text = "Utilisateur DEMO"
            tvUserEmail.text = "demo@riseup.app"
        }
    }

    private fun setupClickListeners() {
        btnUpgrade.setOnClickListener {
            Toast.makeText(
                context,
                "🚀 Upgrade vers PREMIUM\n" +
                "✨ Routines illimitées\n" +
                "📊 Statistiques avancées\n" +
                "🎯 Objectifs personnalisés\n" +
                "(Fonctionnalité DEMO)",
                Toast.LENGTH_LONG
            ).show()
        }

        btnSignOut.setOnClickListener {
            Toast.makeText(context, "👋 Déconnexion...", Toast.LENGTH_SHORT).show()
            
            CoroutineScope(Dispatchers.Main).launch {
                try {
                    SClient.supabase.auth.signOut()
                } catch (e: Exception) {
                    // Ignorer l'erreur en mode DEMO
                }
                
                val intent = Intent(requireContext(), HomeActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
                requireActivity().finish()
            }
        }
    }
}
'@

Set-Content -Path "app\src\main\java\com\riseup\app\ui\profile\ProfileFragment.kt" -Value $profileFragmentContent -Encoding UTF8 -NoNewline
Write-Host "✅ ProfileFragment.kt corrigé" -ForegroundColor Green

# ==========================================
# RÉSUMÉ
# ==========================================
Write-Host "`n============================================" -ForegroundColor Cyan
Write-Host "   ✅ TOUS LES FICHIERS CORRIGÉS !" -ForegroundColor Green
Write-Host "============================================`n" -ForegroundColor Cyan

Write-Host "📦 Fichiers modifiés:" -ForegroundColor Yellow
Write-Host "  [1] DashboardFragment.kt" -ForegroundColor White
Write-Host "  [2] RoutineAdapter.kt (NOUVEAU)" -ForegroundColor White
Write-Host "  [3] RoutinesFragment.kt" -ForegroundColor White
Write-Host "  [4] AlarmsFragment.kt" -ForegroundColor White
Write-Host "  [5] AlarmAdapter.kt (NOUVEAU)" -ForegroundColor White
Write-Host "  [6] SleepTrackerFragment.kt" -ForegroundColor White
Write-Host "  [7] StatisticsFragment.kt" -ForegroundColor White
Write-Host "  [8] ProfileFragment.kt" -ForegroundColor White

Write-Host "`n🚀 Lancez maintenant:" -ForegroundColor Yellow
Write-Host ".\gradlew clean --no-daemon" -ForegroundColor Cyan
Write-Host ".\gradlew assembleDebug --no-daemon" -ForegroundColor Cyan
Write-Host ".\gradlew installDebug" -ForegroundColor Cyan

Write-Host "`n🎉 RÉSULTAT ATTENDU:" -ForegroundColor Yellow
Write-Host "  ✅ Dashboard → Cards cliquables + Liste routines" -ForegroundColor Green
Write-Host "  ✅ Routines → Filtres fonctionnels + Liste + FAB" -ForegroundColor Green
Write-Host "  ✅ Alarmes → Liste + Switch + FAB" -ForegroundColor Green
Write-Host "  ✅ Sleep → Bouton démarrer fonctionnel" -ForegroundColor Green
Write-Host "  ✅ Stats → Données affichées" -ForegroundColor Green
Write-Host "  ✅ Profil → Upgrade + Déconnexion (PLUS DE CRASH)" -ForegroundColor Green

Write-Host "`n============================================" -ForegroundColor Cyan
Write-Host "   VERSION DEMO COMPLÈTE - PRÊTE !" -ForegroundColor Green
Write-Host "============================================`n" -ForegroundColor Cyan
