package com.kaustubh.domain.repository

import com.kaustubh.domain.model.UserModel

interface UserRepository {
    suspend fun login(userName: String, password: String): Result<UserModel>
}
