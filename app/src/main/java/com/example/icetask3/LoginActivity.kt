/* ST10452404
    Ice Task 3 - Login Activity
    Handles user authentication and navigation to Register/Welcome screens
 */
package com.example.icetask3

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Link XML views to Kotlin variables
        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnGoToRegister = findViewById<Button>(R.id.btnGoToRegister)

        // Login button click listener
        btnLogin.setOnClickListener {
            val username = etUsername.text.toString().trim()
            val password = etPassword.text.toString().trim()

            // Check if fields are empty
            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
            // Check password length requirement (>5 characters)
            else if (password.length <= 5) {
                Toast.makeText(this, "Password must be longer than 5 characters", Toast.LENGTH_SHORT).show()
            }
            // Hardcoded credentials check (admin - 123456)
            else if (username == "admin" && password == "123456") {
                Toast.makeText(this, "Login Successful!", Toast.LENGTH_SHORT).show()
                // Navigate to Welcome screen and send username
                startActivity(Intent(this, WelcomeActivity::class.java).putExtra("USERNAME", username))
            }
            else {
                Toast.makeText(this, "Invalid Credentials!", Toast.LENGTH_SHORT).show()
            }
        }

        // Navigate to Registration screen
        btnGoToRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }
}