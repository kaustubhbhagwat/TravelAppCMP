package com.kaustubh.domain.model

data class UserModel(
    val id: String,
    val firstName: String,
    val lastName: String,
    val authToken: String,
    val email: String
)
