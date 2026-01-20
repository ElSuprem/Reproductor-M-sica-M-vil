package com.example.video_player.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.video_player.data.models.Album
import com.example.video_player.data.models.Song
import com.example.video_player.ui.theme.*

@Composable
fun HomeScreen(
    onSongClick: (Song) -> Unit
) {
    // Sample data
    val favoriteSongs = remember {
        listOf(
            Song("1", "Torrijas de Oro", "Chef Antonio", "3:45", "1.2M"),
            Song("2", "Summer Vibes", "The Beachboys", "4:10", "980K"),
            Song("3", "Rock Anthem", "Electric Band", "3:30", "1.5M"),
            Song("4", "Jazz Night", "Smooth Trio", "4:20", "750K")
        )
    }

    val recommendedAlbums = remember {
        listOf(
            Album("1", "Wine & Shake", "SoHigh, KIRA"),
            Album("2", "Lollipop x My Type", "KIRA, SSP"),
            Album("3", "ZWILLING", "zwilling, FRITTA"),
            Album("4", "DOECHII x MISSY", "Icee Red")
        )
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark),
        contentPadding = PaddingBottom(80.dp) // Space for mini player
    ) {
        // Top Bar
        item {
            HomeTopBar()
        }

        // Favorites Section
        item {
            Spacer(modifier = Modifier.height(16.dp))
            FavoritesSection()
            Spacer(modifier = Modifier.height(8.dp))
        }

        // Favorites Grid
        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(favoriteSongs) { song ->
                    FavoriteSongCard(
                        song = song,
                        onClick = { onSongClick(song) }
                    )
                }
            }
        }

        // More Music Section
        item {
            Spacer(modifier = Modifier.height(24.dp))
            SectionHeader("Más música de la que te gusta")
            Spacer(modifier = Modifier.height(12.dp))
        }

        // Recommended Albums
        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(recommendedAlbums) { album ->
                    AlbumCard(album = album)
                }
            }
        }

        // Mix Section
        item {
            Spacer(modifier = Modifier.height(24.dp))
            SectionHeader("Mezcla para El suprem")
            Spacer(modifier = Modifier.height(12.dp))
        }

        // Mix Albums with colored borders
        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(recommendedAlbums) { album ->
                    MixAlbumCard(album = album)
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeTopBar() {
    TopAppBar(
        title = {
            Text(
                "Inicio",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
        },
        actions = {
            Text(
                "UPGRADE",
                color = SoundCloudOrange,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            IconButton(onClick = { /* Cast */ }) {
                Icon(Icons.Default.Cast, "Cast", tint = Color.White)
            }
            IconButton(onClick = { /* Upload */ }) {
                Icon(Icons.Default.CloudUpload, "Upload", tint = Color.White)
            }
            IconButton(onClick = { /* Messages */ }) {
                Icon(Icons.Default.Mail, "Messages", tint = Color.White)
            }
            IconButton(onClick = { /* Notifications */ }) {
                Icon(Icons.Default.Notifications, "Notifications", tint = Color.White)
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = BackgroundDark,
            titleContentColor = Color.White
        )
    )
}

@Composable
fun FavoritesSection() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Heart icon with gradient
        Box(
            modifier = Modifier
                .size(48.dp)
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(
                            Color(0xFFFF5500),
                            Color(0xFFFF8800)
                        )
                    ),
                    shape = RoundedCornerShape(8.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                Icons.Default.Favorite,
                contentDescription = "Favorites",
                tint = Color.White,
                modifier = Modifier.size(28.dp)
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Text(
            "Tus favoritos",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )

        Spacer(modifier = Modifier.weight(1f))

        IconButton(onClick = { /* Shuffle */ }) {
            Icon(
                Icons.Default.Shuffle,
                contentDescription = "Shuffle",
                tint = Color.White
            )
        }
    }
}

@Composable
fun SectionHeader(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.Bold,
        color = Color.White,
        modifier = Modifier.padding(horizontal = 16.dp)
    )
}

@Composable
fun FavoriteSongCard(
    song: Song,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .width(160.dp)
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = BackgroundCard
        ),
        shape = RoundedCornerShape(8.dp)
    ) {
        Column {
            // Album art placeholder
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .background(SoundCloudOrange)
            )

            Column(
                modifier = Modifier.padding(12.dp)
            ) {
                Text(
                    text = song.title,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = song.artist,
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
fun AlbumCard(album: Album) {
    Column(
        modifier = Modifier.width(140.dp)
    ) {
        Box(
            modifier = Modifier
                .size(140.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(SoundCloudOrange)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = album.title,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold,
            color = Color.White,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )

        Text(
            text = album.artist,
            style = MaterialTheme.typography.bodySmall,
            color = TextSecondary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
fun MixAlbumCard(album: Album) {
    val borderColors = listOf(GenreYellow, GenrePink, GenreCyan, GenreOrange)
    val randomColor = remember { borderColors.random() }

    Column(
        modifier = Modifier.width(140.dp)
    ) {
        Box(
            modifier = Modifier
                .size(140.dp)
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(randomColor, randomColor.copy(alpha = 0.5f))
                    ),
                    shape = RoundedCornerShape(4.dp)
                )
                .padding(2.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(4.dp))
                    .background(BackgroundDark)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(4.dp)
                        .clip(RoundedCornerShape(2.dp))
                        .background(SoundCloudOrange)
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = album.title,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold,
            color = Color.White,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )

        Text(
            text = album.artist,
            style = MaterialTheme.typography.bodySmall,
            color = TextSecondary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

fun PaddingBottom(value: Dp): PaddingValues {
    return PaddingValues(bottom = value)
}
