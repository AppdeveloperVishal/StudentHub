package com.example.studenthub

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginPage : AppCompatActivity() {
    private lateinit var username: EditText
    private lateinit var password: EditText
    private lateinit var login: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login_page)

        username = findViewById(R.id.username)
        password = findViewById(R.id.password)
        login = findViewById(R.id.button)

        login.setOnClickListener {
            val uName = username.text.toString()
            val pass = password.text.toString()

            if (uName == "vishal" && pass == "1234") {
                val intent = Intent(this, HomePage::class.java)
                startActivity(intent)
                finish()
                Toast.makeText(this, "Login successful", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Invalid credentials", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
