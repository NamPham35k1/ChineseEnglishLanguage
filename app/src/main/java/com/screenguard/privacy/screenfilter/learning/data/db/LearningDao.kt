package com.screenguard.privacy.screenfilter.learning.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.screenguard.privacy.screenfilter.learning.data.entity.PhraseEntity
import com.screenguard.privacy.screenfilter.learning.data.entity.QuizResultEntity
import com.screenguard.privacy.screenfilter.learning.data.entity.TopicEntity
import com.screenguard.privacy.screenfilter.learning.data.entity.VocabEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface LearningDao {

    // Topics
    @Query("SELECT COUNT(*) FROM topics")
    suspend fun getTopicCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTopics(topics: List<TopicEntity>)

    @Query("SELECT * FROM topics WHERE language = :language ORDER BY orderIndex ASC")
    fun observeTopicsByLanguage(language: String): Flow<List<TopicEntity>>

    @Query("SELECT * FROM topics WHERE id = :topicId LIMIT 1")
    suspend fun getTopicById(topicId: String): TopicEntity?

    // Vocabularies
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertVocabs(vocabs: List<VocabEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVocab(vocab: VocabEntity)

    @Query("SELECT COUNT(*) FROM vocabularies WHERE language = :language")
    fun observeTotalVocabCountByLanguage(language: String): Flow<Int>

    @Query("SELECT v.* FROM vocabularies v INNER JOIN topics t ON v.topicId = t.id WHERE v.language = :language AND t.levelCode = :levelCode ORDER BY v.id ASC")
    suspend fun getVocabsByLevel(language: String, levelCode: String): List<VocabEntity>

    @Query("SELECT * FROM vocabularies WHERE language = :language")
    fun observeVocabsByLanguage(language: String): Flow<List<VocabEntity>>

    @Query("SELECT * FROM vocabularies WHERE topicId = :topicId ORDER BY id ASC")
    fun observeVocabsByTopic(topicId: String): Flow<List<VocabEntity>>

    @Query("SELECT * FROM vocabularies WHERE topicId = :topicId ORDER BY id ASC")
    suspend fun getVocabsByTopic(topicId: String): List<VocabEntity>

    @Query("SELECT * FROM vocabularies WHERE language = :language ORDER BY id ASC")
    suspend fun getVocabsByLanguage(language: String): List<VocabEntity>

    @Query("SELECT * FROM vocabularies WHERE isBookmarked = 1 AND language = :language ORDER BY lastReviewedAt DESC, id ASC")
    fun observeBookmarkedVocabs(language: String): Flow<List<VocabEntity>>

    @Query("SELECT * FROM vocabularies WHERE isBookmarked = 1 ORDER BY lastReviewedAt DESC, id ASC")
    fun observeAllBookmarkedVocabs(): Flow<List<VocabEntity>>

    @Query("SELECT * FROM vocabularies WHERE isBookmarked = 1 AND language = :language")
    suspend fun getBookmarkedVocabs(language: String): List<VocabEntity>

    @Query("UPDATE vocabularies SET isLearned = :isLearned, reviewCount = reviewCount + 1, lastReviewedAt = :timestamp WHERE id = :vocabId")
    suspend fun updateVocabLearned(vocabId: String, isLearned: Boolean, timestamp: Long = System.currentTimeMillis())

    @Query("UPDATE vocabularies SET isBookmarked = :isBookmarked WHERE id = :vocabId")
    suspend fun updateVocabBookmark(vocabId: String, isBookmarked: Boolean)

    @Query("""
        UPDATE vocabularies
        SET isLearned = :isLearned,
            reviewCount = reviewCount + 1,
            lastReviewedAt = :timestamp,
            easeFactor = :easeFactor,
            intervalDays = :intervalDays,
            nextReviewAt = :nextReviewAt,
            srsLevel = :srsLevel
        WHERE id = :vocabId
    """)
    suspend fun updateVocabSrs(
        vocabId: String,
        isLearned: Boolean,
        easeFactor: Float,
        intervalDays: Int,
        nextReviewAt: Long,
        srsLevel: Int,
        timestamp: Long = System.currentTimeMillis()
    )

    @Query("SELECT COUNT(*) FROM vocabularies WHERE language = :language AND (nextReviewAt = 0 OR nextReviewAt <= :nowMs)")
    fun observeDueReviewCount(language: String, nowMs: Long = System.currentTimeMillis()): Flow<Int>

    @Query("SELECT * FROM vocabularies WHERE language = :language AND (nextReviewAt = 0 OR nextReviewAt <= :nowMs) ORDER BY CASE WHEN nextReviewAt > 0 THEN 0 ELSE 1 END, nextReviewAt ASC, id ASC LIMIT :limit")
    suspend fun getDueReviewVocabs(language: String, nowMs: Long = System.currentTimeMillis(), limit: Int = 12): List<VocabEntity>

    @Query("SELECT COUNT(*) FROM vocabularies WHERE language = :language AND isLearned = 1")
    fun observeLearnedCountByLanguage(language: String): Flow<Int>

    @Query("SELECT COUNT(*) FROM vocabularies WHERE isLearned = 1")
    fun observeTotalLearnedCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM vocabularies")
    fun observeTotalVocabCount(): Flow<Int>

    @Query("UPDATE vocabularies SET isLearned = 0, isBookmarked = 0, reviewCount = 0, lastReviewedAt = 0, easeFactor = 2.5, intervalDays = 0, nextReviewAt = 0, srsLevel = 0")
    suspend fun resetAllVocabProgress()

    // Phrases
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertPhrases(phrases: List<PhraseEntity>)

    @Query("SELECT * FROM phrases WHERE language = :language ORDER BY id ASC")
    fun observePhrasesByLanguage(language: String): Flow<List<PhraseEntity>>

    @Query("UPDATE phrases SET isBookmarked = :isBookmarked WHERE id = :phraseId")
    suspend fun updatePhraseBookmark(phraseId: String, isBookmarked: Boolean)

    @Query("UPDATE phrases SET isBookmarked = 0")
    suspend fun resetAllPhraseBookmarks()

    // Quiz results
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuizResult(result: QuizResultEntity)

    @Query("SELECT * FROM quiz_results ORDER BY timestamp DESC")
    fun observeAllQuizResults(): Flow<List<QuizResultEntity>>

    @Query("DELETE FROM quiz_results")
    suspend fun clearQuizResults()
}
