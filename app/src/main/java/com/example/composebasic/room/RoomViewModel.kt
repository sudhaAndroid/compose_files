package com.example.composebasic.room

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.composebasic.mvvm.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class RoomViewModel(  application: Application
) : AndroidViewModel(application) {
    private val appContext = getApplication<Application>()
    val dao = AppDatabase.getDatabase(appContext).userDao()
    val repository = RoomRepo(dao)

    val users = repository.users

    fun addUser( name : String,email : String){
        viewModelScope.launch {
            repository.insert(UserEntity(name=name, email =  email))
        }
    }

    fun updateUser(userEntity: UserEntity){
        viewModelScope.launch {
            repository.update(userEntity)
        }
    }

    fun deleteUser(userEntity: UserEntity){
        viewModelScope.launch {
            repository.delete(userEntity)
        }
    }
}