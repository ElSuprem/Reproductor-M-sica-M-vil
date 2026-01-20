package com.example.video_player.data.models

data class Song(
    val id: String,
    val title: String,
    val artist: String,
    val duration: String,
    val plays: String,
    val imageUrl: String = "",
    val audioUrl: String = "",
    var isFavorite: Boolean = false,
    val isPlaying: Boolean = false
)

data class Album(
    val id: String,
    val title: String,
    val artist: String,
    val imageUrl: String = "",
    val songs: List<Song> = emptyList()
)

data class Genre(
    val id: String,
    val name: String,
    val color: Long, // Color as Long (e.g., 0xFF8B5CF6)
    val imageUrl: String = ""
)

data class FeedPost(
    val id: String,
    val user: User,
    val imageUrl: String,
    val song: Song,
    val likes: Int,
    val comments: Int,
    val timeAgo: String
)

data class User(
    val id: String,
    val name: String,
    val avatarUrl: String = ""
)
