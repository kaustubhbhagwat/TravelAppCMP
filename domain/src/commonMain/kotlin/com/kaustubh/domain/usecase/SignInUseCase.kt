package com.kaustubh.domain.usecase

import com.kaustubh.domain.model.UserModel
import com.kaustubh.domain.repository.UserRepository

class SignInUseCase(private val repository: UserRepository) {
    suspend fun execute(userName:String, password:String): Result<UserModel>{
        return repository.login(userName,password)
    }
}