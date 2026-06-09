package com.example.studenthub

import android.media.MediaPlayer
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class Audio : AppCompatActivity() {
    private var mediaPlayer: MediaPlayer? = null
    private lateinit var playaudiobtn1: Button
    private lateinit var playaudiobtn2: Button
    private lateinit var pauseaudiobtn: Button
    private lateinit var nextbtn: Button

    private val songs = listOf(R.raw.gana, R.raw.gana2)
    private var currentSongIndex = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_audio)

        playaudiobtn1 = findViewById(R.id.audiobtn1)
        playaudiobtn2 = findViewById(R.id.audiobtn2)
        pauseaudiobtn = findViewById(R.id.pausebtn)
        nextbtn = findViewById(R.id.nextbtn)

        playaudiobtn1.setOnClickListener {
            currentSongIndex = 0
            playSong(songs[currentSongIndex])
        }

        playaudiobtn2.setOnClickListener {
            currentSongIndex = 1
            playSong(songs[currentSongIndex])
        }

        pauseaudiobtn.setOnClickListener {
            if (mediaPlayer?.isPlaying == true) {
                mediaPlayer?.pause()
            }
        }

        nextbtn.setOnClickListener {
            currentSongIndex = (currentSongIndex + 1) % songs.size
            playSong(songs[currentSongIndex])
        }
    }

    private fun playSong(resId: Int) {
        // Stop and release current player before starting a new one
        mediaPlayer?.stop()
        mediaPlayer?.release()
        
        mediaPlayer = MediaPlayer.create(this, resId)
        mediaPlayer?.start()
    }

    override fun onDestroy() {
        super.onDestroy()
        mediaPlayer?.release()
        mediaPlayer = null
    }
}
