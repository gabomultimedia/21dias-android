package com.veintiundias.app.data.api

import com.veintiundias.app.domain.models.*
import retrofit2.Response
import retrofit2.http.*

interface ApiService {
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): Response<AuthResponse>

    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<AuthResponse>

    @GET("lessons")
    suspend fun getLessons(): Response<List<Lesson>>

    @GET("lessons/{day}")
    suspend fun getLesson(@Path("day") day: Int): Response<Lesson>

    @POST("lessons/{day}/complete")
    suspend fun completeLesson(@Path("day") day: Int): Response<ProgressResponse>

    @GET("progress")
    suspend fun getProgress(): Response<Progress>

    @GET("progress/streak")
    suspend fun getStreak(): Response<Streak>

    @GET("progress/badges")
    suspend fun getBadges(): Response<List<Badge>>

    @GET("diary")
    suspend fun getDiaryEntries(): Response<List<DiaryEntry>>

    @POST("diary")
    suspend fun createDiaryEntry(@Body entry: CreateDiaryRequest): Response<DiaryEntry>

    @GET("wheel-of-life")
    suspend fun getWheelOfLife(): Response<WheelOfLife>

    @POST("wheel-of-life")
    suspend fun saveWheelOfLife(@Body data: WheelOfLifeRequest): Response<WheelOfLife>

    @GET("goals")
    suspend fun getGoals(): Response<List<Goal>>

    @POST("goals")
    suspend fun createGoal(@Body goal: CreateGoalRequest): Response<Goal>

    @GET("eisenhower/tasks")
    suspend fun getEisenhowerTasks(): Response<List<EisenhowerTask>>

    @POST("eisenhower/tasks")
    suspend fun createTask(@Body task: CreateTaskRequest): Response<EisenhowerTask>

    @POST("subscribe")
    suspend fun subscribe(@Body request: SubscribeRequest): Response<SubscriptionResponse>
}