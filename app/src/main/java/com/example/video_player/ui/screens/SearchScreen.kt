package com.example.video_player.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cast
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.video_player.data.models.Genre
import com.example.video_player.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen() {
    var searchQuery by remember { mutableStateOf("") }

    val genres = remember {
        listOf(
            Genre("1", "Hip Hop y Rap", 0xFF8B5CF6),
            Genre("2", "Electrónica", 0xFFEC4899),
            Genre("3", "Pop", 0xFFFBBF24),
            Genre("4", "R&B", 0xFF06B6D4),
            Genre("5", "Fiesta", 0xFFF97316),
            Genre("6", "Relax", 0xFF10B981),
            Genre("7", "Ejercicios", 0xFF3B82F6),
            Genre("8", "Tecno", 0xFFEF4444)
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark)
    ) {
        // Top Bar with Search
        TopAppBar(
            title = {},
            navigationIcon = {
                // Search Bar
                TextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    placeholder = {
                        Text("Buscar", color = TextSecondary)
                    },
                    leadingIcon = {
                        Icon(
                            Icons.Default.Search,
                            contentDescription = "Search",
                            tint = TextSecondary
                        )
                    },
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = BackgroundCard,
                        unfocusedContainerColor = BackgroundCard,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        cursorColor = SoundCloudOrange,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent
                    ),
                    shape = RoundedCornerShape(24.dp),
                    singleLine = true
                )
            },
            actions = {
                IconButton(onClick = { /* Cast */ }) {
                    Icon(
                        Icons.Default.Cast,
                        contentDescription = "Cast",
                        tint = Color.White
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = BackgroundDark
            )
        )

        if (searchQuery.isEmpty()) {
            // Show genres
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp)
            ) {
                item {
                    Text(
                        text = "Vibraciones",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )
                }

                item {
                    GenreGrid(genres = genres)
                }

                item {
                    Spacer(modifier = Modifier.height(80.dp)) // Space for mini player
                }
            }
        } else {
            // Show search results
            SearchResults(query = searchQuery)
        }
    }
}

@Composable
fun GenreGrid(genres: List<Genre>) {
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // First row - 2 items
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            GenreCard(
                genre = genres[0],
                modifier = Modifier.weight(1f)
            )
            GenreCard(
                genre = genres[1],
                modifier = Modifier
                    .weight(1f)
                    .height(200.dp)
            )
        }

        // Second row - 2 items (reversed heights)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            GenreCard(
                genre = genres[2],
                modifier = Modifier
                    .weight(1f)
                    .height(240.dp)
            )
            GenreCard(
                genre = genres[3],
                modifier = Modifier
                    .weight(1f)
                    .height(140.dp)
            )
        }

        // Third row - 2 items
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            GenreCard(
                genre = genres[4],
                modifier = Modifier
                    .weight(1f)
                    .height(180.dp)
            )
            GenreCard(
                genre = genres[5],
                modifier = Modifier
                    .weight(1f)
                    .height(160.dp)
            )
        }

        // Fourth row - 2 items
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            GenreCard(
                genre = genres[6],
                modifier = Modifier
                    .weight(1f)
                    .height(140.dp)
            )
            GenreCard(
                genre = genres[7],
                modifier = Modifier
                    .weight(1f)
                    .height(200.dp)
            )
        }
    }
}

@Composable
fun GenreCard(
    genre: Genre,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = 160.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(
                        Color(genre.color),
                        Color(genre.color).copy(alpha = 0.7f)
                    )
                )
            )
            .clickable { /* Navigate to genre */ }
            .padding(16.dp),
        contentAlignment = Alignment.BottomStart
    ) {
        Text(
            text = genre.name,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
    }
}

@Composable
fun SearchResults(query: String) {
    // Placeholder for search results
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Buscando: $query",
            style = MaterialTheme.typography.bodyLarge,
            color = TextSecondary
        )
    }
}
