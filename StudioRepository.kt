package com.example.data

import com.example.tts.AvatarStyle
import com.example.tts.ModelInstallStatus
import com.example.tts.VoiceCharacter
import com.example.tts.VoiceGender
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class StudioRepository(
    private val voiceDao: VoiceDao,
    private val historyDao: HistoryDao,
) {
    val voices: Flow<List<VoiceCharacter>> = voiceDao.observeAllVoices()
        .map { entities -> entities.map { it.toDomain() } }

    val history: Flow<List<HistoryEntity>> = historyDao.observeAllHistory()

    suspend fun ensureSeedVoices() {
        if (voiceDao.countVoices() > 0) return
        val seed = defaultVoices().mapIndexed { index, voice ->
            VoiceEntity.fromDomain(voice).copy(createdAtMillis = 1_000L + index)
        }
        voiceDao.insertVoicesIgnoreExisting(seed)
    }

    suspend fun saveVoice(voice: VoiceCharacter) {
        voiceDao.insertVoice(VoiceEntity.fromDomain(voice))
    }

    suspend fun updateVoiceModelStatus(
        voice: VoiceCharacter,
        status: ModelInstallStatus,
        modelFileName: String? = voice.modelFileName,
        modelSizeBytes: Long = voice.modelSizeBytes,
    ) {
        voiceDao.insertVoice(
            VoiceEntity.fromDomain(
                voice.copy(
                    installStatus = status,
                    modelFileName = modelFileName,
                    modelSizeBytes = modelSizeBytes,
                ),
            ),
        )
    }

    suspend fun deleteCustomVoice(voiceId: String) {
        voiceDao.deleteCustomVoice(voiceId)
    }

    suspend fun recordHistory(item: HistoryEntity) {
        historyDao.insertHistory(item)
    }

    suspend fun deleteHistoryItem(id: Long) {
        historyDao.deleteHistoryById(id)
    }

    suspend fun clearHistory() {
        historyDao.clearAllHistory()
    }

    companion object {
        fun defaultVoices(): List<VoiceCharacter> = listOf(
            VoiceCharacter(
                id = "voice_shoon",
                name = "Shoon",
                description = "Warm, clear Myanmar female voice suited for storytelling, audiobooks, and friendly narration.",
                gender = VoiceGender.FEMALE,
                avatarStyle = AvatarStyle.SHOON,
                installStatus = ModelInstallStatus.NOT_INSTALLED,
                isBuiltIn = true,
            ),
            VoiceCharacter(
                id = "voice_thazin",
                name = "Thazin",
                description = "Polished, articulate Myanmar female voice designed for news reading, education, and studio guides.",
                gender = VoiceGender.FEMALE,
                avatarStyle = AvatarStyle.THAZIN,
                installStatus = ModelInstallStatus.NOT_INSTALLED,
                isBuiltIn = true,
            ),
            VoiceCharacter(
                id = "voice_ko_banyar",
                name = "Ko Banyar",
                description = "Deep, steady Myanmar male voice tailored for documentary narration, commentary, and drama recaps.",
                gender = VoiceGender.MALE,
                avatarStyle = AvatarStyle.KO_BANYAR,
                installStatus = ModelInstallStatus.NOT_INSTALLED,
                isBuiltIn = true,
            ),
            VoiceCharacter(
                id = "voice_htet_myat",
                name = "Htet Myat",
                description = "Crisp, energetic Myanmar male voice ideal for modern explainers, announcements, and short-form content.",
                gender = VoiceGender.MALE,
                avatarStyle = AvatarStyle.HTET_MYAT,
                installStatus = ModelInstallStatus.NOT_INSTALLED,
                isBuiltIn = true,
            ),
        )
    }
}
