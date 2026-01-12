package com.example.video_player

import android.net.Uri
import android.net.Uri.*
import android.os.Bundle
import android.provider.MediaStore.Audio.Media
import android.widget.VideoView
import android.widget.MediaController
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.ui.AppBarConfiguration
import com.example.video_player.databinding.ActivityMainBinding
import androidx.core.net.toUri

class MainActivity : AppCompatActivity() {

    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Se enlaza la vista principal
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Enganchar el controlador de MediaController al VideoView del XML
        val videoView = findViewById<VideoView>(binding.torrijasView.id)
        val mediaController = MediaController(this)
        mediaController.setAnchorView(videoView)

        // Obtener la URI del recurso de video
        val uri: Uri = "android.resource://$packageName/raw/torrijas".toUri()

        // Darle al VideoView la URI y el controlador de MediaController
        videoView.setMediaController(mediaController)
        videoView.setVideoURI(uri)

        // Permitir que el video se inicie inmediatamente y luego se centre en el controlador
        videoView.requestFocus()
        videoView.start()
    }
}