package com.example.composebasic.bottom_nav.screen

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.composebasic.bottom_nav.SharredVM

@Composable
fun SettingsScreen(vm: SharredVM) {
    Text(
        text = "Logged user: ${vm.username}",
        modifier = Modifier.padding(16.dp)
    )
}