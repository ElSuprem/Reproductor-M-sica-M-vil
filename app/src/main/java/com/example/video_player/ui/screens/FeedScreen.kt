package com.example.video_player.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.video_player.data.models.FeedPost
import com.example.video_player.data.models.Song
import com.example.video_player.data.models.User
import com.example.video_player.ui.theme.*

@Composable
fun FeedScreen() {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Descubre", "Siguiendo")

    // Sample feed data
    val feedPosts = remember {
        listOf(
            FeedPost(
                id = "1",
                user = User("1", "BEEFSOUP"),
                imageUrl = "",
                song = Song("1", "OUTRO", "BEEFSOUP", "2:31", "1.2K"),
                likes = 1200,
                comments = 5,
                timeAgo = "hace 6 meses"
            ),
            FeedPost(
                id = "2",
                user = User("2", "ladiferencia2006"),
                imageUrl = "",
                song = Song("2", "tussicologo", "ladiferencia2006", "2:13", "800"),
                likes = 800,
                comments = 11,
                timeAgo = "hace 3 días"
            ),
            FeedPost(
                id = "3",
                user = User("3", "SoHigh"),
                imageUrl = "",
                song = Song("3", "Wine & Shake", "SoHigh", "3:15", "2.5K"),
                likes = 2500,
                comments = 23,
                timeAgo = "hace 1 semana"
            )
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark)
    ) {
        // Tab Row
        TabRow(
            selectedTabIndex = selectedTab,
            containerColor = BackgroundDark,
            contentColor = Color.White,
            indicator = { tabPositions ->
                if (selectedTab < tabPositions.size) {
                    TabRowDefaults.SecondaryIndicator(
                        modifier = Modifier
                            .fillMaxWidth()
                            .wrapContentSize(Alignment.BottomStart)
                            .offset(x = tabPositions[selectedTab].left)
                            .width(tabPositions[selectedTab].width),
                        color = SoundCloudOrange
                    )
                }
            }
        ) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = {
                        Text(
                            text = title,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Normal
                        )
                    }
                )
            }
        }

        // Feed Content
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 80.dp) // Space for mini player
        ) {
            items(feedPosts) { post ->
                FeedPostCard(post = post)
            }
        }
    }
}

@Composable
fun FeedPostCard(post: FeedPost) {
    var isLiked by remember { mutableStateOf(false) }
    var likes by remember { mutableStateOf(post.likes) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        colors = CardDefaults.cardColors(
            containerColor = BackgroundDark
        ),
        shape = RoundedCornerShape(0.dp)
    ) {
        Column {
            // User Info Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Avatar
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(SoundCloudOrange)
                )

                Spacer(modifier = Modifier.width(8.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = post.user.name,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "ha posteado una pista",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary
                        )
                    }
                    Text(
                        text = post.timeAgo,
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary
                    )
                }

                IconButton(onClick = { /* More options */ }) {
                    Icon(
                        Icons.Default.MoreVert,
                        contentDescription = "More",
                        tint = Color.White
                    )
                }
            }

            // Post Image/Album Art
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(400.dp)
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                GenrePurple,
                                GenrePink,
                                GenreOrange
                            )
                        )
                    )
            ) {
                // Interaction buttons overlay
                Column(
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Mute button
                    IconButton(
                        onClick = { /* Toggle mute */ },
                        modifier = Modifier
                            .size(48.dp)
                            .background(Color.White.copy(alpha = 0.3f), CircleShape)
                    ) {
                        Icon(
                            Icons.Default.VolumeOff,
                            contentDescription = "Mute",
                            tint = Color.White
                        )
                    }

                    // Like button
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        IconButton(
                            onClick = {
                                isLiked = !isLiked
                                likes = if (isLiked) likes + 1 else likes - 1
                            },
                            modifier = Modifier.size(48.dp)
                        ) {
                            Icon(
                                if (isLiked) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                                contentDescription = "Like",
                                tint = if (isLiked) SoundCloudOrange else Color.White,
                                modifier = Modifier.size(32.dp)
                            )
                        }
                        Text(
                            text = formatNumber(likes),
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White
                        )
                    }

                    // Comment button
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        IconButton(
                            onClick = { /* Show comments */ },
                            modifier = Modifier.size(48.dp)
                        ) {
                            Icon(
                                Icons.Default.Comment,
                                contentDescription = "Comments",
                                tint = Color.White,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                        Text(
                            text = post.comments.toString(),
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White
                        )
                    }

                    // Add to playlist button
                    IconButton(
                        onClick = { /* Add to playlist */ },
                        modifier = Modifier
                            .size(48.dp)
                            .background(Color.White.copy(alpha = 0.3f), RoundedCornerShape(8.dp))
                    ) {
                        Icon(
                            Icons.Default.Add,
                            contentDescription = "Add",
                            tint = Color.White
                        )
                    }
                }

                // Song info at bottom
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .fillMaxWidth()
                        .background(
                            brush = Brush.verticalGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    Color.Black.copy(alpha = 0.7f)
                                )
                            )
                        )
                        .padding(16.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(bottom = 8.dp)
                    ) {
                        Icon(
                            Icons.Default.Star,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Because you followed ${post.user.name}",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "· ${post.song.duration}",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White.copy(alpha = 0.7f)
                        )
                    }

                    Text(
                        text = post.song.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            // Bottom action bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(BackgroundLight)
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // User avatar (small)
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(GenrePink)
                )

                Spacer(modifier = Modifier.width(8.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = post.song.title,
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = post.user.name,
                        style = MaterialTheme.typography.labelSmall,
                        color = TextSecondary
                    )
                }

                // Follow button
                Button(
                    onClick = { /* Follow */ },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Transparent,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(20.dp),
                    border = ButtonDefaults.outlinedButtonBorder,
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp)
                ) {
                    Text("Seguir")
                }

                // Play button
                IconButton(
                    onClick = { /* Play */ },
                    modifier = Modifier
                        .size(40.dp)
                        .background(SoundCloudOrange, CircleShape)
                ) {
                    Icon(
                        Icons.Default.PlayArrow,
                        contentDescription = "Play",
                        tint = Color.White
                    )
                }
            }
        }
    }
}

fun formatNumber(num: Int): String {
    return when {
        num >= 1000 -> "${num / 1000}.${(num % 1000) / 100}K"
        else -> num.toString()
    }
}