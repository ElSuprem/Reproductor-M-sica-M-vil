package com.example.video_player.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.video_player.data.models.Song
import com.example.video_player.ui.theme.*
import kotlin.math.roundToInt

@Composable
fun FullPlayerScreen(
    song: Song,
    isPlaying: Boolean,
    currentProgress: Float, // 0f to 1f
    onPlayPauseClick: () -> Unit,
    onNextClick: () -> Unit,
    onPreviousClick: () -> Unit,
    onSeek: (Float) -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    var offsetY by remember { mutableStateOf(0f) }
    var isFavorite by remember { mutableStateOf(song.isFavorite) }

    Box(
        modifier = modifier
            .fillMaxSize()
            .offset { IntOffset(0, offsetY.roundToInt()) }
            .pointerInput(Unit) {
                detectVerticalDragGestures(
                    onDragEnd = {
                        if (offsetY > 300) {
                            onDismiss()
                        } else {
                            offsetY = 0f
                        }
                    },
                    onVerticalDrag = { _, dragAmount ->
                        val newOffset = offsetY + dragAmount
                        if (newOffset >= 0) {
                            offsetY = newOffset
                        }
                    }
                )
            }
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        BackgroundDark,
                        BackgroundLight,
                        BackgroundDark
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            // Top Bar
            PlayerTopBar(
                onDismiss = onDismiss
            )

            // Main Content
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(32.dp))

                // Album Art
                AlbumArtSection(song = song)

                Spacer(modifier = Modifier.height(40.dp))

                // Song Info
                SongInfoSection(song = song)

                Spacer(modifier = Modifier.height(24.dp))

                // Action Buttons (Like, Share, etc)
                ActionButtonsRow(
                    isFavorite = isFavorite,
                    onFavoriteClick = { isFavorite = !isFavorite },
                    onShareClick = { /* Share */ },
                    onAddToPlaylistClick = { /* Add to playlist */ }
                )

                Spacer(modifier = Modifier.height(32.dp))

                // Waveform (animated)
                WaveformSection(
                    progress = currentProgress,
                    isPlaying = isPlaying,
                    onSeek = onSeek
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Time indicators
                TimeRow(
                    currentTime = formatTime((currentProgress * parseDuration(song.duration)).toInt()),
                    totalTime = song.duration
                )

                Spacer(modifier = Modifier.weight(1f))

                // Playback Controls
                PlaybackControls(
                    isPlaying = isPlaying,
                    onPreviousClick = onPreviousClick,
                    onPlayPauseClick = onPlayPauseClick,
                    onNextClick = onNextClick
                )

                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@Composable
fun PlayerTopBar(
    onDismiss: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onDismiss) {
            Icon(
                Icons.Default.KeyboardArrowDown,
                contentDescription = "Close",
                tint = Color.White,
                modifier = Modifier.size(32.dp)
            )
        }

        // Swipe indicator
        Box(
            modifier = Modifier
                .width(40.dp)
                .height(4.dp)
                .clip(RoundedCornerShape(2.dp))
                .background(Color.White.copy(alpha = 0.3f))
        )

        IconButton(onClick = { /* More options */ }) {
            Icon(
                Icons.Default.MoreVert,
                contentDescription = "More",
                tint = Color.White
            )
        }
    }
}

@Composable
fun AlbumArtSection(song: Song) {
    Box(
        modifier = Modifier
            .size(320.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(
                        SoundCloudOrange,
                        SoundCloudDarkOrange
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        // Placeholder - In real app, load actual image
        Icon(
            Icons.Default.MusicNote,
            contentDescription = null,
            tint = Color.White.copy(alpha = 0.5f),
            modifier = Modifier.size(120.dp)
        )
    }
}

@Composable
fun SongInfoSection(song: Song) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = song.title,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = song.artist,
            style = MaterialTheme.typography.titleMedium,
            color = TextSecondary
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = "${song.plays} reproducciones",
            style = MaterialTheme.typography.bodyMedium,
            color = TextTertiary
        )
    }
}

