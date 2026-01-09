package com.riseup.app.ui.dashboard

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.riseup.app.R
import com.riseup.app.data.model.Routine

class RoutineAdapter(
    private val onRoutineClick: (Routine) -> Unit
) : ListAdapter<Routine, RoutineAdapter.RoutineViewHolder>(RoutineDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RoutineViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_routine_card, parent, false)
        return RoutineViewHolder(view)
    }

    override fun onBindViewHolder(holder: RoutineViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class RoutineViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvRoutineName: TextView = itemView.findViewById(R.id.tvRoutineName)
        private val tvRoutineTime: TextView = itemView.findViewById(R.id.tvRoutineTime)

        fun bind(routine: Routine) {
            tvRoutineName.text = routine.name
            tvRoutineTime.text = routine.scheduled_time.substring(0, 5)

            val statusText = if (routine.is_active) "✅ Active" else "⏸️ Inactive"
            itemView.findViewById<TextView>(R.id.tvRoutineName).append(" • $statusText")

            itemView.setOnClickListener {
                onRoutineClick(routine)
            }
        }
    }

    class RoutineDiffCallback : DiffUtil.ItemCallback<Routine>() {
        override fun areItemsTheSame(oldItem: Routine, newItem: Routine): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Routine, newItem: Routine): Boolean {
            return oldItem == newItem
        }
    }
}
