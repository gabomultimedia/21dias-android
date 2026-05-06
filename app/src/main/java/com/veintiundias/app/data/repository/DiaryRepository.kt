package com.veintiundias.app.data.repository

import com.veintiundias.app.data.api.ApiClient
import com.veintiundias.app.data.api.ApiResult
import com.veintiundias.app.domain.models.CreateDiaryRequest
import com.veintiundias.app.domain.models.DiaryEntry
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DiaryRepository @Inject constructor(
    private val apiClient: ApiClient
) {
    suspend fun getDiaryEntries(): ApiResult<List<DiaryEntry>> {
        return try {
            val response = apiClient.apiService.getDiaryEntries()
            if (response.isSuccessful && response.body() != null) {
                ApiResult.Success(response.body()!!)
            } else {
                ApiResult.Error(response.message(), response.code())
            }
        } catch (e: Exception) {
            ApiResult.Error(e.message ?: "Unknown error")
        }
    }

    suspend fun createDiaryEntry(content: String, lessonId: Int? = null, tags: List<String>? = null): ApiResult<DiaryEntry> {
        return try {
            val response = apiClient.apiService.createDiaryEntry(CreateDiaryRequest(content, lessonId, tags))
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