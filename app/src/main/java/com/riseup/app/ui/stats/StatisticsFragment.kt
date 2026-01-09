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

    private lateinit var tvAvgSleepDuration: TextView
    private lateinit var tvAvgSleepQuality: TextView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_statistics, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        tvAvgSleepDuration = view.findViewById(R.id.tvAvgSleepDuration)
        tvAvgSleepQuality = view.findViewById(R.id.tvAvgSleepQuality)

        loadDemoStats()

        Toast.makeText(context, "✅ Statistiques chargées", Toast.LENGTH_SHORT).show()
    }

    private fun loadDemoStats() {
        tvAvgSleepDuration.text = "7h 30m"
        tvAvgSleepQuality.text = "85%"
    }
}
