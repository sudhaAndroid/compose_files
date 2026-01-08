package com.example.composebasic.flow_liveData

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitNetworkModule {
    val interceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }
    val reto_client = OkHttpClient.Builder().addInterceptor(interceptor).build()

    val api :ApiRetroInterface by lazy {
        Retrofit.Builder().baseUrl("https://jsonplaceholder.typicode.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .client(reto_client).
            build()
            .create(ApiRetroInterface::class.java)
    }
}