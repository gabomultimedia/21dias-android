package com.veintiundias.app.ui.navigation

sealed class Screen(val route: String) {
    data object Login : Screen("login")
    data object Register : Screen("register")
    data object Dashboard : Screen("dashboard")
    data object Lesson : Screen("lesson/{day}") {
        fun createRoute(day: Int) = "lesson/$day"
    }
    data object Progress : Screen("progress")
    data object WheelOfLife : Screen("wheel_of_life")
    data object Eisenhower : Screen("eisenhower")
    data object SmarterGoal : Screen("smarter_goal")
    data object Diary : Screen("diary")
    data object Profile : Screen("profile")
    data object Subscribe : Screen("subscribe")
}