package com.example.santepriceindex

import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.ktx.database
import com.google.firebase.ktx.Firebase

class PriceWatchActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_price_watch_content)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Price Watch Today"

        // 1. Find the TextViews from your XML
        val tvOnion = findViewById<TextView>(R.id.tvOnionPrice)
        val tvTomato = findViewById<TextView>(R.id.tvTomatoPrice)

        // 2. Initialize Firebase Database reference
        val database = Firebase.database.getReference("prices")

        // 3. Read Data from Firebase
        database.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                // Fetch values from the "prices" node we created in the console
                val onionVal = snapshot.child("onion").value.toString()
                val tomatoVal = snapshot.child("tomato").value.toString()

                // 4. Update the UI with the real prices
                tvOnion.text = "Onion: ₹$onionVal / kg"
                tvTomato.text = "Tomato: ₹$tomatoVal / kg"
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(this@PriceWatchActivity, "Failed to load prices", Toast.LENGTH_SHORT).show()
            }
        })
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}