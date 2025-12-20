package com.example.studybuddy.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface SessionManager {
    // --- Timer/Session Functions ---
    @Insert
    suspend fun saveCompletedSession(session: StudySession)

    @Query("SELECT * FROM sessions ORDER BY timestamp DESC")
    fun getAllStudyHistory(): Flow<List<StudySession>>

    // --- NEW: Assignment Functions ---
    @Insert
    suspend fun addAssignment(assignment: Assignment)

    @Query("SELECT * FROM assignments WHERE subjectName = :subject")
    fun getAssignmentsForSubject(subject: String): Flow<List<Assignment>>

    @Query("UPDATE assignments SET isCompleted = :completed WHERE id = :id")
    suspend fun toggleAssignmentStatus(id: Int, completed: Boolean)

    @Query("DELETE FROM assignments WHERE id = :id")
    suspend fun deleteAssignment(id: Int)

    @Query("SELECT SUM(durationSeconds) FROM sessions WHERE subject = :subjectName")
    fun getTimeForSubject(subjectName: String): Flow<Long?>

    @Query("SELECT * FROM sessions WHERE subject = :subjectName ORDER BY timestamp DESC")
    fun getSessionsBySubject(subjectName: String): Flow<List<StudySession>>
}