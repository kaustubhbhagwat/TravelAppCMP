package com.kaustubh.data.repository

import com.kaustubh.data.datasource.RemoteDataSource
import com.kaustubh.data.mappers.UserMapper
import com.kaustubh.data.model.UserDTO
import com.kaustubh.data.model.request.SignInRequest
import com.kaustubh.domain.model.UserModel
import com.kaustubh.domain.repository.UserRepository

class UserRepositoryImpl(val dataSource: RemoteDataSource) : UserRepository {
    override suspend fun login(
        email: String,
        password: String
    ): Result<UserModel> {
        return try {
            val response = dataSource.signIn(SignInRequest(email, password))
            if (response.isSuccess) {
                val userDTO = response.getOrNull()!!
                val userModel = UserMapper.toDomain(userDTO.user, userDTO.token)
                Result.success(userModel)
            } else {
                Result.failure(Exception("Login Failed with status code: {${response.exceptionOrNull()}}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}