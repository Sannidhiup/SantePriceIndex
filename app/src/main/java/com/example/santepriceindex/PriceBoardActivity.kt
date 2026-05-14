package com.example.santepriceindex

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class PriceBoardActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_price_board)

        // 1. Enable the Back Button in the top Purple Bar
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Price Board"

        // Fix for Edge-to-Edge spacing
        val mainView = findViewById<android.view.View>(R.id.main)
        if (mainView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(mainView) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }
        }

        val tvFinalPrice = findViewById<TextView>(R.id.tvFinalPrice)

        // 2. Retrieve the calculated price from CalculatorActivity
        val price = intent.getDoubleExtra("RECOMMENDED_PRICE", 0.0)

        // 3. Display the price as a clean whole number
        tvFinalPrice.text = getString(R.string.price_format, price.toInt())
    }

    // 4. This function makes the Back Arrow actually work
    override fun onSupportNavigateUp(): Boolean {
        finish() // Closes this screen and returns to the Calculator
        return true
    }
}