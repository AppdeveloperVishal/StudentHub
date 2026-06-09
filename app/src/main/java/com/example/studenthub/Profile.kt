package com.example.studenthub

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class Profile : AppCompatActivity() {

    private lateinit var nameET: EditText
    private lateinit var emailET: EditText
    private lateinit var passwordET: EditText
    private lateinit var phoneET: EditText
    private lateinit var submitBtn: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        nameET = findViewById(R.id.name)
        emailET = findViewById(R.id.email)
        passwordET = findViewById(R.id.password)
        phoneET = findViewById(R.id.phone)
        submitBtn = findViewById(R.id.submit_button)

        submitBtn.setOnClickListener {
            val name = nameET.text.toString()
            if (name.isNotEmpty()) {
                Toast.makeText(this, "Profile updated for $name", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Please enter your name", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
