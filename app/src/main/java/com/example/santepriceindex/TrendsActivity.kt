package com.example.santepriceindex

import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.ktx.database
import com.google.firebase.ktx.Firebase

class TrendsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Enable Edge-to-Edge display
        enableEdgeToEdge()

        // 2. Link to the layout file
        setContentView(R.layout.activity_trends)

        // 3. Handle System Bar Padding
        val mainView = findViewById<View>(R.id.main)
        ViewCompat.setOnApplyWindowInsetsListener(mainView) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 4. Setup the Top Action Bar
        supportActionBar?.apply {
            title = "Market Trends"
            setDisplayHomeAsUpEnabled(true)
        }

        // 5. Initialize UI Elements
        val statusText = findViewById<TextView>(R.id.tvLoadingStatus)

        // 6. Initialize Firebase Database reference specifically for "trends"
        val database = Firebase.database.getReference("trends")

        // 7. Read Real-time Trend Data
        database.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                if (snapshot.exists()) {
                    // Pull specific values from the "trends" node we created
                    // Note: Ensure keys match your Firebase exactly (e.g., onion_trend)
                    val onionTrend = snapshot.child("onion_trend").value?.toString() ?: "N/A"
                    val tomatoTrend = snapshot.child("tomato_trend").value?.toString() ?: "N/A"

                    // Update UI with live trend data
                    statusText.text = "Onion: $onionTrend\nTomato: $tomatoTrend"
                } else {
                    statusText.text = "Trends data node not found in Firebase."
                }
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(this@TrendsActivity, "Error: ${error.message}", Toast.LENGTH_SHORT).show()
                statusText.text = "Failed to load market trends."
            }
        })
    }

    // 8. Back navigation support
    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}