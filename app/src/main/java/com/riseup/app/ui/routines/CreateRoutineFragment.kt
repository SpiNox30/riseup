package com.riseup.app.ui.routines

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import com.google.android.material.chip.Chip
import com.google.android.material.textfield.TextInputEditText
import com.riseup.app.R

class CreateRoutineFragment : Fragment() {

    private lateinit var etRoutineName: TextInputEditText
    private lateinit var chipMorning: Chip
    private lateinit var chipEvening: Chip
    private lateinit var btnSaveRoutine: Button

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_create_routine, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        etRoutineName = view.findViewById(R.id.etRoutineName)
        chipMorning = view.findViewById(R.id.chipMorning)
        chipEvening = view.findViewById(R.id.chipEvening)
        btnSaveRoutine = view.findViewById(R.id.btnSaveRoutine)

        setupClickListeners()
    }

    private fun setupClickListeners() {
        chipMorning.setOnClickListener {
            chipMorning.isChecked = true
            chipEvening.isChecked = false
        }

        chipEvening.setOnClickListener {
            chipMorning.isChecked = false
            chipEvening.isChecked = true
        }

        btnSaveRoutine.setOnClickListener {
            val name = etRoutineName.text.toString()
            val type = if (chipMorning.isChecked) "morning" else "evening"

            if (name.isBlank()) {
                etRoutineName.error = "Nom requis"
                return@setOnClickListener
            }

            android.widget.Toast.makeText(
                requireContext(),
                "Routine '$name' créée ! 🎉",
                android.widget.Toast.LENGTH_SHORT
            ).show()

            requireActivity().onBackPressed()
        }
    }
}
