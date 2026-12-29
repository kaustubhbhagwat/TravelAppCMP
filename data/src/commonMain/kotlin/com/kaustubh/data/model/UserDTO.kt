package com.kaustubh.data.model

import kotlinx.serialization.Serializable

@Serializable
data class UserDTO(
    val email: String,
    val firstName: String,
    val id: String,
    val isActive: String,
    val lastName: String,
    val phone: String,
    val role: String
)