package com.example.composebasic.bottom_nav

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.composebasic.bottom_nav.screen.MainScreen
import com.example.composebasic.bottom_nav.screen.ProfileScreen
import com.example.composebasic.bottom_nav.screen.SettingsScreen


@Composable
fun BottomNavRoute() {
    val controller = rememberNavController()
    val sharedVm: SharredVM = viewModel()

    val screen = listOf(
        BottomClass.Home,
        BottomClass.Profile,
        BottomClass.Setting
    )

    Scaffold(
        bottomBar = {
            NavigationBar {
                val currentRoute =
                    controller.currentBackStackEntryAsState().value?.destination?.route

                screen.forEach { screen ->
                    NavigationBarItem(
                        selected = currentRoute == screen.route,
                        onClick = {
                            controller.navigate(screen.route) {
                                popUpTo(controller.graph.startDestinationId) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        label = { Text(screen.name) },
                        icon = { Icon(imageVector = screen.icon, contentDescription = screen.name)}
                    )
                }
            }
        }
    ) { paddding ->
        NavHost(
            navController = controller,
            startDestination = BottomClass.Home.route,
            modifier = Modifier.padding(paddding)
        ) {

            composable(BottomClass.Home.route) {
                MainScreen(sharedVm)
            }

            composable(BottomClass.Profile.route) {
                ProfileScreen(sharedVm)
            }

            composable(BottomClass.Setting.route) {
                SettingsScreen(sharedVm)
            }
        }
    }
}