@Composable
fun ActionButtonsRow(
    isFavorite: Boolean,
    onFavoriteClick: () -> Unit,
    onShareClick: () -> Unit,
    onAddToPlaylistClick: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        // Like button
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            IconButton(
                onClick = onFavoriteClick,
                modifier = Modifier.size(48.dp)
            ) {
                Icon(
                    if (isFavorite) Icons.Filled.Favorite else Icons.Default.FavoriteBorder,
                    contentDescription = "Like",
                    tint = if (isFavorite) SoundCloudOrange else Color.White,
                    modifier = Modifier.size(28.dp)
                )
            }
            Text(
                "Me gusta",
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary
            )
        }

        // Share button
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            IconButton(
                onClick = onShareClick,
                modifier = Modifier.size(48.dp)
            ) {
                Icon(
                    Icons.Default.Share,
                    contentDescription = "Share",
                    tint = Color.White,
                    modifier = Modifier.size(28.dp)
                )
            }
            Text(
                "Compartir",
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary
            )
        }

        // Add to playlist
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            IconButton(
                onClick = onAddToPlaylistClick,
                modifier = Modifier.size(48.dp)
            ) {
                Icon(
                    Icons.Default.PlaylistAdd,
                    contentDescription = "Add to playlist",
                    tint = Color.White,
                    modifier = Modifier.size(28.dp)
                )
            }
            Text(
                "Añadir",
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary
            )
        }
    }
}

@Composable
fun WaveformSection(
    progress: Float,
    isPlaying: Boolean,
    onSeek: (Float) -> Unit
) {
    // Animated waveform bars
    val numberOfBars = 50
    val bars = remember { List(numberOfBars) { (20..80).random() } }

    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp),
            horizontalArrangement = Arrangement.spacedBy(2.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            bars.forEachIndexed { index, height ->
                val barProgress = index.toFloat() / numberOfBars
                val isPassed = barProgress <= progress
                
                val animatedHeight by animateFloatAsState(
                    targetValue = if (isPlaying && isPassed) height.toFloat() * 1.2f else height.toFloat(),
                    animationSpec = infiniteRepeatable(
                        animation = tween(
                            durationMillis = 300 + (index * 10),
                            easing = FastOutSlowInEasing
                        ),
                        repeatMode = RepeatMode.Reverse
                    ),
                    label = "wave"
                )

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(animatedHeight.dp)
                        .clip(RoundedCornerShape(1.dp))
                        .background(
                            if (isPassed) SoundCloudOrange else Color.White.copy(alpha = 0.3f)
                        )
                )
            }
        }

        // Progress slider
        Slider(
            value = progress,
            onValueChange = onSeek,
            modifier = Modifier.fillMaxWidth(),
            colors = SliderDefaults.colors(
                thumbColor = SoundCloudOrange,
                activeTrackColor = SoundCloudOrange,
                inactiveTrackColor = Color.White.copy(alpha = 0.3f)
            )
        )
    }
}

@Composable
fun TimeRow(
    currentTime: String,
    totalTime: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = currentTime,
            style = MaterialTheme.typography.bodySmall,
            color = TextSecondary
        )
        Text(
            text = totalTime,
            style = MaterialTheme.typography.bodySmall,
            color = TextSecondary
        )
    }
}

@Composable
fun PlaybackControls(
    isPlaying: Boolean,
    onPreviousClick: () -> Unit,
    onPlayPauseClick: () -> Unit,
    onNextClick: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Shuffle
        IconButton(onClick = { /* Shuffle */ }) {
            Icon(
                Icons.Default.Shuffle,
                contentDescription = "Shuffle",
                tint = Color.White,
                modifier = Modifier.size(28.dp)
            )
        }

        // Previous
        IconButton(
            onClick = onPreviousClick,
            modifier = Modifier.size(56.dp)
        ) {
            Icon(
                Icons.Default.SkipPrevious,
                contentDescription = "Previous",
                tint = Color.White,
                modifier = Modifier.size(36.dp)
            )
        }

        // Play/Pause
        IconButton(
            onClick = onPlayPauseClick,
            modifier = Modifier
                .size(72.dp)
                .background(SoundCloudOrange, CircleShape)
        ) {
            Icon(
                if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                contentDescription = if (isPlaying) "Pause" else "Play",
                tint = Color.White,
                modifier = Modifier.size(40.dp)
            )
        }

        // Next
        IconButton(
            onClick = onNextClick,
            modifier = Modifier.size(56.dp)
        ) {
            Icon(
                Icons.Default.SkipNext,
                contentDescription = "Next",
                tint = Color.White,
                modifier = Modifier.size(36.dp)
            )
        }

        // Repeat
        IconButton(onClick = { /* Repeat */ }) {
            Icon(
                Icons.Default.Repeat,
                contentDescription = "Repeat",
                tint = Color.White,
                modifier = Modifier.size(28.dp)
            )
        }
    }
}

// Helper functions
fun formatTime(seconds: Int): String {
    val mins = seconds / 60
    val secs = seconds % 60
    return String.format("%d:%02d", mins, secs)
}

fun parseDuration(duration: String): Int {
    val parts = duration.split(":")
    return if (parts.size == 2) {
        parts[0].toInt() * 60 + parts[1].toInt()
    } else {
        0
    }
}
