package com.example.video_player

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class SongsAdapter(
    private val songs: List<SongOLD>,
    private val onSongClick: (SongOLD, Int) -> Unit
) : RecyclerView.Adapter<SongsAdapter.SongViewHolder>() {

    inner class SongViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val thumbnail: ImageView = itemView.findViewById(R.id.songThumbnail)
        val title: TextView = itemView.findViewById(R.id.songTitle)
        val plays: TextView = itemView.findViewById(R.id.songPlays)
        val duration: TextView = itemView.findViewById(R.id.songDuration)
        val favoriteButton: ImageButton = itemView.findViewById(R.id.favoriteButton)

        fun bind(song: SongOLD, position: Int) {
            title.text = song.title
            plays.text = song.plays
            duration.text = song.duration

            // Estado del favorito
            updateFavoriteButton(song.isFavorite)

            // Click en la canción
            itemView.setOnClickListener {
                onSongClick(song, position)
            }

            // Click en favorito
            favoriteButton.setOnClickListener {
                song.isFavorite = !song.isFavorite
                updateFavoriteButton(song.isFavorite)
                animateButton(it)
            }
        }

        private fun updateFavoriteButton(isFavorite: Boolean) {
            if (isFavorite) {
                favoriteButton.setImageResource(R.drawable.ic_favorite_filled)
                favoriteButton.setColorFilter(Color.parseColor("#FF5500"))
            } else {
                favoriteButton.setImageResource(R.drawable.ic_favorite_border)
                favoriteButton.setColorFilter(Color.parseColor("#999999"))
            }
        }

        private fun animateButton(view: View) {
            view.animate()
                .scaleX(0.8f)
                .scaleY(0.8f)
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
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SongViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_song, parent, false)
        return SongViewHolder(view)
    }

    override fun onBindViewHolder(holder: SongViewHolder, position: Int) {
        holder.bind(songs[position], position)
    }

    override fun getItemCount(): Int = songs.size
}
