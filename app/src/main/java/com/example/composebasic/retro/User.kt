package com.example.composebasic.retro

data class User (
    val id: Int,
    val firstName: String,
    val lastName: String,
    val email: String,
    val image: String
)

data class UserResponse(
    val users: List<User>,
    val total: Int,
    val skip: Int,
    val limit: Int
)