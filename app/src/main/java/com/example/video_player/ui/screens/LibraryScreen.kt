package com.example.video_player.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.video_player.ui.theme.*

data class LibraryItem(
    val id: String,
    val title: String,
    val icon: @Composable () -> Unit
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LibraryScreen() {
    val libraryItems = remember {
        listOf(
            LibraryItem("1", "Tus me gusta") {
                Icon(Icons.Default.Favorite, null, tint = Color.White)
            },
            LibraryItem("2", "Listas") {
                Icon(Icons.Default.QueueMusic, null, tint = Color.White)
            },
            LibraryItem("3", "Álbumes") {
                Icon(Icons.Default.Album, null, tint = Color.White)
            },
            LibraryItem("4", "Siguiendo") {
                Icon(Icons.Default.People, null, tint = Color.White)
            },
            LibraryItem("5", "Emisoras") {
                Icon(Icons.Default.Radio, null, tint = Color.White)
            },
            LibraryItem("6", "Descargas") {
                Icon(Icons.Default.Download, null, tint = Color.White)
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark)
    ) {
        // Top Bar
        TopAppBar(
            title = {
                Text(
                    "Biblioteca",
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
                IconButton(onClick = { /* Settings */ }) {
                    Icon(Icons.Default.Settings, "Settings", tint = Color.White)
                }
                IconButton(onClick = { /* Profile */ }) {
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(androidx.compose.foundation.shape.CircleShape)
                            .background(SoundCloudOrange)
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = BackgroundDark,
                titleContentColor = Color.White
            )
        )

        // Import Banner
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = BackgroundCard
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Transfiere tus gemas",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Importa tu música desde Spotify, Apple Music y más en solo 3 pasos.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = { /* Import */ },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White,
                        contentColor = Color.Black
                    ),
                    shape = RoundedCornerShape(24.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        "Importar ahora",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                // Placeholder for turntable image
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(GenreBlue.copy(alpha = 0.3f))
                )
            }
        }

        // Library Items List
        LazyColumn(
            contentPadding = PaddingValues(bottom = 80.dp) // Space for mini player
        ) {
            items(libraryItems) { item ->
                LibraryItemRow(item = item)
            }
        }
    }
}

@Composable
fun LibraryItemRow(item: LibraryItem) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { /* Navigate */ }
            .padding(horizontal = 16.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier.size(24.dp),
            contentAlignment = Alignment.Center
        ) {
            item.icon()
        }

        Spacer(modifier = Modifier.width(16.dp))

        Text(
            text = item.title,
            style = MaterialTheme.typography.titleMedium,
            color = Color.White,
            modifier = Modifier.weight(1f)
        )

        Icon(
            Icons.Default.ChevronRight,
            contentDescription = null,
            tint = TextSecondary
        )
    }

    Divider(
        color = BackgroundCard,
        modifier = Modifier.padding(horizontal = 16.dp)
    )
}
