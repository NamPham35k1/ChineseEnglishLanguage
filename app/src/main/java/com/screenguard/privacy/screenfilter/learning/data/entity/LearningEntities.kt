package com.screenguard.privacy.screenfilter.learning.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "topics")
data class TopicEntity(
    @PrimaryKey val id: String,
    val language: String, // "EN" or "ZH"
    val titleVi: String,
    val subtitle: String,
    val emoji: String,
    val level: String,      // Display label e.g. "A1 • Cơ bản", "HSK 2"
    val levelCode: String,  // Filter code: "A1", "A2", "B1", "HSK1", "HSK2", "HSK3"
    val colorHex: String,
    val orderIndex: Int
)

@Entity(tableName = "vocabularies")
data class VocabEntity(
    @PrimaryKey val id: String,
    val topicId: String,
    val language: String, // "EN" or "ZH"
    val word: String,
    val phonetic: String, // IPA for EN, Pinyin for ZH
    val hanViet: String = "", // Only for ZH
    val meaningVi: String,
    val exampleTarget: String,
    val examplePhonetic: String = "",
    val exampleVi: String,
    val isLearned: Boolean = false,
    val isBookmarked: Boolean = false,
    val reviewCount: Int = 0,
    val lastReviewedAt: Long = 0L,
    // Smart SRS (SM-2) fields
    val easeFactor: Float = 2.5f,
    val intervalDays: Int = 0,
    val nextReviewAt: Long = 0L,
    val srsLevel: Int = 0
)

@Entity(tableName = "phrases")
data class PhraseEntity(
    @PrimaryKey val id: String,
    val language: String, // "EN" or "ZH"
    val category: String,
    val textTarget: String,
    val phonetic: String,
    val hanViet: String = "",
    val meaningVi: String,
    val contextNote: String = "",
    val isBookmarked: Boolean = false
)

@Entity(tableName = "quiz_results")
data class QuizResultEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val language: String,
    val topicId: String,
    val score: Int,
    val totalQuestions: Int,
    val xpEarned: Int,
    val timestamp: Long = System.currentTimeMillis()
)

data class TopicWithProgress(
    val topic: TopicEntity,
    val totalWords: Int,
    val learnedWords: Int
) {
    val progressPercent: Int
        get() = if (totalWords == 0) 0 else (learnedWords * 100) / totalWords
}
