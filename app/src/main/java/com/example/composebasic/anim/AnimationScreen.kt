package com.example.composebasic.anim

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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun AnimationScreen() {
    var screen by remember { mutableStateOf("MENU") }

    when(screen){
        "MENU" -> Column(modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally) {
            Button(onClick = { screen = "STATE" }) {
                Text("AnimatedAsState")
            }
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = { screen = "TRANSITION" }) {
                Text("updateTransition")
            }
            Button(onClick = { screen = "VISIBILITY" })
            { Text("AnimatedVisibility") }
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = { screen = "CONTENT" }) { Text("AnimatedContent") }
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = { screen = "INFINITE" }) { Text("InfiniteTransition") }
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = { screen = "ANIMATABLE" }) { Text("Animatable") }
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = { screen = "CROSSFADE" }) { Text("Crossfade") }
        }
            "STATE" -> AnimatedAsScreen{screen ="MENU"}
            "TRANSITION" -> UpdateTransitionScreen{screen ="MENU"}
        "VISIBILITY" -> AnimatedVisibilityScreen { screen = "MENU" }
        "CONTENT" -> AnimatedContentScreen { screen = "MENU" }
        "INFINITE" -> InfiniteAnimationScreen { screen = "MENU" }
        "ANIMATABLE" -> AnimatableScreen { screen = "MENU" }
        "CROSSFADE" -> CrossfadeScreen { screen = "MENU" }

    }
}

@Preview(showBackground = true)
@Composable
fun AnimatedUi(){
    MaterialTheme{
        AnimationScreen()
    }
}