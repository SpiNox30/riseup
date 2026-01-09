package com.riseup.app.ui.alarms

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.riseup.app.R
import kotlinx.coroutines.launch

class AlarmsFragment : Fragment() {
    private val viewModel: AlarmsViewModel by viewModels()
    
    private lateinit var rvAlarms: RecyclerView
    private lateinit var fabAddAlarm: FloatingActionButton
    private lateinit var adapter: AlarmAdapter
    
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
        observeAlarms()
    }
    
    private fun setupRecyclerView() {
        adapter = AlarmAdapter(
            onAlarmClick = { alarm ->
                Toast.makeText(requireContext(), "✏️ Éditer: ${alarm.label}", Toast.LENGTH_SHORT).show()
            },
            onAlarmToggle = { alarm ->
                viewModel.toggleAlarm(alarm.id)
                val status = if (!alarm.is_enabled) "activée ✅" else "désactivée ⏸️"
                Toast.makeText(requireContext(), "⏰ Alarme $status", Toast.LENGTH_SHORT).show()
            }
        )
        
        rvAlarms.layoutManager = LinearLayoutManager(requireContext())
        rvAlarms.adapter = adapter
    }
    
    private fun setupClickListeners() {
        fabAddAlarm.setOnClickListener {
            showCreateAlarmDialog()
        }
    }
    
    private fun showCreateAlarmDialog() {
        val dialog = CreateAlarmDialog()
        dialog.onAlarmCreated = { time, label, repeatDays ->
            viewModel.createAlarm(time, label, repeatDays)
            Toast.makeText(requireContext(), "✅ Alarme créée", Toast.LENGTH_SHORT).show()
        }
        dialog.show(childFragmentManager, "CreateAlarmDialog")
    }
    
    private fun observeAlarms() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.alarms.collect { alarms ->
                adapter.submitList(alarms)
            }
        }
    }
}
