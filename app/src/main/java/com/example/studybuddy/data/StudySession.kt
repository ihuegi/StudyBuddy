package com.example.studybuddy.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "sessions")
data class StudySession(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val subject: String,
    val durationSeconds: Long,
    val timestamp: Long = System.currentTimeMillis()
)