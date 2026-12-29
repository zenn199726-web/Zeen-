package com.example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface VoiceDao {
    @Query("SELECT * FROM voices ORDER BY isBuiltIn DESC, createdAtMillis ASC")
    fun observeAllVoices(): Flow<List<VoiceEntity>>

    @Query("SELECT COUNT(*) FROM voices")
    suspend fun countVoices(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVoice(voice: VoiceEntity)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertVoicesIgnoreExisting(voices: List<VoiceEntity>)

    @Query("DELETE FROM voices WHERE id = :id AND isBuiltIn = 0")
    suspend fun deleteCustomVoice(id: String)
}

@Dao
interface HistoryDao {
    @Query("SELECT * FROM history ORDER BY createdAtMillis DESC")
    fun observeAllHistory(): Flow<List<HistoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHistory(item: HistoryEntity)

    @Query("DELETE FROM history WHERE id = :id")
    suspend fun deleteHistoryById(id: Long)

    @Query("DELETE FROM history")
    suspend fun clearAllHistory()
}
