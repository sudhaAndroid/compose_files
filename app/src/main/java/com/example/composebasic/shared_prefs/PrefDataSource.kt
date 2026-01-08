package com.example.composebasic.shared_prefs

import android.content.Context
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class PrefDataSource(context: Context) {
        private val prefs = context.getSharedPreferences("user_prefs",Context.MODE_PRIVATE)
    private val _nameFlow = MutableStateFlow(getName())
    val nameFlow : StateFlow<String> = _nameFlow

    fun saveName(str : String){
        prefs.edit().putString("username",str).apply()
        _nameFlow.value = str
    }

    private fun getName(): String =
        prefs.getString("username", "") ?: ""
}