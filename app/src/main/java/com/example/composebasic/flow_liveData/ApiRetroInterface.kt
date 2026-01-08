package com.example.composebasic.flow_liveData

import kotlinx.coroutines.flow.Flow
import retrofit2.http.GET

interface ApiRetroInterface {
    @GET("posts")
    suspend fun getUsers() : List<User>
}