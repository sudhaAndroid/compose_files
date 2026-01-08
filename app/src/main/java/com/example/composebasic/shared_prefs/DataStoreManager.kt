package com.example.composebasic.shared_prefs

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.datastore by preferencesDataStore("user_datastore")
class DataStoreManager(private val context: Context) {

    companion object{
      val USER_NAME = stringPreferencesKey("username")
    }

    val nameFlow : Flow<String> = context.datastore.data.map {it[USER_NAME]?: ""}
    suspend fun saveName ( name : String){
        context.datastore.edit { it[USER_NAME]= name  }
    }


}