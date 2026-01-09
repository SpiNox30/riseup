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
                "😴 Suivi du sommeil démarré !",
                Toast.LENGTH_LONG
            ).show()
        }

        Toast.makeText(context, "✅ Sleep Tracker chargé", Toast.LENGTH_SHORT).show()
    }
}
