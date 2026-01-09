package com.riseup.app.ui.routines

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
import com.google.android.material.chip.ChipGroup
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.riseup.app.R
import com.riseup.app.ui.dashboard.RoutineAdapter
import kotlinx.coroutines.launch

class RoutinesFragment : Fragment() {
    private val viewModel: RoutinesViewModel by viewModels()
    
    private lateinit var chipGroupFilter: ChipGroup
    private lateinit var rvRoutines: RecyclerView
    private lateinit var fabAddRoutine: FloatingActionButton
    private lateinit var adapter: RoutineAdapter
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_routines, container, false)
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        chipGroupFilter = view.findViewById(R.id.chipGroupFilter)
        rvRoutines = view.findViewById(R.id.rvRoutines)
        fabAddRoutine = view.findViewById(R.id.fabAddRoutine)
        
        setupRecyclerView()
        setupChipFilters()
        setupClickListeners()
        observeRoutines()
    }
    
    private fun setupRecyclerView() {
        adapter = RoutineAdapter { routine ->
            Toast.makeText(requireContext(), "✏️ Éditer: ${routine.name}", Toast.LENGTH_SHORT).show()
        }
        
        rvRoutines.layoutManager = LinearLayoutManager(requireContext())
        rvRoutines.adapter = adapter
    }
    
    private fun setupChipFilters() {
        chipGroupFilter.setOnCheckedChangeListener { _, checkedId ->
            when (checkedId) {
                R.id.chipAll -> viewModel.setFilter("Tous")
                R.id.chipMorning -> viewModel.setFilter("Matin")
                R.id.chipEvening -> viewModel.setFilter("Soir")
            }
            observeRoutines()
        }
    }
    
    private fun setupClickListeners() {
        fabAddRoutine.setOnClickListener {
            try {
                findNavController().navigate(R.id.action_routines_to_create)
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "✅ Créer une routine (à venir)", Toast.LENGTH_SHORT).show()
            }
        }
    }
    
    private fun observeRoutines() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.getFilteredRoutines().collect { routines ->
                adapter.submitList(routines)
            }
        }
    }
}
