package com.example.studybuddy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.studybuddy.ui.theme.StudyBuddyTheme
import com.google.firebase.Firebase
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.auth

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Ensures Firebase is ready before the UI starts
        FirebaseApp.initializeApp(this)

        setContent {
            StudyBuddyTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    StudyBuddyApp()
                }
            }
        }
    }
}

@Composable
fun StudyBuddyApp() {
    val navController = rememberNavController()

    // Check if a user is already logged in to determine the starting screen
    val auth = Firebase.auth
    val currentUser = remember { auth.currentUser }
    val startDestination = if (currentUser == null) "login" else "dashboard"

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        // --- LOGIN SCREEN ---
        composable("login") {
            AuthScreen(onAuthSuccess = {
                navController.navigate("dashboard") {
                    // Prevents the user from going back to Login after logging in
                    popUpTo("login") { inclusive = true }
                }
            })
        }

        // --- DASHBOARD SCREEN ---
        composable("dashboard") {
            DashboardScreen(
                onClassClick = { subjectName ->
                    navController.navigate("detail/$subjectName")
                },
                onLogout = {
                    // When the user clicks the exit icon, go back to login
                    // and wipe the dashboard from the navigation history
                    navController.navigate("login") {
                        popUpTo("dashboard") { inclusive = true }
                    }
                }
            )
        }

        // --- SUBJECT DETAIL SCREEN ---
        composable(
            route = "detail/{subjectName}",
            arguments = listOf(
                navArgument("subjectName") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val subject = backStackEntry.arguments?.getString("subjectName") ?: ""
            SubjectDetailScreen(
                subject = subject,
                onBack = { navController.popBackStack() }
            )
        }
    }
}