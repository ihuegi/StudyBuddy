package com.example.studybuddy.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "assignments")
data class Assignment(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val subjectName: String,
    val taskName: String,
    val isCompleted: Boolean = false
)