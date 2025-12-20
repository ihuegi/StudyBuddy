package com.example.studybuddy

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.studybuddy.data.SessionManager
import com.example.studybuddy.data.StudySession
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import com.example.studybuddy.data.Assignment

class StudyViewModel : ViewModel() {
    // Timer State
    var secondsElapsed by mutableLongStateOf(0L)
    var isTimerRunning by mutableStateOf(false)
    var currentSubject by mutableStateOf("General Study")

    private var timerJob: Job? = null

    var assignmentText by mutableStateOf("")

    fun toggleTimer(sessionManager: SessionManager) {
        if (isTimerRunning) {
            // Stopping the timer: Save the session!
            saveSession(sessionManager)
            isTimerRunning = false
            timerJob?.cancel()
        } else {
            // Starting the timer
            isTimerRunning = true
            timerJob = viewModelScope.launch {
                while (true) {
                    delay(1000)
                    secondsElapsed++
                }
            }
        }
    }

    private fun saveSession(sessionManager: SessionManager) {
        if (secondsElapsed > 0) {
            val newSession = StudySession(
                subject = currentSubject,
                durationSeconds = secondsElapsed
            )
            viewModelScope.launch {
                sessionManager.saveCompletedSession(newSession)
                secondsElapsed = 0 // Reset timer after saving
            }
        }
    }

    fun formatTime(): String {
        val minutes = secondsElapsed / 60
        val seconds = secondsElapsed % 60
        return "%02d:%02d".format(minutes, seconds)
    }

    fun addAssignment(manager: SessionManager, subject: String) {
        if (assignmentText.isNotBlank()) {
            val newAssignment = Assignment(
                subjectName = subject,
                taskName = assignmentText
            )
            viewModelScope.launch {
                manager.addAssignment(newAssignment)
                assignmentText = "" // Clear input
            }
        }
    }

    fun toggleAssignment(manager: SessionManager, assignment: Assignment) {
        viewModelScope.launch {
            manager.toggleAssignmentStatus(assignment.id, !assignment.isCompleted)
        }
    }
}