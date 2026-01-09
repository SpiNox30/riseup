package com.riseup.app

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class OffersActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_offers)

        val cardAnnual = findViewById<CardView>(R.id.card_annual)
        val cardMonthly = findViewById<CardView>(R.id.card_monthly)
        val txtAnnualPrice = findViewById<TextView>(R.id.txt_annual_price)
        val txtMonthlyPrice = findViewById<TextView>(R.id.txt_monthly_price)
        val btnBuy = findViewById<Button>(R.id.btn_buy)

        lifecycleScope.launch {
            // TODO: branchement Billing si nécessaire
            txtAnnualPrice.text = txtAnnualPrice.text // placeholder, évite warnings
            txtMonthlyPrice.text = txtMonthlyPrice.text
        }

        cardAnnual.setOnClickListener { /* select annual */ }
        cardMonthly.setOnClickListener { /* select monthly */ }
        btnBuy.setOnClickListener { /* trigger purchase */ }
    }
}
