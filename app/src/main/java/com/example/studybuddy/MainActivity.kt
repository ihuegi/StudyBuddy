package com.example.studybuddy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.studybuddy.data.AppDatabase
import com.example.studybuddy.ui.theme.StudyBuddyTheme
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            StudyBuddyTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // FIX 1: Point this to your Navigation Router
                    StudyBuddyApp()
                }
            }
        }
    }
}

@Composable
fun StudyBuddyApp() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "dashboard") {
        composable("dashboard") {
            DashboardScreen(onClassClick = { subject ->
                navController.navigate("detail/$subject")
            })
        }
        composable("detail/{subject}") { backStackEntry ->
            val subjectName = backStackEntry.arguments?.getString("subject") ?: "General"

            // FIX 2: Pass the onBack parameter so the user can return to the Dashboard
            SubjectDetailScreen(
                subject = subjectName,
                onBack = { navController.popBackStack() }
            )
        }
    }
}

