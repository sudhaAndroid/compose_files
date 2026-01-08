package com.example.composebasic.flow_liveData

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.composebasic.mvvm.UserRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import androidx.lifecycle.asLiveData

/*When to use asLiveData

Use it when:

Your ViewModel exposes Flow / StateFlow

Your UI (XML or older code) expects LiveData*/

/*Compose prefers Flow/StateFlow,
XML prefers LiveData,
asLiveData() is mainly for interoperability.*/

class UserViewModel : ViewModel(){
    val repository = UserRepository(RetrofitNetworkModule.api)

    // Flow
    val users : StateFlow<List<User>> =
        repository.fetchUsers()
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5000),
                emptyList()
            )

    // LiveData (derived from Flow)
    val usersLiveData: LiveData<List<User>> = users.asLiveData()
}