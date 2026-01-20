package com.example.video_player

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.video_player.databinding.ItemSearchResultBinding

class SearchAdapter(
    private val songs: List<SongOLD>,
    private val onSongClick: (SongOLD) -> Unit
) : RecyclerView.Adapter<SearchAdapter.SearchViewHolder>() {

    inner class SearchViewHolder(private val binding: ItemSearchResultBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(song: SongOLD) {
            binding.songTitleTextView.text = song.title
            binding.songArtistTextView.text = "${song.plays} reproducciones • ${song.duration}"
            // Usar imagen placeholder ya que Song no tiene albumArt
            binding.songImageView.setImageResource(R.drawable.album_tortilla)

            // Click en toda la fila
            binding.root.setOnClickListener {
                onSongClick(song)
            }

            // Click en botón de play
            binding.playButton.setOnClickListener {
                onSongClick(song)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SearchViewHolder {
        val binding = ItemSearchResultBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return SearchViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SearchViewHolder, position: Int) {
        holder.bind(songs[position])
    }

    override fun getItemCount(): Int = songs.size
}