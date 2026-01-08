package com.example.composebasic.bottom_nav

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomClass(
    val route: String,
    val name: String,
    val icon: ImageVector){

    object Home : BottomClass("home","Home",Icons.Default.Home)
    object Profile : BottomClass ("profile", "Profile",Icons.Default.Person)
    object Setting : BottomClass("setting","Settings",Icons.Default.Settings)
}
