package com.example.composebasic.retro

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel


/*DummyJSON API
↓
Retrofit
↓
Repository
↓
ViewModel (StateFlow)
↓
Route
↓
LazyColumn (Compose UI)*/


@Composable
fun RetrofitRoute( viewModel: RetroViewModel = viewModel()){
    val users by viewModel.users.collectAsState()

    RetroScreen(userList = users)

}