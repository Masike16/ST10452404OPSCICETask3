// ST10452404
// Ice Task 3 - Register Activity
// Creates new account (simulated) with validation

package com.example.icetask3

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        // Initialize all input fields and buttons
        val etNewUsername = findViewById<EditText>(R.id.etNewUsername)
        val etNewPassword = findViewById<EditText>(R.id.etNewPassword)
        val etConfirmPassword = findViewById<EditText>(R.id.etConfirmPassword)
        val btnCreateAccount = findViewById<Button>(R.id.btnCreateAccount)
        val btnCancel = findViewById<Button>(R.id.btnCancel)

        // Create account button logic
        btnCreateAccount.setOnClickListener {
            val username = etNewUsername.text.toString().trim()
            val password = etNewPassword.text.toString().trim()
            val confirmPassword = etConfirmPassword.text.toString().trim()

            // Using 'when' for cleaner validation (like multiple if-else)
            when {
                // Check for empty fields
                username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty() ->
                    Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()

                // Password must be at least 6 characters
                password.length <= 5 ->
                    Toast.makeText(this, "Password must be longer than 5 characters", Toast.LENGTH_SHORT).show()

                // Ensure both password entries match
                password != confirmPassword ->
                    Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show()

                // All validation passed
                else -> {
                    Toast.makeText(this, "Account Created Successfully!", Toast.LENGTH_SHORT).show()
                    finish() // Close this activity and return to Login
                }
            }
        }

        // Cancel button - go back without creating account
        btnCancel.setOnClickListener {
            finish()
        }
    }
}