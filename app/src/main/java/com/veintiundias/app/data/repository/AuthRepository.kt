package com.veintiundias.app.data.repository

import com.veintiundias.app.data.api.ApiClient
import com.veintiundias.app.data.api.ApiResult
import com.veintiundias.app.data.api.ApiService
import com.veintiundias.app.domain.models.AuthResponse
import com.veintiundias.app.domain.models.LoginRequest
import com.veintiundias.app.domain.models.RegisterRequest
import com.veintiundias.app.domain.models.User
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepository @Inject constructor(
    private val apiClient: ApiClient
) {
    val user: Flow<User?> = apiClient.preferencesManager.user
    val token: Flow<String?> = apiClient.preferencesManager.token

    suspend fun login(email: String, password: String): ApiResult<AuthResponse> {
        return try {
            val response = apiClient.apiService.login(LoginRequest(email, password))
            if (response.isSuccessful && response.body() != null) {
                val auth = response.body()!!
                apiClient.saveAuth(auth)
                ApiResult.Success(auth)
            } else {
                ApiResult.Error(response.message(), response.code())
            }
        } catch (e: Exception) {
            ApiResult.Error(e.message ?: "Unknown error")
        }
    }

    suspend fun register(name: String, email: String, password: String): ApiResult<AuthResponse> {
        return try {
            val response = apiClient.apiService.register(RegisterRequest(name, email, password))
            if (response.isSuccessful && response.body() != null) {
                val auth = response.body()!!
                apiClient.saveAuth(auth)
                ApiResult.Success(auth)
            } else {
                ApiResult.Error(response.message(), response.code())
            }
        } catch (e: Exception) {
            ApiResult.Error(e.message ?: "Unknown error")
        }
    }

    suspend fun logout() {
        apiClient.clearAuth()
    }
}