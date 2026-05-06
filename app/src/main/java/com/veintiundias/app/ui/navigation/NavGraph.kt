package com.veintiundias.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.veintiundias.app.ui.auth.AuthViewModel
import com.veintiundias.app.ui.auth.LoginScreen
import com.veintiundias.app.ui.auth.RegisterScreen
import com.veintiundias.app.ui.dashboard.DashboardScreen
import com.veintiundias.app.ui.diary.DiaryScreen
import com.veintiundias.app.ui.lessons.LessonScreen
import com.veintiundias.app.ui.profile.ProfileScreen
import com.veintiundias.app.ui.progress.ProgressScreen
import com.veintiundias.app.ui.tools.EisenhowerScreen
import com.veintiundias.app.ui.tools.SmarterGoalScreen
import com.veintiundias.app.ui.tools.WheelOfLifeScreen

@Composable
fun NavGraph(
    navController: NavHostController = rememberNavController(),
    authViewModel: AuthViewModel = hiltViewModel()
) {
    val isLoggedIn by authViewModel.isLoggedIn.collectAsState()

    val startDestination = if (isLoggedIn) Screen.Dashboard.route else Screen.Login.route

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Screen.Dashboard.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onNavigateToRegister = {
                    navController.navigate(Screen.Register.route)
                }
            )
        }

        composable(Screen.Register.route) {
            RegisterScreen(
                onRegisterSuccess = {
                    navController.navigate(Screen.Dashboard.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onNavigateToLogin = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.Dashboard.route) {
            DashboardScreen(
                onNavigateToLesson = { day ->
                    navController.navigate(Screen.Lesson.createRoute(day))
                },
                onNavigateToProgress = {
                    navController.navigate(Screen.Progress.route)
                },
                onNavigateToWheelOfLife = {
                    navController.navigate(Screen.WheelOfLife.route)
                },
                onNavigateToDiary = {
                    navController.navigate(Screen.Diary.route)
                },
                onNavigateToGoals = {
                    navController.navigate(Screen.SmarterGoal.route)
                },
                onNavigateToProfile = {
                    navController.navigate(Screen.Profile.route)
                },
                onLogout = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }

        composable(
            route = Screen.Lesson.route,
            arguments = listOf(navArgument("day") { type = NavType.IntType })
        ) { backStackEntry ->
            val day = backStackEntry.arguments?.getInt("day") ?: 1
            LessonScreen(
                day = day,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToNextLesson = { nextDay ->
                    navController.navigate(Screen.Lesson.createRoute(nextDay)) {
                        popUpTo(Screen.Dashboard.route)
                    }
                }
            )
        }

        composable(Screen.Progress.route) {
            ProgressScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.WheelOfLife.route) {
            WheelOfLifeScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Eisenhower.route) {
            EisenhowerScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.SmarterGoal.route) {
            SmarterGoalScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Diary.route) {
            DiaryScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Profile.route) {
            ProfileScreen(
                onNavigateBack = { navController.popBackStack() },
                onLogout = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
    }
}