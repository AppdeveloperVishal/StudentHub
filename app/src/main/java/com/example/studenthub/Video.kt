package com.example.studenthub

import android.os.Bundle
import android.widget.Button
import android.widget.MediaController
import android.widget.VideoView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.net.toUri

class Video : AppCompatActivity() {
    private lateinit var videoView: VideoView
    private lateinit var pausebtn: Button
    private lateinit var stopbtn: Button
    private lateinit var playbtn: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_video)

        videoView = findViewById(R.id.videoview)
        pausebtn = findViewById(R.id.pausebtn)
        stopbtn = findViewById(R.id.stopbtn)
        playbtn = findViewById(R.id.playbtn)

        setupVideo()

        pausebtn.setOnClickListener {
            if (videoView.isPlaying) {
                videoView.pause()
            }
        }

        stopbtn.setOnClickListener {
            // Standard 'Stop' behavior: Reset to beginning and pause
            videoView.pause()
            videoView.seekTo(0)
        }

        playbtn.setOnClickListener {
            videoView.start()
        }
    }

    private fun setupVideo() {
        try {
            val resId = resources.getIdentifier("chottabheem", "raw", packageName)
            if (resId != 0) {
                val uri = "android.resource://$packageName/$resId".toUri()
                val mediaController = MediaController(this)
                mediaController.setAnchorView(videoView)
                videoView.setMediaController(mediaController)
                videoView.setVideoURI(uri)
                videoView.start()
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
