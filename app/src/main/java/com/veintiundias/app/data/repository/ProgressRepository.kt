package com.veintiundias.app.data.repository

import com.veintiundias.app.data.api.ApiClient
import com.veintiundias.app.data.api.ApiResult
import com.veintiundias.app.domain.models.Badge
import com.veintiundias.app.domain.models.Progress
import com.veintiundias.app.domain.models.Streak
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProgressRepository @Inject constructor(
    private val apiClient: ApiClient
) {
    suspend fun getProgress(): ApiResult<Progress> {
        return try {
            val response = apiClient.apiService.getProgress()
            if (response.isSuccessful && response.body() != null) {
                ApiResult.Success(response.body()!!)
            } else {
                ApiResult.Error(response.message(), response.code())
            }
        } catch (e: Exception) {
            ApiResult.Error(e.message ?: "Unknown error")
        }
    }

    suspend fun getStreak(): ApiResult<Streak> {
        return try {
            val response = apiClient.apiService.getStreak()
            if (response.isSuccessful && response.body() != null) {
                ApiResult.Success(response.body()!!)
            } else {
                ApiResult.Error(response.message(), response.code())
            }
        } catch (e: Exception) {
            ApiResult.Error(e.message ?: "Unknown error")
        }
    }

    suspend fun getBadges(): ApiResult<List<Badge>> {
        return try {
            val response = apiClient.apiService.getBadges()
            if (response.isSuccessful && response.body() != null) {
                ApiResult.Success(response.body()!!)
            } else {
                ApiResult.Error(response.message(), response.code())
            }
        } catch (e: Exception) {
            ApiResult.Error(e.message ?: "Unknown error")
        }
    }
}