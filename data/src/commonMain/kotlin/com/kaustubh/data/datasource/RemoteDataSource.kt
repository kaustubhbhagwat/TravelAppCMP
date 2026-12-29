package com.kaustubh.data.datasource

import com.kaustubh.data.model.SignInResponse
import com.kaustubh.data.model.request.SignInRequest
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody

class RemoteDataSource(private val httpClient: HttpClient, private val baseUrl: String) {
    private val BASE_URL = baseUrl
    private val SIGN_IN_ENDPOINT = "$BASE_URL/auth/login"

    suspend fun signIn(request: SignInRequest): Result<SignInResponse> {
        return try {
            val response = httpClient.post(urlString = SIGN_IN_ENDPOINT) {
                setBody(request)
            }
            Result.success(response.body())

        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}