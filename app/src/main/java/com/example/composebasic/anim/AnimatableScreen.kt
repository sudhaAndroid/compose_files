package com.example.composebasic.anim


import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

@Composable
fun AnimatableScreen(function: () -> Unit) {
    val offsetX = remember { Animatable(0f) }
    val scope = rememberCoroutineScope()   // ✅

    Column(horizontalAlignment = Alignment.CenterHorizontally) {

        Box(
            modifier = Modifier
                .offset { IntOffset(offsetX.value.toInt(), 0) }
                .size(100.dp)
                .background(Color.Magenta)
                .clickable {
                    scope.launch {        // ✅ coroutine, NOT composable
                        offsetX.animateTo(
                            targetValue = 300f,
                            animationSpec = tween(durationMillis = 600)
                        )
                    }
                }
        )

        Button(onClick = function) {
            Text("Back")
        }
    }
}

@Preview
@Composable
fun animatableRoute(){
    MaterialTheme{
        AnimatableScreen{"MENU"}
    }
}