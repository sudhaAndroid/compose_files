package com.example.composebasic.room

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.unit.dp


@Composable
fun RoomScreen(viewmodel: RoomViewModel) {
    val users by viewmodel.users.collectAsState(initial = emptyList())

    var email by remember {
        mutableStateOf("")
    }
    var selectedUser by remember { mutableStateOf<UserEntity?>(null) }
    var name by remember {
        mutableStateOf("")
    }
    
    Column(modifier = Modifier
        .fillMaxWidth()
        .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
        ) {

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Name") }
        )

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") }
        )
        Button(modifier = Modifier.fillMaxWidth(), onClick = {
            if (selectedUser == null) {
                viewmodel.addUser(name, email)
            } else {
                viewmodel.updateUser(
                    selectedUser!!.copy(
                        name = name,
                        email = email
                    )
                )
            }
            selectedUser = null
            name = ""
            email = ""
        }) {
            Text("Add User")
        }

        Spacer(modifier = Modifier.padding(12.dp))

        LazyColumn {
            items(users) { user ->
                UserRoomItem(
                    user = user,
                    onClick = {
                        selectedUser = user
                        name = user.name
                        email = user.email
                    },
                    onLongClick = {
                        viewmodel.deleteUser(user)
                    }
                )
            }

        }

    }

}