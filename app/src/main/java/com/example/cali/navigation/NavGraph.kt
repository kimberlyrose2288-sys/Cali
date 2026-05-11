package com.example.cali.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.cali.ui.screens.*

@Composable
fun NavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "onboarding"
    ) {
        composable("onboarding") {
            OnboardingScreen(navController)
        }

        composable("signup") {
            SignUpScreen(navController)
        }

        composable("login") {
            LoginScreen(navController)
        }

        composable("forgot") {
            ForgotPasswordScreen(navController)
        }

        composable("home") {
            HomeScreen(navController)
        }

        composable("search") {
            SearchScreen(navController)
        }

        composable(
            route = "details/{courseId}",
            arguments = listOf(navArgument("courseId") { type = NavType.StringType })
        ) { backStackEntry ->
            val courseId = backStackEntry.arguments?.getString("courseId") ?: ""
            CourseDetailsScreen(navController, courseId)
        }

        composable("mycourses") {
            MyCoursesScreen(navController)
        }

        composable("profile") {
            ProfileScreen(navController)
        }


        composable("notifications") {
            NotificationsScreen(navController)
        }
    }
}
