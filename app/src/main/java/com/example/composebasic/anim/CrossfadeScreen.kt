package com.example.composebasic.anim

import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.sp

@Composable
fun CrossfadeScreen(function :()-> Unit){
    var page by remember { mutableStateOf("Home") }


    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Crossfade(targetState = page, label = "") {
            Text(it, fontSize = 24.sp)
        }
        Button(onClick = { page = if (page == "Home") "Profile" else "Home" }) {
            Text("Switch")
        }
        Button(onClick = function) { Text("Back") }
    }
}