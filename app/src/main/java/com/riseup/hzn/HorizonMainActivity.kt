package com.riseup.hzn

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.riseup.app.R

class HorizonMainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_hzn_main)
        
        // ⚡ Demander les permissions RTMode (résout "has no permission")
        com.riseup.app.PermissionHelper.checkAndRequestRTModePermissions(this)

        // Récupère proprement le NavController via le NavHostFragment
        val navHost = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHost.navController

        // Bottom nav
        findViewById<BottomNavigationView>(R.id.bottom_nav)
            .setupWithNavController(navController)

        // Toolbar titre dynamique
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        navController.addOnDestinationChangedListener { _, destination, _ ->
            toolbar.title = destination.label
        }
    }
}
