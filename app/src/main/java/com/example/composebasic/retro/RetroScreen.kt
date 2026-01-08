package com.example.composebasic.retro

import android.widget.Toast
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composebasic.mvvm.MvvmScreen

@Composable
fun RetroScreen(userList: List<User>) {
    val context = LocalContext.current

    LazyColumn (
        modifier =Modifier.fillMaxWidth(),
           contentPadding = PaddingValues(12.dp)
        ){items(userList){ item: User ->
            UserItemData(item ,onClick={
                Toast.makeText(context,""+item.firstName, Toast.LENGTH_LONG).show()
            })
    }
    }
    }
@Preview
@Composable
fun RetroScreenPreview(){
    val fakeUsers = listOf(
            User(1, "Sudha","aaa", "sudha@gmail.com","https://dummyjson.com/icon/emilys/128"),
        User(2, "Akshita","aaa" ,"akshita@gmail.com","https://dummyjson.com/icon/emilys/128"),
        User(3, "bala", "aaa","bala@gmail.com",""))
                MaterialTheme {
            RetroScreen(userList = fakeUsers)
        }
}
