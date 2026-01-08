package com.example.composebasic

sealed class Screen(val route : String) {
    object Home : Screen("home")
    object Settings : Screen("settings")


    object Profile : Screen("profile/{userId}") {
        fun createRoute(userId: String) = "profile/$userId"
    }
}