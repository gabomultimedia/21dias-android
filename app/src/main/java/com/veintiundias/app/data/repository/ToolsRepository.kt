package com.veintiundias.app.data.repository

import com.veintiundias.app.data.api.ApiClient
import com.veintiundias.app.data.api.ApiResult
import com.veintiundias.app.domain.models.*
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ToolsRepository @Inject constructor(
    private val apiClient: ApiClient
) {
    suspend fun getWheelOfLife(): ApiResult<WheelOfLife> {
        return try {
            val response = apiClient.apiService.getWheelOfLife()
            if (response.isSuccessful && response.body() != null) {
                ApiResult.Success(response.body()!!)
            } else {
                ApiResult.Error(response.message(), response.code())
            }
        } catch (e: Exception) {
            ApiResult.Error(e.message ?: "Unknown error")
        }
    }

    suspend fun saveWheelOfLife(data: WheelOfLifeRequest): ApiResult<WheelOfLife> {
        return try {
            val response = apiClient.apiService.saveWheelOfLife(data)
            if (response.isSuccessful && response.body() != null) {
                ApiResult.Success(response.body()!!)
            } else {
                ApiResult.Error(response.message(), response.code())
            }
        } catch (e: Exception) {
            ApiResult.Error(e.message ?: "Unknown error")
        }
    }

    suspend fun getGoals(): ApiResult<List<Goal>> {
        return try {
            val response = apiClient.apiService.getGoals()
            if (response.isSuccessful && response.body() != null) {
                ApiResult.Success(response.body()!!)
            } else {
                ApiResult.Error(response.message(), response.code())
            }
        } catch (e: Exception) {
            ApiResult.Error(e.message ?: "Unknown error")
        }
    }

    suspend fun createGoal(goal: CreateGoalRequest): ApiResult<Goal> {
        return try {
            val response = apiClient.apiService.createGoal(goal)
            if (response.isSuccessful && response.body() != null) {
                ApiResult.Success(response.body()!!)
            } else {
                ApiResult.Error(response.message(), response.code())
            }
        } catch (e: Exception) {
            ApiResult.Error(e.message ?: "Unknown error")
        }
    }

    suspend fun getEisenhowerTasks(): ApiResult<List<EisenhowerTask>> {
        return try {
            val response = apiClient.apiService.getEisenhowerTasks()
            if (response.isSuccessful && response.body() != null) {
                ApiResult.Success(response.body()!!)
            } else {
                ApiResult.Error(response.message(), response.code())
            }
        } catch (e: Exception) {
            ApiResult.Error(e.message ?: "Unknown error")
        }
    }

    suspend fun createTask(task: CreateTaskRequest): ApiResult<EisenhowerTask> {
        return try {
            val response = apiClient.apiService.createTask(task)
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