package com.example.video_player.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Feed : Screen("feed")
    object Search : Screen("search")
    object Library : Screen("library")
}
