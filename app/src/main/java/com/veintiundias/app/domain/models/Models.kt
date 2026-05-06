package com.veintiundias.app.domain.models

// MARK: - User
data class User(
    val id: String,
    val name: String,
    val email: String,
    val isPremium: Boolean,
    val createdAt: String
)

// MARK: - Lesson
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

// MARK: - Progress
data class Progress(
    val completedDays: Int,
    val totalDays: Int,
    val currentStreak: Int,
    val xpTotal: Int,
    val percentage: Double
)

// MARK: - Streak (with shields)
data class Streak(
    val currentStreak: Int,
    val longestStreak: Int,
    val lastActivityDate: String? = null,
    val streakShields: Int = 0,
    val streakFreezesUsed: Int = 0
)

// MARK: - Badge
data class Badge(
    val id: String,
    val name: String,
    val description: String,
    val icon: String,
    val earnedAt: String? = null,
    val isUnlocked: Boolean = false
)

// MARK: - Diary
data class DiaryEntry(
    val id: String,
    val lessonId: Int? = null,
    val content: String,
    val createdAt: String,
    val tags: List<String>? = null
)

// MARK: - Goal (SMARTER)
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

// MARK: - Eisenhower
data class EisenhowerTask(
    val id: String,
    val title: String,
    val quadrant: Int,
    val completed: Boolean = false,
    val dueDate: String? = null
)

// MARK: - Wheel of Life
data class WheelOfLife(
    val health: Int = 5,
    val relationships: Int = 5,
    val finances: Int = 5,
    val career: Int = 5,
    val personalDev: Int = 5,
    val spirituality: Int = 5
)

// MARK: - Leaderboard
data class LeaderboardUser(
    val id: String,
    val displayName: String,
    val xp: Int,
    val streak: Int,
    val rank: Int,
    val level: Int
)

data class LeaderboardResponse(
    val leaderboard: List<LeaderboardUser>,
    val userRank: Int,
    val period: String
)

// MARK: - Referral
data class ReferralInfo(
    val referralCode: String,
    val totalReferrals: Int,
    val activeReferrals: Int,
    val rewardsEarned: Int
)

data class ReferralUseResponse(
    val success: Boolean,
    val message: String,
    val xpBonus: Int
)

data class ReferralInviteResponse(
    val inviteLink: String,
    val referralCode: String,
    val message: String
)

// MARK: - Live Feed
data class LiveFeedItem(
    val id: String,
    val dayCompleted: Int,
    val streak: Int,
    val timeAgo: String,
    val isAnonymous: Boolean
)

data class LiveFeedResponse(
    val items: List<LiveFeedItem>,
    val todayCount: Int,
    val weekStats: List<WeekStat>
)

data class WeekStat(
    val dayCompleted: Int,
    val completions: Int
)

data class FeedStats(
    val newUsers30Days: Int,
    val totalUsers: Int,
    val completionsToday: Int,
    val avgStreak: Int,
    val totalStreakDays: Int
)

// MARK: - Partners / Accountability
data class AccountabilityPartner(
    val id: String,
    val partnerId: String,
    val partnerName: String,
    val partnerStreak: Int,
    val partnerActiveToday: Boolean,
    val status: String,
    val createdAt: String
)

data class PartnersResponse(
    val partners: List<AccountabilityPartner>
)

data class InvitePartnerRequest(
    val phone: String
)

data class InvitePartnerResponse(
    val success: Boolean,
    val message: String
)

data class PartnerAcceptResponse(
    val success: Boolean,
    val message: String
)

data class PartnersActivityResponse(
    val activity: List<PartnerActivity>
)

data class PartnerActivity(
    val id: String,
    val name: String,
    val streak: Int,
    val lastActivity: String?,
    val status: String // "active", "away", "inactive"
)

// MARK: - Sprints
data class SprintChallenge(
    val id: String,
    val title: String,
    val description: String,
    val startDate: String,
    val endDate: String,
    val xpReward: Int,
    val participants: Int,
    val userJoined: Boolean = false
)

data class SprintsResponse(
    val sprints: List<SprintChallenge>
)

data class ActiveSprintResponse(
    val sprint: SprintChallenge?,
    val userJoined: Boolean,
    val userRank: Int?,
    val userXp: Int
)

data class JoinSprintResponse(
    val success: Boolean,
    val message: String
)

data class SprintHistoryItem(
    val challengeId: String,
    val rank: Int,
    val xpEarned: Int,
    val completedAt: String,
    val title: String,
    val totalReward: Int
)

data class SprintHistoryResponse(
    val history: List<SprintHistoryItem>
)

// MARK: - Auth Requests
data class LoginRequest(
    val email: String,
    val password: String
)

data class RegisterRequest(
    val name: String,
    val email: String,
    val password: String
)

data class RefreshRequest(
    val refreshToken: String
)

data class AuthResponse(
    val token: String,
    val user: User
)

// MARK: - Progress Responses
data class ProgressResponse(
    val xpEarned: Int,
    val newBadge: Badge? = null
)

// MARK: - Diary Requests
data class CreateDiaryRequest(
    val content: String,
    val lessonId: Int? = null,
    val tags: List<String>? = null
)

data class UpdateDiaryRequest(
    val content: String,
    val tags: List<String>? = null
)

// MARK: - Wheel of Life Request
data class WheelOfLifeRequest(
    val health: Int,
    val relationships: Int,
    val finances: Int,
    val career: Int,
    val personalDev: Int,
    val spirituality: Int
)

// MARK: - Goal Requests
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

data class UpdateGoalRequest(
    val title: String? = null,
    val status: String? = null,
    val steps: List<String>? = null
)

// MARK: - Eisenhower Task Requests
data class CreateTaskRequest(
    val title: String,
    val quadrant: Int,
    val dueDate: String? = null
)

data class UpdateTaskRequest(
    val title: String? = null,
    val completed: Boolean? = null,
    val quadrant: Int? = null
)

// MARK: - Subscription
data class SubscribeRequest(
    val plan: String,
    val paymentMethodId: String
)

data class SubscriptionResponse(
    val success: Boolean,
    val subscriptionId: String,
    val validUntil: String
)

data class SubscriptionStatus(
    val isActive: Boolean,
    val plan: String,
    val validUntil: String?
)