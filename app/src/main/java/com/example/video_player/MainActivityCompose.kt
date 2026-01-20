package com.example.video_player

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.core.view.WindowCompat
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.video_player.data.models.Song
import com.example.video_player.navigation.Screen
import com.example.video_player.ui.components.BottomNavigationBar
import com.example.video_player.ui.components.MiniPlayer
import com.example.video_player.ui.screens.*
import com.example.video_player.ui.theme.VideoPlayerTheme

class MainActivityCompose : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        WindowCompat.setDecorFitsSystemWindows(window, false)
        setContent {
            VideoPlayerTheme {
                SoundCloudApp()
            }
        }
    }
}

@Composable
fun SoundCloudApp() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: Screen.Home.route

    var currentSong by remember {
        mutableStateOf<Song?>(
            Song("1", "3. TE ENFADAS", "BEEFSOUP", "2:31", "1.2K", "", "", true, false)
        )
    }
    var isPlaying by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {
        Scaffold(
            bottomBar = {
                Column {
                    if (currentSong != null) {
                        MiniPlayer(
                            currentSong = currentSong,
                            isPlaying = isPlaying,
                            onPlayPauseClick = { isPlaying = !isPlaying },
                            onNextClick = { },
                            onPlayerClick = { }
                        )
                    }
                    BottomNavigationBar(
                        currentRoute = currentRoute,
                        onNavigate = { route ->
                            navController.navigate(route) {
                                popUpTo(Screen.Home.route) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        ) { paddingValues ->
            NavHost(
                navController = navController,
                startDestination = Screen.Home.route,
                modifier = Modifier.padding(paddingValues)
            ) {
                composable(Screen.Home.route) {
                    HomeScreen(onSongClick = { song ->
                        currentSong = song
                        isPlaying = true
                    })
                }
                composable(Screen.Feed.route) { FeedScreen() }
                composable(Screen.Search.route) { SearchScreen() }
                composable(Screen.Library.route) { LibraryScreen() }
            }
        }
    }
}