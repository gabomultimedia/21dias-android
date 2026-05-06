package com.veintiundias.app.domain.models

data class User(
    val id: String,
    val name: String,
    val email: String,
    val isPremium: Boolean,
    val createdAt: String
)

data class Lesson(
    val id: String,
    val dayNumber: Int,
    val week: Int,
    val title: String,
    val content: String,
    val videoUrl: String? = null,
    val audioUrl: String? = null,
    val exerciseInstructions: String? = null,
    val badgeReward: String? = null,
    val xpValue: Int,
    val isPremium: Boolean = false
)

data class Progress(
    val completedDays: Int,
    val totalDays: Int,
    val currentStreak: Int,
    val xpTotal: Int,
    val percentage: Double
)

data class Streak(
    val currentStreak: Int,
    val longestStreak: Int,
    val lastActivityDate: String? = null
)

data class Badge(
    val id: String,
    val name: String,
    val description: String,
    val icon: String,
    val earnedAt: String? = null
)

data class DiaryEntry(
    val id: String,
    val lessonId: Int? = null,
    val content: String,
    val createdAt: String,
    val tags: List<String>? = null
)

data class Goal(
    val id: String,
    val title: String,
    val specific: String,
    val measurable: String,
    val achievable: String,
    val relevant: String,
    val timeBound: String,
    val exciting: String,
    val steps: List<String>,
    val status: String,
    val createdAt: String
)

data class EisenhowerTask(
    val id: String,
    val title: String,
    val quadrant: Int,
    val completed: Boolean = false,
    val dueDate: String? = null
)

data class WheelOfLife(
    val health: Int = 5,
    val relationships: Int = 5,
    val finances: Int = 5,
    val career: Int = 5,
    val personalDev: Int = 5,
    val spirituality: Int = 5
)

data class AuthResponse(
    val token: String,
    val user: User
)

data class LoginRequest(
    val email: String,
    val password: String
)

data class RegisterRequest(
    val name: String,
    val email: String,
    val password: String
)

data class ProgressResponse(
    val xpEarned: Int,
    val newBadge: Badge? = null
)

data class CreateDiaryRequest(
    val content: String,
    val lessonId: Int? = null,
    val tags: List<String>? = null
)

data class WheelOfLifeRequest(
    val health: Int,
    val relationships: Int,
    val finances: Int,
    val career: Int,
    val personalDev: Int,
    val spirituality: Int
)

data class CreateGoalRequest(
    val title: String,
    val specific: String,
    val measurable: String,
    val achievable: String,
    val relevant: String,
    val timeBound: String,
    val exciting: String,
    val steps: List<String>
)

data class CreateTaskRequest(
    val title: String,
    val quadrant: Int,
    val dueDate: String? = null
)

data class SubscribeRequest(
    val plan: String,
    val paymentMethodId: String
)

data class SubscriptionResponse(
    val success: Boolean,
    val subscriptionId: String,
    val validUntil: String
)