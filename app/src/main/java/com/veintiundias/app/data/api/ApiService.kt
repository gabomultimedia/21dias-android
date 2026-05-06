package com.veintiundias.app.data.api

import com.veintiundias.app.domain.models.*
import retrofit2.Response
import retrofit2.http.*

interface ApiService {
    // Auth
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): Response<AuthResponse>

    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<AuthResponse>

    @POST("auth/refresh")
    suspend fun refreshToken(@Body request: RefreshRequest): Response<AuthResponse>

    // Lessons
    @GET("lessons")
    suspend fun getLessons(): Response<List<Lesson>>

    @GET("lessons/{day}")
    suspend fun getLesson(@Path("day") day: Int): Response<Lesson>

    @POST("lessons/{day}/complete")
    suspend fun completeLesson(@Path("day") day: Int): Response<ProgressResponse>

    // Progress
    @GET("progress")
    suspend fun getProgress(): Response<Progress>

    @GET("progress/streak")
    suspend fun getStreak(): Response<Streak>

    @GET("progress/badges")
    suspend fun getBadges(): Response<List<Badge>>

    // Diary
    @GET("diary")
    suspend fun getDiaryEntries(): Response<List<DiaryEntry>>

    @POST("diary")
    suspend fun createDiaryEntry(@Body entry: CreateDiaryRequest): Response<DiaryEntry>

    @PUT("diary/{id}")
    suspend fun updateDiaryEntry(@Path("id") id: String, @Body entry: UpdateDiaryRequest): Response<DiaryEntry>

    @DELETE("diary/{id}")
    suspend fun deleteDiaryEntry(@Path("id") id: String): Response<Unit>

    // Wheel of Life
    @GET("wheel-of-life")
    suspend fun getWheelOfLife(): Response<WheelOfLife>

    @POST("wheel-of-life")
    suspend fun saveWheelOfLife(@Body data: WheelOfLifeRequest): Response<WheelOfLife>

    @GET("wheel-of-life/history")
    suspend fun getWheelOfLifeHistory(): Response<List<WheelOfLife>>

    // Goals
    @GET("goals")
    suspend fun getGoals(): Response<List<Goal>>

    @POST("goals")
    suspend fun createGoal(@Body goal: CreateGoalRequest): Response<Goal>

    @PUT("goals/{id}")
    suspend fun updateGoal(@Path("id") id: String, @Body goal: UpdateGoalRequest): Response<Goal>

    @DELETE("goals/{id}")
    suspend fun deleteGoal(@Path("id") id: String): Response<Unit>

    // Eisenhower
    @GET("eisenhower/tasks")
    suspend fun getEisenhowerTasks(): Response<List<EisenhowerTask>>

    @POST("eisenhower/tasks")
    suspend fun createTask(@Body task: CreateTaskRequest): Response<EisenhowerTask>

    @PUT("eisenhower/tasks/{id}")
    suspend fun updateTask(@Path("id") id: String, @Body task: UpdateTaskRequest): Response<EisenhowerTask>

    @DELETE("eisenhower/tasks/{id}")
    suspend fun deleteTask(@Path("id") id: String): Response<Unit>

    // Subscription
    @POST("subscribe")
    suspend fun subscribe(@Body request: SubscribeRequest): Response<SubscriptionResponse>

    @GET("subscription/status")
    suspend fun getSubscriptionStatus(): Response<SubscriptionStatus>

    // Referral
    @GET("referral")
    suspend fun getReferralInfo(): Response<ReferralInfo>

    @POST("referral/use/{code}")
    suspend fun useReferralCode(@Path("code") code: String): Response<ReferralUseResponse>

    @POST("referral/invite")
    suspend fun inviteFriend(): Response<ReferralInviteResponse>

    // Leaderboard
    @GET("leaderboard/{period}")
    suspend fun getLeaderboard(@Path("period") period: String): Response<LeaderboardResponse>

    @GET("leaderboard/{period}/user")
    suspend fun getUserRank(@Path("period") period: String): Response<LeaderboardUser>

    // Live Feed
    @GET("feed/live")
    suspend fun getLiveFeed(@Query("limit") limit: Int = 20): Response<LiveFeedResponse>

    @GET("feed/stats")
    suspend fun getFeedStats(): Response<FeedStats>

    // Partners
    @GET("partners")
    suspend fun getPartners(): Response<PartnersResponse>

    @POST("partners/invite")
    suspend fun invitePartner(@Body request: InvitePartnerRequest): Response<InvitePartnerResponse>

    @POST("partners/{id}/accept")
    suspend fun acceptPartner(@Path("id") id: String): Response<PartnerAcceptResponse>

    @DELETE("partners/{id}")
    suspend fun removePartner(@Path("id") id: String): Response<Unit>

    @GET("partners/activity")
    suspend fun getPartnersActivity(): Response<PartnersActivityResponse>

    // Sprints
    @GET("sprints")
    suspend fun getSprints(): Response<SprintsResponse>

    @GET("sprints/active")
    suspend fun getActiveSprint(): Response<ActiveSprintResponse>

    @POST("sprints/{id}/join")
    suspend fun joinSprint(@Path("id") id: String): Response<JoinSprintResponse>

    @GET("sprints/history")
    suspend fun getSprintHistory(): Response<SprintHistoryResponse>
}