package com.veintiundias.app.data.repository

import com.veintiundias.app.data.api.ApiClient
import com.veintiundias.app.data.api.ApiResult
import com.veintiundias.app.domain.models.Lesson
import com.veintiundias.app.domain.models.ProgressResponse
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LessonRepository @Inject constructor(
    private val apiClient: ApiClient
) {
    suspend fun getLessons(): ApiResult<List<Lesson>> {
        return try {
            val response = apiClient.apiService.getLessons()
            if (response.isSuccessful && response.body() != null) {
                ApiResult.Success(response.body()!!)
            } else {
                ApiResult.Error(response.message(), response.code())
            }
        } catch (e: Exception) {
            ApiResult.Error(e.message ?: "Unknown error")
        }
    }

    suspend fun getLesson(day: Int): ApiResult<Lesson> {
        return try {
            val response = apiClient.apiService.getLesson(day)
            if (response.isSuccessful && response.body() != null) {
                ApiResult.Success(response.body()!!)
            } else {
                ApiResult.Error(response.message(), response.code())
            }
        } catch (e: Exception) {
            ApiResult.Error(e.message ?: "Unknown error")
        }
    }

    suspend fun completeLesson(day: Int): ApiResult<ProgressResponse> {
        return try {
            val response = apiClient.apiService.completeLesson(day)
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