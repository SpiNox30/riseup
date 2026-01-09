package com.riseup.app.ui.alarms

import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.Button
import android.widget.EditText
import android.widget.TimePicker
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.DialogFragment
import com.google.android.material.chip.Chip
import com.google.android.material.chip.ChipGroup
import com.riseup.app.R

class CreateAlarmDialog : DialogFragment() {
    var onAlarmCreated: ((time: String, label: String, repeatDays: String) -> Unit)? = null
    
    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val view = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_create_alarm, null)
        
        val timePicker = view.findViewById<TimePicker>(R.id.timePicker)
        val etLabel = view.findViewById<EditText>(R.id.etAlarmLabel)
        val chipGroupDays = view.findViewById<ChipGroup>(R.id.chipGroupDays)
        val btnCreate = view.findViewById<Button>(R.id.btnCreateAlarm)
        val btnCancel = view.findViewById<Button>(R.id.btnCancelAlarm)
        
        timePicker.setIs24HourView(true)
        
        val dialog = AlertDialog.Builder(requireContext())
            .setView(view)
            .create()
        
        btnCreate.setOnClickListener {
            val hour = timePicker.hour
            val minute = timePicker.minute
            val time = String.format("%02d:%02d:00", hour, minute)
            val label = etLabel.text.toString().ifEmpty { "Nouvelle alarme" }
            
            // Récupérer les jours sélectionnés
            val selectedDays = mutableListOf<Int>()
            val chipIds = listOf(
                R.id.chipMon to 1,
                R.id.chipTue to 2,
                R.id.chipWed to 3,
                R.id.chipThu to 4,
                R.id.chipFri to 5,
                R.id.chipSat to 6,
                R.id.chipSun to 7
            )
            
            chipIds.forEach { (chipId, dayNum) ->
                val chip = view.findViewById<Chip>(chipId)
                if (chip.isChecked) {
                    selectedDays.add(dayNum)
                }
            }
            
            val repeatDays = selectedDays.joinToString(",")
            
            onAlarmCreated?.invoke(time, label, repeatDays)
            dialog.dismiss()
        }
        
        btnCancel.setOnClickListener {
            dialog.dismiss()
        }
        
        return dialog
    }
}
