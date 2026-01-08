package com.example.composebasic.room
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun RoomDBRoute( ) {
   val  viewModel: RoomViewModel =viewModel()
    RoomScreen (viewModel)
}