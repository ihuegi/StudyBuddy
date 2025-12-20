package com.example.studybuddy.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "assignments")
data class Assignment(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val subjectName: String, // Links the assignment to the class
    val taskName: String,
    val isCompleted: Boolean = false
)