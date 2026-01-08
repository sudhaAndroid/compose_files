package com.example.composebasic.shared_prefs

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

class SharedDataRepository (val prefSource: PrefDataSource,val dataStoreSource: DataStoreManager){
    fun prefNameFlow(): StateFlow<String> =
        prefSource.nameFlow

    fun dataStoreNameFlow(): Flow<String> =
        dataStoreSource.nameFlow

    fun saveToPref(name: String) {
        prefSource.saveName(name)
    }

    suspend fun saveToDataStore(name: String) {
        dataStoreSource.saveName(name)
    }
}