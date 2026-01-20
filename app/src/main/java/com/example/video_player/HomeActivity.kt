package com.example.video_player

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.video_player.databinding.ActivityHomeBinding

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding
    private lateinit var albumsAdapter: AlbumsAdapter
    private lateinit var artistsAdapter: ArtistsAdapter
    private lateinit var recentSongsAdapter: RecentSongsAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Configurar RecyclerViews
        setupAlbumsGrid()
        setupArtists()
        setupRecentSongs()

        // Configurar navegación
        setupNavigation()
    }

    override fun onResume() {
        super.onResume()
        // Asegurar que Home esté seleccionado cuando volvemos a esta pantalla
        binding.bottomNavigation.selectedItemId = R.id.nav_home
    }

    private fun setupAlbumsGrid() {
        val albums = listOf(
            Album("Tortilla Potajes", "Various Artists"),
            Album("Summer Vibes", "DJ Mix"),
            Album("Rock Classics", "Best Hits"),
            Album("Jazz Evening", "Various Artists")
        )

        albumsAdapter = AlbumsAdapter(albums) { album ->
            val intent = Intent(this, PlaylistActivity::class.java)
            intent.putExtra("album_title", album.title)
            startActivity(intent)
        }

        binding.albumsRecyclerView.apply {
            layoutManager = GridLayoutManager(this@HomeActivity, 2)
            adapter = albumsAdapter
        }
    }

    private fun setupArtists() {
        val artists = listOf(
            Artist("The Beatles"),
            Artist("Queen"),
            Artist("Pink Floyd"),
            Artist("Led Zeppelin"),
            Artist("Nirvana")
        )

        artistsAdapter = ArtistsAdapter(artists) { artist ->
            val intent = Intent(this, PlaylistActivity::class.java)
            intent.putExtra("artist_name", artist.name)
            startActivity(intent)
        }

        binding.artistsRecyclerView.apply {
            layoutManager = LinearLayoutManager(
                this@HomeActivity,
                LinearLayoutManager.HORIZONTAL,
                false
            )
            adapter = artistsAdapter
        }
    }

    private fun setupRecentSongs() {
        val recentSongs = listOf(
            RecentSong("Story of My Life", "One Direction"),
            RecentSong("Perfect", "Ed Sheeran"),
            RecentSong("Bohemian Rhapsody", "Queen"),
            RecentSong("Imagine", "John Lennon"),
            RecentSong("Hotel California", "Eagles")
        )

        recentSongsAdapter = RecentSongsAdapter(recentSongs) { song ->
            val intent = Intent(this, MainActivity::class.java)
            intent.putExtra("song_title", song.title)
            intent.putExtra("song_artist", song.artist)
            startActivity(intent)
        }

        binding.recentSongsRecyclerView.apply {
            layoutManager = LinearLayoutManager(this@HomeActivity)
            adapter = recentSongsAdapter
        }
    }

    private fun setupNavigation() {
        // Marcar Home como seleccionado
        binding.bottomNavigation.selectedItemId = R.id.nav_home

        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    // Ya estás en Home, no hacer nada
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
                    // Ir a PlaylistActivity (Library)
                    val intent = Intent(this, PlaylistActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
                    startActivity(intent)
                    // No terminar esta activity para poder volver
                    overridePendingTransition(0, 0) // Sin animación
                    true
                }
                else -> false
            }
        }
    }
}

// Data classes
data class Album(val title: String, val artist: String)
data class Artist(val name: String)
data class RecentSong(val title: String, val artist: String)