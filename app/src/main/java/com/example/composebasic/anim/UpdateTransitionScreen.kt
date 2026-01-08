package com.example.composebasic.anim

import androidx.compose.animation.animateColor
import androidx.compose.animation.core.animateDp
import androidx.compose.animation.core.updateTransition
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun UpdateTransitionScreen(onBack:() -> Unit){
    var selected by remember { mutableStateOf(false) }
    val transition = updateTransition(selected, label = "")


    val color by transition.animateColor(label = "") {
        if (it) Color.Green else Color.Red
    }


    val size by transition.animateDp(label = "") {
        if (it) 150.dp else 80.dp
    }


    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(size)
                .background(color)
                .clickable { selected = !selected }
        )
        Button(onClick = onBack) { Text("Back") }
    }
}