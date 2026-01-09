package com.riseup.app.ui.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.riseup.app.R
import kotlinx.coroutines.launch

class DashboardFragment : Fragment() {
    private val viewModel: DashboardViewModel by viewModels()
    
    // In the layout, these are MaterialCardView. Keep them typed as View to avoid ClassCastException.
    private lateinit var cardNewAlarm: View
    private lateinit var cardStartSleep: View
    private lateinit var rvTodayRoutines: RecyclerView
    private lateinit var adapter: RoutineAdapter
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_dashboard, container, false)
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        cardNewAlarm = view.findViewById(R.id.cardNewAlarm)
        cardStartSleep = view.findViewById(R.id.cardStartSleep)
        rvTodayRoutines = view.findViewById(R.id.rvTodayRoutines)
        
        setupRecyclerView()
        setupClickListeners()
        observeRoutines()
    }
    
    private fun setupRecyclerView() {
        adapter = RoutineAdapter { routine ->
            Toast.makeText(requireContext(), "▶️ Démarrer: ${routine.name}", Toast.LENGTH_SHORT).show()
        }
        
        rvTodayRoutines.layoutManager = LinearLayoutManager(requireContext())
        rvTodayRoutines.adapter = adapter
    }
    
    private fun setupClickListeners() {
        cardNewAlarm.setOnClickListener {
            try {
                findNavController().navigate(R.id.alarmsFragment)
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "⚠️ Navigation non configurée", Toast.LENGTH_SHORT).show()
            }
        }
        
        cardStartSleep.setOnClickListener {
            try {
                findNavController().navigate(R.id.sleepTrackerFragment)
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "⚠️ Navigation non configurée", Toast.LENGTH_SHORT).show()
            }
        }
    }
    
    private fun observeRoutines() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.routines.collect { routines ->
                adapter.submitList(routines)
            }
        }
    }
}
