package com.example.composebasic.row_list

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.Alignment
import androidx.compose.ui.tooling.preview.Preview
import com.example.composebasic.row_list.Category


@Composable
fun CombineRowColumn (){
    val user_list = listOf(
        Category(1, "Android"),
        Category(2, "Compose"),
        Category(3, "Kotlin"),
        Category(4, "Room"),
        Category(5, "MVVM")
    )
    val users = List(20){
        User_list(it,"User_list $it")
    }

    LazyColumn (verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally){
        // 🔹 Header
        item {
            Text(text = "Dashboard",
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(16.dp),
                )
        }
        // 🔹 Horizontal List inside LazyColumn
        item{
            CategoryRow(user_list)
        }

        // 🔹 Vertical List
        items(users){
            user ->
            UserItemVerticalList(user)
        }
    }
}
@Preview(showBackground = true)
@Composable
fun CombineProjectPreview(){
    MaterialTheme{
        CombineProject()
    }
}


