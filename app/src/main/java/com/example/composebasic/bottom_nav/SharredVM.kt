package com.example.composebasic.bottom_nav

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class SharredVM : ViewModel() {
    var username by mutableStateOf("name")
        private set

    fun updateName(name: String){
      username = name
    }
}