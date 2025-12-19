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

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // This uses the theme from your ui.theme folder
            StudyBuddyTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    StudyBuddyScreen()
                }
            }
        }
    }
}

@Composable
fun StudyBuddyScreen(vm: StudyViewModel = viewModel()) {
    val context = LocalContext.current
    // Initialize Database and Manager
    val db = remember { AppDatabase.getDatabase(context) }
    val sessionManager = db.sessionManager()

    // Observe the database history
    val history by sessionManager.getAllStudyHistory().collectAsState(initial = emptyList())

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "StudyBuddy",
            fontSize = 32.sp,
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Subject Input
        OutlinedTextField(
            value = vm.currentSubject,
            onValueChange = { vm.currentSubject = it },
            label = { Text("What are you studying?") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Timer Display
        Text(
            text = vm.formatTime(),
            fontSize = 80.sp,
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.displayLarge
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Controls
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Button(
                onClick = { vm.toggleTimer(sessionManager) },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (vm.isTimerRunning) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
                )
            ) {
                Text(if (vm.isTimerRunning) "Stop & Save" else "Start Session")
            }
        }

        Divider(modifier = Modifier.padding(vertical = 32.dp))

        // History List
        Text(
            text = "Recent Sessions",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.align(Alignment.Start)
        )

        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(history) { session ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                ) { // <--- This brace opens the Card content
                    Row(
                        modifier = Modifier
                            .padding(16.dp)
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(text = session.subject, fontWeight = FontWeight.Bold)
                            Text(
                                text = java.text.SimpleDateFormat("MMM dd, yyyy", java.util.Locale.getDefault())
                                    .format(session.timestamp),
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                        Text(
                            text = "${session.durationSeconds / 60}m ${session.durationSeconds % 60}s",
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                } // <--- Closes Card
            } // <--- Closes items
        } // <--- Closes LazyColumn
    } // <--- Closes StudyBuddyScreen Column
} // <--- Closes the StudyBuddyScreen function itself
