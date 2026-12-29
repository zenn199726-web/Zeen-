package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.tts.AvatarStyle
import com.example.tts.ModelInstallStatus
import com.example.tts.VoiceCharacter
import com.example.tts.VoiceGender

@Entity(tableName = "voices")
data class VoiceEntity(
    @PrimaryKey val id: String,
    val name: String,
    val description: String,
    val gender: String,
    val avatarStyle: String,
    val customAvatarUri: String?,
    val modelFileName: String?,
    val modelSizeBytes: Long,
    val installStatus: String,
    val languageTag: String,
    val isBuiltIn: Boolean,
    val createdAtMillis: Long = System.currentTimeMillis(),
) {
    fun toDomain(): VoiceCharacter = VoiceCharacter(
        id = id,
        name = name,
        description = description,
        gender = runCatching { VoiceGender.valueOf(gender) }.getOrDefault(VoiceGender.FEMALE),
        avatarStyle = runCatching { AvatarStyle.valueOf(avatarStyle) }.getOrDefault(AvatarStyle.CUSTOM_PURPLE),
        customAvatarUri = customAvatarUri,
        modelFileName = modelFileName,
        modelSizeBytes = modelSizeBytes,
        installStatus = runCatching { ModelInstallStatus.valueOf(installStatus) }
            .getOrDefault(ModelInstallStatus.NOT_INSTALLED),
        languageTag = languageTag,
        isBuiltIn = isBuiltIn,
    )

    companion object {
        fun fromDomain(voice: VoiceCharacter): VoiceEntity = VoiceEntity(
            id = voice.id,
            name = voice.name,
            description = voice.description,
            gender = voice.gender.name,
            avatarStyle = voice.avatarStyle.name,
            customAvatarUri = voice.customAvatarUri,
            modelFileName = voice.modelFileName,
            modelSizeBytes = voice.modelSizeBytes,
            installStatus = voice.installStatus.name,
            languageTag = voice.languageTag,
            isBuiltIn = voice.isBuiltIn,
        )
    }
}

@Entity(tableName = "history")
data class HistoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val text: String,
    val voiceId: String,
    val voiceName: String,
    val speed: Float,
    val pitch: Float,
    val volume: Float,
    val status: String,
    val statusMessage: String,
    val audioFilePath: String? = null,
    val createdAtMillis: Long = System.currentTimeMillis(),
)
