package com.example.composebasic.flow_liveData

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.foundation.lazy.items

@Composable
fun ApiIntegrationScreen(viewModel: UserViewModel) {
    // Option 1: Collect Flow
    val users by viewModel.users.collectAsState()

    // Option 2: Observe LiveData
    val users_l by viewModel.usersLiveData.observeAsState(emptyList())
    LazyColumn(verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally)   {
        item{
            Text(text="Livedata with Flow",
                style = MaterialTheme.typography.displayLarge,
                modifier= Modifier.padding(12.dp))
        }

        item {
            LazyRow {
                items(users_l) { user ->
                    UserHorizontalItem(user)
                }
            }
        }


        // 🔹 Vertical List
        items(users) { user ->
            VerticalItem(user)
        }

    }
}