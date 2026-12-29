package com.example.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [VoiceEntity::class, HistoryEntity::class],
    version = 1,
    exportSchema = false,
)
abstract class ZNVoiceDatabase : RoomDatabase() {
    abstract fun voiceDao(): VoiceDao
    abstract fun historyDao(): HistoryDao

    companion object {
        @Volatile
        private var instance: ZNVoiceDatabase? = null

        fun getInstance(context: Context): ZNVoiceDatabase {
            return instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    ZNVoiceDatabase::class.java,
                    "zn_voice_studio.db",
                ).build().also { instance = it }
            }
        }
    }
}
