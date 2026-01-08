package com.example.composebasic

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.navDeepLink
import androidx.navigation.navigation
import com.example.composebasic.anim.AnimationRoute
import com.example.composebasic.row_list.CombineProject
import com.example.composebasic.bottom_nav.BottomNavRoute
import com.example.composebasic.flow_liveData.ApiIntegrationRoute
import com.example.composebasic.flow_liveData.UserViewModel
import com.example.composebasic.mvvm.MvvmRoute
import com.example.composebasic.nav.HomeDeepScreen
import com.example.composebasic.nav.ProfileDeepScreen
import com.example.composebasic.nav.SettingDeepScreen
import com.example.composebasic.retro.RetrofitRoute
import com.example.composebasic.room.RoomDBRoute
import com.example.composebasic.shared_prefs.DataStoreManager
import com.example.composebasic.shared_prefs.SettingsViewModel
import com.example.composebasic.shared_prefs.SettingsViewModelFactory
import com.example.composebasic.shared_prefs.SharedDataPrefernceRoute
import com.example.composebasic.ui.LoginScreen
import com.example.composebasic.ui.RegisterScreen

class MainActivity: ComponentActivity() {
    private val viewModel by viewModels<UserViewModel>()
    val dataStoreManager = DataStoreManager(this)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        setContent {
            val viewModel: SettingsViewModel = viewModel(
                factory = SettingsViewModelFactory(dataStoreManager)
            )
            MaterialTheme {
                AppNavigation(viewModel)
            }
        }
    }

    @Composable
    fun AppNavigation(viewModel: SettingsViewModel) {
        val controller = rememberNavController()

        NavHost(navController = controller, startDestination = "home") {
            navigation(
                route = "home",
                startDestination = "home"
            ) {
                composable("home") {
                    HomeScreen(controller)
                }

                composable("register") {
                    RegisterScreen()
                }
                composable("ui_module") {
                    LoginScreen(controller)
                }

                composable("mvvm") {
                    MvvmRoute()
                    /*   ✔ Navigation calls MvvmRoute()
                ✔ MvvmRoute() supplies userList
                ✔ MvvmScreen() stays stateless*/
                }

                composable("retrofit") {
                    RetrofitRoute()
                }

                composable("room") {
                    RoomDBRoute()
                }

                composable("bottom_nav") {
                    BottomNavRoute()
                }
                composable("list_row") {
                    CombineProject()
                }
                composable("api_integration") {
                    ApiIntegrationRoute(this@MainActivity.viewModel)
                }
                composable("share_pref") {
                    SharedDataPrefernceRoute(viewModel)
                }
                composable("animation") {
                    AnimationRoute()
                }

            }

            navigation(
                route = "Screen.Home.route",
                startDestination = "home_route"
            ) {
               composable(Screen.Home.route) {
                    HomeDeepScreen(
                        onProfileClick = {
                            controller.navigate(
                                Screen.Profile.createRoute("101")
                            )
                        },
                        onSettingsClick = {
                            controller.navigate(Screen.Settings.route)
                        }
                    )
                }


                    composable(
                        route = Screen.Profile.route,
                        arguments = listOf(
                            navArgument("userId") {
                                type = NavType.StringType
                            }
                        ),
                        deepLinks = listOf(
                            navDeepLink {
                                uriPattern = "myapp://profile/{userId}"
                            }
                        )
                    ) { backStackEntry ->
                        val userId = backStackEntry.arguments?.getString("userId")
                        ProfileDeepScreen(userId ?: "")
                    }

            composable(Screen.Settings.route) {
                SettingDeepScreen()
            }
            }
        }


    }



}


