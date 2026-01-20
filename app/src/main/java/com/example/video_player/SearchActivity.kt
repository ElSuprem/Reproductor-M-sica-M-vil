package com.example.video_player

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.video_player.databinding.ActivitySearchBinding

class SearchActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySearchBinding
    private lateinit var searchAdapter: SearchAdapter
    private var allSongs = mutableListOf<SongOLD>()
    private var filteredSongs = mutableListOf<SongOLD>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySearchBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Inicializar datos
        loadSongs()

        // Configurar RecyclerView
        setupRecyclerView()

        // Configurar listeners
        setupListeners()

        // Focus automático en el campo de búsqueda
        binding.searchEditText.requestFocus()
    }

    private fun loadSongs() {
        // Aquí cargas tus canciones (por ahora datos de ejemplo)
        allSongs = mutableListOf(
            SongOLD("Torrijas de Oro", "1.2M", "3:45"),
            SongOLD("Summer Vibes", "980K", "4:10"),
            SongOLD("Rock Anthem", "1.5M", "3:30"),
            SongOLD("Jazz Night", "750K", "4:20"),
            SongOLD("Tortilla Española", "890K", "3:15"),
            SongOLD("Verano Caliente", "1.1M", "3:50"),
            SongOLD("Rock Revolution", "1.3M", "4:05"),
            SongOLD("Jazzy Mood", "820K", "3:40")
        )
        filteredSongs.addAll(allSongs)
    }

    private fun setupRecyclerView() {
        searchAdapter = SearchAdapter(filteredSongs) { SongOLD ->
            // Cuando se hace click en una canción
            openSong(SongOLD)
        }
        
        binding.searchResultsRecyclerView.apply {
            layoutManager = LinearLayoutManager(this@SearchActivity)
            adapter = searchAdapter
        }
    }

    private fun setupListeners() {
        // Botón atrás
        binding.backButton.setOnClickListener {
            finish()
        }

        // Botón limpiar
        binding.clearButton.setOnClickListener {
            binding.searchEditText.text.clear()
        }

        // TextWatcher para búsqueda en tiempo real
        binding.searchEditText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val query = s.toString()
                filterSongs(query)
                
                // Mostrar/ocultar botón de limpiar
                binding.clearButton.visibility = if (query.isEmpty()) View.GONE else View.VISIBLE
            }

            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun filterSongs(query: String) {
        if (query.isEmpty()) {
            // Si no hay búsqueda, mostrar sugerencias
            binding.initialSuggestionsLayout.visibility = View.VISIBLE
            binding.searchResultsRecyclerView.visibility = View.GONE
            binding.noResultsLayout.visibility = View.GONE
            return
        }

        // Filtrar canciones
        filteredSongs.clear()
        val lowerQuery = query.lowercase()
        
        filteredSongs.addAll(
            allSongs.filter { song ->
                song.title.lowercase().contains(lowerQuery)
            }
        )

        // Actualizar UI
        searchAdapter.notifyDataSetChanged()

        // Mostrar/ocultar resultados
        binding.initialSuggestionsLayout.visibility = View.GONE
        
        if (filteredSongs.isEmpty()) {
            binding.searchResultsRecyclerView.visibility = View.GONE
            binding.noResultsLayout.visibility = View.VISIBLE
        } else {
            binding.searchResultsRecyclerView.visibility = View.VISIBLE
            binding.noResultsLayout.visibility = View.GONE
        }
    }

    private fun openSong(song: SongOLD) {
        // Abrir MainActivity con la canción seleccionada
        val intent = Intent(this, MainActivity::class.java).apply {
            putExtra("song_title", song.title)
            putExtra("song_plays", song.plays)
            putExtra("song_duration", song.duration)
        }
        startActivity(intent)
    }
}
