package com.example.composebasic.anim

import androidx.compose.animation.AnimatedContent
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
fun AnimatedContentScreen(function: () -> Unit) {
    var count by remember { mutableStateOf(0) }


    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Button(onClick = { count++ }) { Text("Increment") }


        AnimatedContent(targetState = count, label = "") {
            Text("Count: $it", fontSize = 24.sp)
        }
        Button(onClick = function) { Text("Back") }
    }
}