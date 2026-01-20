package com.example.video_player

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.video_player.databinding.ActivityPlaylistBinding
import com.google.android.material.appbar.AppBarLayout
import kotlin.math.abs

class PlaylistActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPlaylistBinding
    private lateinit var songsAdapter: SongsAdapter
    private val songs = mutableListOf<SongOLD>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityPlaylistBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Configurar toolbar
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(false)

        // Cargar datos de ejemplo
        loadSampleSongs()

        // Configurar RecyclerView
        setupRecyclerView()

        // Configurar botones
        setupButtons()

        // Configurar AppBarLayout
        setupAppBarLayout()

        // Configurar navegación
        setupNavigation()

        // Animación de entrada
        animateEntry()
    }

    override fun onResume() {
        super.onResume()
        // Asegurar que Library esté seleccionado
        binding.bottomNavigation.selectedItemId = R.id.nav_library
    }

    private fun loadSampleSongs() {
        songs.addAll(
            listOf(
                SongOLD("What Makes You Beautiful", "1.2M", "3:45"),
                SongOLD("Story of My Life", "980K", "4:05"),
                SongOLD("Best Song Ever", "850K", "3:22"),
                SongOLD("Live While We're Young", "1.1M", "3:20"),
                SongOLD("Little Things", "760K", "3:40"),
                SongOLD("One Thing", "890K", "3:17"),
                SongOLD("Drag Me Down", "920K", "3:12"),
                SongOLD("Perfect", "1.3M", "3:50"),
                SongOLD("Night Changes", "1.0M", "3:47"),
                SongOLD("Kiss You", "770K", "3:03")
            )
        )
    }

    private fun setupRecyclerView() {
        songsAdapter = SongsAdapter(songs) { Song, position ->
            onSongClick(Song, position)
        }
        
        binding.songsRecyclerView.apply {
            layoutManager = LinearLayoutManager(this@PlaylistActivity)
            adapter = songsAdapter
            setHasFixedSize(true)
        }
    }

    private fun setupButtons() {
        // Botón atrás
        binding.backButton.setOnClickListener {
            finish()
        }

        // Botón shuffle
        binding.shuffleButton.setOnClickListener {
            animateButton(it)
            // Lógica para shuffle
        }

        // Botón play all
        binding.playAllButton.setOnClickListener {
            animateButton(it)
            // Abrir MainActivity para reproducir
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }

    private fun setupAppBarLayout() {
        binding.appBarLayout.addOnOffsetChangedListener(
            AppBarLayout.OnOffsetChangedListener { appBarLayout, verticalOffset ->
                val totalScrollRange = appBarLayout.totalScrollRange
                val percentage = abs(verticalOffset).toFloat() / totalScrollRange.toFloat()
            }
        )
    }

    private fun setupNavigation() {
        // Marcar Library como seleccionado
        binding.bottomNavigation.selectedItemId = R.id.nav_library

        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    // Ir a Home
                    val intent = Intent(this, HomeActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
                    startActivity(intent)
                    overridePendingTransition(0, 0) // Sin animación
                    true
                }
                R.id.nav_search -> {
                    // Abrir SearchActivity
                    val intent = Intent(this, SearchActivity::class.java)
                    startActivity(intent)
                    overridePendingTransition(0, 0) // Sin animación
                    true
                }
                R.id.nav_library -> {
                    // Ya estás en Library, no hacer nada
                    true
                }
                else -> false
            }
        }
    }

    private fun onSongClick(song: SongOLD, position: Int) {
        // Abrir MainActivity para reproducir
        val intent = Intent(this, MainActivity::class.java)
        intent.putExtra("song_title", song.title)
        intent.putExtra("song_plays", song.plays)
        intent.putExtra("song_duration", song.duration)
        startActivity(intent)
    }

    private fun animateButton(view: View) {
        view.animate()
            .scaleX(0.9f)
            .scaleY(0.9f)
            .setDuration(100)
            .withEndAction {
                view.animate()
                    .scaleX(1f)
                    .scaleY(1f)
                    .setDuration(100)
                    .start()
            }
            .start()
    }

    private fun animateEntry() {
        // Animar botón shuffle
        binding.shuffleButton.alpha = 0f
        binding.shuffleButton.translationY = 30f
        binding.shuffleButton.animate()
            .alpha(1f)
            .translationY(0f)
            .setDuration(500)
            .setStartDelay(300)
            .start()

        // Animar lista de canciones
        binding.songsRecyclerView.alpha = 0f
        binding.songsRecyclerView.animate()
            .alpha(1f)
            .setDuration(500)
            .setStartDelay(500)
            .start()
    }
}

// Data class para las canciones
data class SongOLD(
    val title: String,
    val plays: String,
    val duration: String,
    var isFavorite: Boolean = false
)
