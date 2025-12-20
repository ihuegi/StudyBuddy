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

        // Manual initialization to prevent crashes on start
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

    // Check if a user is already logged in
    val auth = Firebase.auth
    val currentUser = remember { auth.currentUser }

    // Start at login if no user is found, otherwise go to dashboard
    val startDestination = if (currentUser == null) "login" else "dashboard"

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        // --- LOGIN & SIGNUP ---
        composable("login") {
            AuthScreen(onAuthSuccess = {
                navController.navigate("dashboard") {
                    popUpTo("login") { inclusive = true }
                }
            })
        }

        // --- MAIN DASHBOARD ---
        composable("dashboard") {
            DashboardScreen(onClassClick = { subjectName ->
                navController.navigate("detail/$subjectName")
            })
        }

        // --- SUBJECT DETAIL ---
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