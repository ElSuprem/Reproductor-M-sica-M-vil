package com.example.video_player

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class RecentSongsAdapter(
    private val songs: List<RecentSong>,
    private val onSongClick: (RecentSong) -> Unit
) : RecyclerView.Adapter<RecentSongsAdapter.RecentSongViewHolder>() {

    inner class RecentSongViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val songImage: ImageView = itemView.findViewById(R.id.songImage)
        val songTitle: TextView = itemView.findViewById(R.id.songTitle)
        val songArtist: TextView = itemView.findViewById(R.id.songArtist)
        val playButton: ImageButton = itemView.findViewById(R.id.playButton)

        fun bind(song: RecentSong) {
            songTitle.text = song.title
            songArtist.text = song.artist

            itemView.setOnClickListener {
                onSongClick(song)
            }

            playButton.setOnClickListener {
                onSongClick(song)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecentSongViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_recent_song, parent, false)
        return RecentSongViewHolder(view)
    }

    override fun onBindViewHolder(holder: RecentSongViewHolder, position: Int) {
        holder.bind(songs[position])
    }

    override fun getItemCount(): Int = songs.size
}
