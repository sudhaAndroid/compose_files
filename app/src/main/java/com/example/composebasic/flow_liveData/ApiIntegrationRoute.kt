package com.example.composebasic.flow_liveData

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun ApiIntegrationRoute(viewModel: UserViewModel = viewModel()) {


    ApiIntegrationScreen(viewModel)
}