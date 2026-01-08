package com.example.composebasic.mvvm

class UserRepository {

    fun getUsers() : List<User>{
        return listOf(
            User(1,"Sudha","sudha@gmail.com"),
            User(2,"ram","ram@gmail.com"),
            User(3,"android","android@gmail.com")
        )
    }
}