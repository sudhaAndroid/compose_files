package com.example.composebasic.nav

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeDeepScreen(onProfileClick: () -> Unit,
                   onSettingsClick: () -> Unit) {

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(4.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {
            Button(onClick = onProfileClick) {
                Text("Go to Profile")
            }
        Spacer(modifier = Modifier.height(6.dp))
          Button(onClick = { onSettingsClick }) {
              Text(text = "Go to Settings")
          }
    }
}