package com.example.composebasic.mvvm

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType.Companion.Text
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.navigation.NavHostController
/*Flow diagram*/
/*NavHost → Route (ViewModel) → Screen (UI)
Preview → Screen (Fake Data)*/
@Composable
fun MvvmScreen( userList: List<User>) {
    val context = LocalContext.current
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp)
    ) {
        items(userList) { user ->
            UserItem(user, onClick = {
                Toast.makeText(context,""+user.email,Toast.LENGTH_LONG).show()
            })

        }
    }
}



@Preview(showBackground = true)
@Composable
fun MvvmScreenPreview() {

    val fakeUsers = listOf(
        User(1, "Sudha", "sudha@gmail.com"),
        User(2, "Akshita", "akshita@gmail.com"),
        User(3, "bala", "bala@gmail.com")
    )

    MaterialTheme {
        MvvmScreen(userList = fakeUsers)
    }
}

