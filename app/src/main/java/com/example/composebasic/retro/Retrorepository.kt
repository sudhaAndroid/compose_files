package com.example.composebasic.retro

class Retrorepository {
    suspend fun getUsers() : List<User>{
        return RetrofitModule.api.getUsers().users
    }
}