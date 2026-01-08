package com.example.composebasic.row_list

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CategoryRow( user_list: List<Category>) {
    LazyRow (horizontalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(horizontal = 16.dp)){

        items(user_list){item ->
            Card (
                elevation = CardDefaults.cardElevation(4.dp),
                modifier = Modifier.padding(12.dp)
            ){
                Text(
                    text=item.title,
                    modifier = Modifier.padding(6.dp)
                )
            }

        }
    }
}