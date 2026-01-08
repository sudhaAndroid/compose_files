package com.example.composebasic.mvvm

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue

@Composable
fun MvvmRoute(
    viewModel: UserViewModel = viewModel()
) {
    val userList by viewModel.users.collectAsState()

    MvvmScreen(userList = userList)
}