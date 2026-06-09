package com.example.studenthub

import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class Chating : AppCompatActivity(), TextToSpeech.OnInitListener {

    private lateinit var e1: EditText
    private lateinit var b1: Button
    private var textToSpeech: TextToSpeech? = null
    private var isTtsReady = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chating)

        e1 = findViewById(R.id.edittext)
        b1 = findViewById(R.id.button_1)
        
        // Initialize TextToSpeech
        try {
            textToSpeech = TextToSpeech(this, this)
        } catch (e: Exception) {
            Log.e("Chating", "TTS Initialization failed: ${e.message}")
            Toast.makeText(this, "Failed to initialize TTS engine", Toast.LENGTH_SHORT).show()
        }

        b1.setOnClickListener {
            val text = e1.text.toString().trim()
            if (text.isEmpty()) {
                Toast.makeText(this, "Please enter some text", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (isTtsReady && textToSpeech != null) {
                val result = textToSpeech?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "UtteranceID")
                if (result == TextToSpeech.ERROR) {
                    Log.e("Chating", "Error in speaking text")
                    Toast.makeText(this, "Error in speaking text", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Speech engine not ready yet. Please wait...", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val result = textToSpeech?.setLanguage(Locale.ENGLISH)
            textToSpeech?.setSpeechRate(0.8f)

            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                Log.e("Chating", "Language not supported or missing data")
                Toast.makeText(this, "English language is not supported on this device", Toast.LENGTH_LONG).show()
            } else {
                isTtsReady = true
                Log.d("Chating", "TTS Initialized Successfully")
            }
        } else {
            Log.e("Chating", "TTS Initialization failed with status: $status")
            Toast.makeText(this, "TTS Initialization failed. Please ensure a TTS engine is installed.", Toast.LENGTH_LONG).show()
        }
    }

    override fun onPause() {
        super.onPause()
        textToSpeech?.stop()
    }

    override fun onDestroy() {
        textToSpeech?.shutdown()
        super.onDestroy()
    }
}
