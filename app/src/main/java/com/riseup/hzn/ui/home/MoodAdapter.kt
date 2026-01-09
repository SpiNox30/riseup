package com.riseup.hzn.ui.home

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.riseup.app.R

data class Mood(val emoji: String, val label: String, val selected: Boolean = false)

class MoodAdapter(private var items: MutableList<Mood>) :
    RecyclerView.Adapter<MoodAdapter.VH>() {

    inner class VH(v: View) : RecyclerView.ViewHolder(v) {
        val emoji: TextView = v.findViewById(R.id.txtEmoji)
        val label: TextView = v.findViewById(R.id.txtLabel)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_hzn_mood, parent, false)
        return VH(v)
    }

    override fun getItemCount() = items.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        holder.emoji.text = item.emoji
        holder.label.text = item.label
        holder.itemView.setBackgroundResource(if (item.selected) R.drawable.hzn_mood_bg_selected else R.drawable.hzn_mood_bg)
        holder.itemView.setOnClickListener {
            items = items.mapIndexed { idx, m -> m.copy(selected = idx == position) }.toMutableList()
            notifyDataSetChanged()
        }
    }
}
