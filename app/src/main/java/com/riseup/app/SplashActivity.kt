package com.riseup.app

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val prefs = getSharedPreferences("riseup_prefs", MODE_PRIVATE)
        val loggedIn = prefs.getBoolean("logged_in", false)

        startActivity(
            Intent(this, MainActivity::class.java).apply {
                putExtra("logged_in", loggedIn)
            }
        )
        finish()
    }
}
