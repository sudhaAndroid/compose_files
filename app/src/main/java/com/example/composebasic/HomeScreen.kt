package com.example.composebasic

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.composebasic.ui.theme.ComposeBasicTheme


//FlowDiagram
/*MainActivity
↓
AppNavGraph
↓
HomeScreen Button Click
↓
UiScreen()*/

@Composable
fun HomeScreen(controller : NavController){
        Column (
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
                 verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(onClick = { controller.navigate("ui_module") }) {
                Text("Main UI Modules")
            }

            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = { controller.navigate("mvvm") }) {
                Text("Mvvm Screen")
            }
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = { controller.navigate("retrofit") }) {
                Text("Retrofit")
            }
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = { controller.navigate("room") }) {
                Text("Room Databsase")
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = { controller.navigate("bottom_nav") }) {
                Text("Bottom Navigation")
            }
            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = { controller.navigate("list_row") }) {
                Text("Horizontal and Vertical List")
            }

            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = { controller.navigate("api_integration") }) {
                Text("API  Integration")
            }
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = { controller.navigate("share_pref") }) {
                Text("Session Management")
            }
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = { controller.navigate("animation") }) {
                Text("Animation")
            }
        }
        }


@Preview()
@Composable
fun HomeScreenPreview () {
    MaterialTheme {
        ComposeBasicTheme {
            val controller = rememberNavController()
            HomeScreen(controller)
        }
    }

}