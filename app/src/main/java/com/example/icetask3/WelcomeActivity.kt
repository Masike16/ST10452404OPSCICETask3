// ST10452404
// Ice Task 3 - Welcome Activity
// Displays welcome message after successful login

package com.example.icetask3

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class WelcomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)

        val tvWelcomeMessage = findViewById<TextView>(R.id.tvWelcomeMessage)
        val btnLogout = findViewById<Button>(R.id.btnLogout)

        // Get the username sent from LoginActivity
        // Elvis operator (?:) provides default value if null
        val username = intent.getStringExtra("USERNAME") ?: "User"
        tvWelcomeMessage.text = "Welcome, $username!"

        // Logout button - close activity and return to login screen
        btnLogout.setOnClickListener {
            finish() // Equivalent to pressing back button
        }
    }
}