package com.example.valls_gerard_uf2_asincronazedsound

import android.media.MediaPlayer
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class MainActivity : AppCompatActivity() {

    private lateinit var  mediaPlayer: MediaPlayer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val buttonOne = findViewById<Button>(R.id.btnAudio)
        val buttonTwo = findViewById<Button>(R.id.btnAudio1)

        buttonOne.setOnClickListener {
            playMusic(R.raw.fahhhhhhhhhhhhhh)
        }

        buttonTwo.setOnClickListener {
            playMusic(R.raw.sonne)
        }

    }

    private fun playMusic(resourceId: Int) {
        mediaPlayer = MediaPlayer.create(this, resourceId)
        mediaPlayer?.start()
    }

    override fun onDestroy() {
        super.onDestroy()
        mediaPlayer?.stop()
        mediaPlayer?.release()
    }
}