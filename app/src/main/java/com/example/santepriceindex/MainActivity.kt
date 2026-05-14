package com.example.santepriceindex

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.santepriceindex.R

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Enable modern full-screen display
        enableEdgeToEdge()

        // 2. Link to your specific XML file name
        setContentView(R.layout.activity_price_watch_main)

        // 3. Handle system bar padding for the 'main' ID in your layout
        val mainView = findViewById<android.view.View>(R.id.main)
        ViewCompat.setOnApplyWindowInsetsListener(mainView) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 4. Connect Buttons (These IDs now exist in the XML above)
        val btnPriceWatch = findViewById<Button>(R.id.btnPriceWatch)
        val btnCalc = findViewById<Button>(R.id.btnCalc)
        val btnBoard = findViewById<Button>(R.id.btnBoard)
        val btnTrends = findViewById<Button>(R.id.btnTrends)

        // 5. Setup Navigation
        btnCalc.setOnClickListener {
            startActivity(Intent(this, CalculatorActivity::class.java))
        }

        btnTrends.setOnClickListener {
            startActivity(Intent(this, TrendsActivity::class.java))
        }

        btnPriceWatch.setOnClickListener {
            startActivity(Intent(this, PriceWatchActivity::class.java))
        }

        btnBoard.setOnClickListener {
            val intent = Intent(this, PriceBoardActivity::class.java)
            // Manual control over the starting price, similar to your slot management logic
            intent.putExtra("RECOMMENDED_PRICE", 0.0)
            startActivity(intent)
        }
    }
}