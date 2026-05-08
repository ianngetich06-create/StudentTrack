package com.example.dataapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.dataapp.ui.screens.aunthentication.forgotpassword.ForgotPasswordScreen
import com.example.dataapp.ui.screens.aunthentication.login.LoginScreen
import com.example.dataapp.ui.screens.aunthentication.register.RegisterScreen
import com.example.dataapp.ui.screens.home.HomeScreen
import com.example.dataapp.ui.screens.onboarding.OnboardingScreen
import com.example.dataapp.ui.screens.splash.SplashScreen
import com.example.dataapp.ui.screens.courses.CourseListScreen

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Onboarding : Screen("onboarding")
    object Login : Screen("login")
    object Register : Screen("register?course={course}") {
        fun createRoute(course: String) = "register?course=$course"
    }
    object ForgotPassword : Screen("forgot_password")
    object Home : Screen("home")
    object Courses : Screen("courses")
}

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = Screen.Splash.route
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(
                onNavigateToHome = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                },
                onNavigateToLogin = {
                    navController.navigate(Screen.Onboarding.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.Onboarding.route) {
            OnboardingScreen(
                onFinished = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Onboarding.route) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onNavigateToRegister = {
                    navController.navigate(Screen.Register.route)
                },
                onForgotPassword = {
                    navController.navigate(Screen.ForgotPassword.route)
                },
                onApplyClick = {
                    navController.navigate(Screen.Courses.route)
                }
            )
        }
        composable(
            route = Screen.Register.route,
            arguments = listOf(navArgument("course") { 
                type = NavType.StringType
                nullable = true
                defaultValue = null
            })
        ) { backStackEntry ->
            val course = backStackEntry.arguments?.getString("course")
            RegisterScreen(
                initialCourse = course,
                onRegisterSuccess = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onBackToLogin = {
                    navController.popBackStack()
                }
            )
        }
        composable(Screen.ForgotPassword.route) {
            ForgotPasswordScreen(
                onReset = {
                    navController.popBackStack()
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }
        composable(Screen.Courses.route) {
            CourseListScreen(
                onBack = { navController.popBackStack() },
                onApply = { courseName ->
                    navController.navigate(Screen.Register.createRoute(courseName))
                }
            )
        }
        composable(Screen.Home.route) {
            HomeScreen()
        }
    }
}
