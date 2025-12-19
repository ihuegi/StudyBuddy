package com.example.studybuddy.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface SessionManager {
    @Insert
    suspend fun saveCompletedSession(session: StudySession)

    @Query("SELECT * FROM sessions ORDER BY timestamp DESC")
    fun getAllStudyHistory(): Flow<List<StudySession>>

    @Query("SELECT SUM(durationSeconds) FROM sessions")
    fun getTotalStudyTime(): Flow<Long?>
}