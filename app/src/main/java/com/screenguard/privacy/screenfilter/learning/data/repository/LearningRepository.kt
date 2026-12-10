package com.screenguard.privacy.screenfilter.learning.data.repository

import com.screenguard.privacy.screenfilter.learning.data.db.LearningDao
import com.screenguard.privacy.screenfilter.learning.data.entity.PhraseEntity
import com.screenguard.privacy.screenfilter.learning.data.entity.QuizResultEntity
import com.screenguard.privacy.screenfilter.learning.data.entity.TopicEntity
import com.screenguard.privacy.screenfilter.learning.data.entity.TopicWithProgress
import com.screenguard.privacy.screenfilter.learning.data.entity.VocabEntity
import com.screenguard.privacy.screenfilter.learning.data.seed.LearningSeedData
import com.screenguard.privacy.screenfilter.learning.srs.SrsEngine
import com.screenguard.privacy.screenfilter.learning.srs.SrsRating
import com.screenguard.privacy.screenfilter.learning.srs.SrsUpdateResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LearningRepository @Inject constructor(
    private val dao: LearningDao,
    private val preferences: LearningPreferences
) {
    private val seedMutex = Mutex()
    private var seeded = false

    val userStats: StateFlow<UserLearningStats> = preferences.stats

    suspend fun ensureSeeded() = withContext(Dispatchers.IO) {
        if (seeded) return@withContext
        seedMutex.withLock {
            if (seeded) return@withLock
            dao.insertTopics(LearningSeedData.topics())
            dao.insertVocabs(LearningSeedData.vocabularies())
            dao.insertPhrases(LearningSeedData.phrases())
            seeded = true
        }
    }

    fun observeTopicsWithProgress(language: String): Flow<List<TopicWithProgress>> {
        return combine(
            dao.observeTopicsByLanguage(language),
            dao.observeVocabsByLanguage(language)
        ) { topics, vocabs ->
            val vocabsByTopic = vocabs.groupBy { it.topicId }
            topics.map { topic ->
                val list = vocabsByTopic[topic.id].orEmpty()
                TopicWithProgress(
                    topic = topic,
                    totalWords = list.size,
                    learnedWords = list.count { it.isLearned }
                )
            }
        }
    }

    suspend fun getTopicById(topicId: String): TopicEntity? = withContext(Dispatchers.IO) {
        ensureSeeded()
        dao.getTopicById(topicId)
    }

    fun observeVocabsByTopic(topicId: String): Flow<List<VocabEntity>> =
        dao.observeVocabsByTopic(topicId)

    suspend fun getVocabsByTopic(topicId: String): List<VocabEntity> = withContext(Dispatchers.IO) {
        ensureSeeded()
        dao.getVocabsByTopic(topicId)
    }

    suspend fun getVocabsByLanguage(language: String): List<VocabEntity> = withContext(Dispatchers.IO) {
        ensureSeeded()
        dao.getVocabsByLanguage(language)
    }

    suspend fun getVocabsByLevel(language: String, levelCode: String): List<VocabEntity> = withContext(Dispatchers.IO) {
        ensureSeeded()
        if (levelCode == "ALL" || levelCode.isBlank()) {
            dao.getVocabsByLanguage(language)
        } else {
            dao.getVocabsByLevel(language, levelCode)
        }
    }

    fun observeBookmarkedVocabs(language: String): Flow<List<VocabEntity>> =
        dao.observeBookmarkedVocabs(language)

    fun observeAllBookmarkedVocabs(): Flow<List<VocabEntity>> =
        dao.observeAllBookmarkedVocabs()

    suspend fun getBookmarkedVocabs(language: String): List<VocabEntity> = withContext(Dispatchers.IO) {
        ensureSeeded()
        dao.getBookmarkedVocabs(language)
    }

    suspend fun setVocabLearned(vocabId: String, isLearned: Boolean) = withContext(Dispatchers.IO) {
        dao.updateVocabLearned(vocabId, isLearned)
        if (isLearned) {
            preferences.recordLearningActivity(xpGain = 10, wordsLearnedDelta = 1)
        }
    }

    suspend fun toggleVocabBookmark(vocabId: String, isBookmarked: Boolean) = withContext(Dispatchers.IO) {
        dao.updateVocabBookmark(vocabId, isBookmarked)
    }

    suspend fun reviewVocabWithSrs(vocab: VocabEntity, rating: SrsRating): SrsUpdateResult =
        withContext(Dispatchers.IO) {
            val result = SrsEngine.calculateNext(vocab, rating)
            dao.updateVocabSrs(
                vocabId = vocab.id,
                isLearned = result.isLearned,
                easeFactor = result.easeFactor,
                intervalDays = result.intervalDays,
                nextReviewAt = result.nextReviewAt,
                srsLevel = result.srsLevel
            )
            val xp = when (rating) {
                SrsRating.AGAIN -> 2
                SrsRating.HARD -> 8
                SrsRating.GOOD -> 12
                SrsRating.EASY -> 15
            }
            preferences.recordLearningActivity(
                xpGain = xp,
                wordsLearnedDelta = if (result.isLearned && !vocab.isLearned) 1 else 0
            )
            result
        }

    fun observeDueReviewCount(language: String): Flow<Int> =
        dao.observeDueReviewCount(language, System.currentTimeMillis())

    suspend fun getDueReviewVocabs(language: String, limit: Int = 12): List<VocabEntity> =
        withContext(Dispatchers.IO) {
            ensureSeeded()
            dao.getDueReviewVocabs(language, System.currentTimeMillis(), limit)
        }

    suspend fun saveCustomVocab(vocab: VocabEntity) = withContext(Dispatchers.IO) {
        ensureSeeded()
        dao.insertVocab(vocab)
        preferences.recordLearningActivity(xpGain = 10, wordsLearnedDelta = 1)
    }

    fun observePhrases(language: String): Flow<List<PhraseEntity>> =
        dao.observePhrasesByLanguage(language)

    suspend fun togglePhraseBookmark(phraseId: String, isBookmarked: Boolean) = withContext(Dispatchers.IO) {
        dao.updatePhraseBookmark(phraseId, isBookmarked)
    }

    suspend fun saveQuizResult(language: String, topicId: String, score: Int, totalQuestions: Int) =
        withContext(Dispatchers.IO) {
            val xp = score * 15
            dao.insertQuizResult(
                QuizResultEntity(
                    language = language,
                    topicId = topicId,
                    score = score,
                    totalQuestions = totalQuestions,
                    xpEarned = xp
                )
            )
            preferences.recordLearningActivity(xpGain = xp, wordsLearnedDelta = 0)
        }

    fun observeQuizResults(): Flow<List<QuizResultEntity>> = dao.observeAllQuizResults()

    fun observeLearnedCount(language: String): Flow<Int> = dao.observeLearnedCountByLanguage(language)

    fun observeTotalLearnedCount(): Flow<Int> = dao.observeTotalLearnedCount()

    fun observeTotalVocabCount(): Flow<Int> = dao.observeTotalVocabCount()

    fun observeTotalVocabCountByLanguage(language: String): Flow<Int> =
        dao.observeTotalVocabCountByLanguage(language)

    fun setSelectedLanguage(language: String) = preferences.setSelectedLanguage(language)

    fun setSelectedLevel(language: String, levelCode: String) =
        preferences.setSelectedLevel(language, levelCode)

    fun setDailyGoal(goal: Int) = preferences.setDailyGoal(goal)

    fun setTtsSlowMode(slow: Boolean) = preferences.setTtsSlowMode(slow)

    suspend fun resetAllProgress() = withContext(Dispatchers.IO) {
        dao.resetAllVocabProgress()
        dao.resetAllPhraseBookmarks()
        dao.clearQuizResults()
        preferences.resetProgress()
    }
}
