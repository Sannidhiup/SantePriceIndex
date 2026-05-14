package com.example.santepriceindex

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class CalculatorActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_calculator)

        // 1. Enable the Back Arrow in the top bar
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Profit Calculator"

        val etMandi = findViewById<EditText>(R.id.etMandiPrice)
        val etTransport = findViewById<EditText>(R.id.etTransport)
        val etMargin = findViewById<EditText>(R.id.etMargin)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)

        btnCalculate.setOnClickListener {
            val mandiPrice = etMandi.text.toString().toDoubleOrNull() ?: 0.0
            val transport = etTransport.text.toString().toDoubleOrNull() ?: 0.0
            val margin = etMargin.text.toString().toDoubleOrNull() ?: 0.0

            // Simple addition formula for vendor clarity
            val finalPrice = mandiPrice + transport + margin

            val intent = Intent(this, PriceBoardActivity::class.java)
            intent.putExtra("RECOMMENDED_PRICE", finalPrice)
            startActivity(intent)
        }
    }

    // 2. Make the Back Arrow work to return to the Home Screen
    override fun onSupportNavigateUp(): Boolean {
        finish() // Closes this screen and goes back to MainActivity
        return true
    }
}