package com.example.composebasic.retro

import retrofit2.http.GET

interface ApiInterface {
 @GET("users")
 suspend fun getUsers() : UserResponse
}