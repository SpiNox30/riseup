package com.riseup.app.ui.alarms

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Switch
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.riseup.app.R
import com.riseup.app.data.model.Alarm

class AlarmAdapter(
    private val onAlarmClick: (Alarm) -> Unit,
    private val onAlarmToggle: (Alarm) -> Unit
) : ListAdapter<Alarm, AlarmAdapter.AlarmViewHolder>(AlarmDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AlarmViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_alarm, parent, false)
        return AlarmViewHolder(view)
    }

    override fun onBindViewHolder(holder: AlarmViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class AlarmViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvAlarmTime: TextView = itemView.findViewById(R.id.tvAlarmTime)
        private val tvAlarmLabel: TextView = itemView.findViewById(R.id.tvAlarmLabel)
        private val tvAlarmDays: TextView = itemView.findViewById(R.id.tvAlarmDays)
        private val switchAlarmEnabled: Switch = itemView.findViewById(R.id.switchAlarmEnabled)

        fun bind(alarm: Alarm) {
            tvAlarmTime.text = alarm.time.substring(0, 5)
            tvAlarmLabel.text = alarm.label.ifEmpty { "Alarme" }
            tvAlarmDays.text = alarm.getDaysString()

            switchAlarmEnabled.isChecked = alarm.is_enabled
            switchAlarmEnabled.setOnCheckedChangeListener(null)
            switchAlarmEnabled.isChecked = alarm.is_enabled
            switchAlarmEnabled.setOnCheckedChangeListener { _, _ ->
                onAlarmToggle(alarm)
            }

            itemView.setOnClickListener {
                onAlarmClick(alarm)
            }
        }
    }

    class AlarmDiffCallback : DiffUtil.ItemCallback<Alarm>() {
        override fun areItemsTheSame(oldItem: Alarm, newItem: Alarm): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Alarm, newItem: Alarm): Boolean {
            return oldItem == newItem
        }
    }
}
