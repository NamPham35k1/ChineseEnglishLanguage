package com.screenguard.privacy.screenfilter.learning.data.repository

import android.content.Context
import androidx.core.content.edit
import com.screenguard.privacy.screenfilter.learning.data.seed.LearningSeedData
import com.screenguard.privacy.screenfilter.learning.widget.StudyReminderWidgetProvider
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import javax.inject.Inject
import javax.inject.Singleton

data class UserLearningStats(
    val selectedLanguage: String = LearningSeedData.LANG_EN,
    val selectedLevelEn: String = "ALL", // "ALL", "A1", "A2", "B1"
    val selectedLevelZh: String = "ALL", // "ALL", "HSK1", "HSK2", "HSK3"
    val totalXp: Int = 0,
    val streakDays: Int = 1,
    val dailyGoal: Int = 10,
    val todayLearnedCount: Int = 0,
    val ttsSlowMode: Boolean = false
) {
    fun currentSelectedLevel(): String =
        if (selectedLanguage == LearningSeedData.LANG_ZH) selectedLevelZh else selectedLevelEn
}

@Singleton
class LearningPreferences @Inject constructor(
    @ApplicationContext private val appContext: Context
) {
    private val prefs = appContext.getSharedPreferences("viet_lingua_prefs", Context.MODE_PRIVATE)

    companion object {
        private const val KEY_SELECTED_LANG = "selected_language"
        private const val KEY_SELECTED_LEVEL_EN = "selected_level_en"
        private const val KEY_SELECTED_LEVEL_ZH = "selected_level_zh"
        private const val KEY_TOTAL_XP = "total_xp"
        private const val KEY_STREAK_DAYS = "streak_days"
        private const val KEY_LAST_STUDY_DATE = "last_study_date"
        private const val KEY_DAILY_GOAL = "daily_goal"
        private const val KEY_TODAY_LEARNED = "today_learned"
        private const val KEY_TODAY_DATE = "today_date"
        private const val KEY_TTS_SLOW = "tts_slow"
    }

    private val _stats = MutableStateFlow(loadStats())
    val stats: StateFlow<UserLearningStats> = _stats.asStateFlow()

    private fun todayString(): String {
        return SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
    }

    private fun yesterdayString(): String {
        val cal = Calendar.getInstance()
        cal.add(Calendar.DAY_OF_YEAR, -1)
        return SimpleDateFormat("yyyy-MM-dd", Locale.US).format(cal.time)
    }

    private fun loadStats(): UserLearningStats {
        val today = todayString()
        val savedTodayDate = prefs.getString(KEY_TODAY_DATE, "")
        val todayLearned = if (savedTodayDate == today) {
            prefs.getInt(KEY_TODAY_LEARNED, 0)
        } else {
            0
        }
        val lastStudy = prefs.getString(KEY_LAST_STUDY_DATE, "") ?: ""
        val storedStreak = prefs.getInt(KEY_STREAK_DAYS, 1)
        val currentStreak = when (lastStudy) {
            "", today, yesterdayString() -> storedStreak.coerceAtLeast(1)
            else -> 1
        }
        return UserLearningStats(
            selectedLanguage = prefs.getString(KEY_SELECTED_LANG, LearningSeedData.LANG_EN) ?: LearningSeedData.LANG_EN,
            selectedLevelEn = prefs.getString(KEY_SELECTED_LEVEL_EN, "ALL") ?: "ALL",
            selectedLevelZh = prefs.getString(KEY_SELECTED_LEVEL_ZH, "ALL") ?: "ALL",
            totalXp = prefs.getInt(KEY_TOTAL_XP, 0),
            streakDays = currentStreak,
            dailyGoal = prefs.getInt(KEY_DAILY_GOAL, 10),
            todayLearnedCount = todayLearned,
            ttsSlowMode = prefs.getBoolean(KEY_TTS_SLOW, false)
        )
    }

    fun setSelectedLanguage(language: String) {
        prefs.edit { putString(KEY_SELECTED_LANG, language) }
        _stats.value = loadStats()
    }

    fun setSelectedLevel(language: String, levelCode: String) {
        val key = if (language == LearningSeedData.LANG_ZH) KEY_SELECTED_LEVEL_ZH else KEY_SELECTED_LEVEL_EN
        prefs.edit { putString(key, levelCode) }
        _stats.value = loadStats()
    }

    fun setDailyGoal(goal: Int) {
        prefs.edit { putInt(KEY_DAILY_GOAL, goal) }
        _stats.value = loadStats()
    }

    fun setTtsSlowMode(slow: Boolean) {
        prefs.edit { putBoolean(KEY_TTS_SLOW, slow) }
        _stats.value = loadStats()
    }

    fun recordLearningActivity(xpGain: Int, wordsLearnedDelta: Int = 0) {
        val today = todayString()
        val yesterday = yesterdayString()
        val lastStudy = prefs.getString(KEY_LAST_STUDY_DATE, "") ?: ""
        var streak = prefs.getInt(KEY_STREAK_DAYS, 0)
        if (lastStudy != today) {
            streak = if (lastStudy == yesterday) streak + 1 else 1
        }
        val savedTodayDate = prefs.getString(KEY_TODAY_DATE, "")
        val currentTodayLearned = if (savedTodayDate == today) prefs.getInt(KEY_TODAY_LEARNED, 0) else 0
        val newTodayLearned = (currentTodayLearned + wordsLearnedDelta).coerceAtLeast(0)
        val newXp = prefs.getInt(KEY_TOTAL_XP, 0) + xpGain

        prefs.edit {
            putInt(KEY_TOTAL_XP, newXp)
            putInt(KEY_STREAK_DAYS, streak)
            putString(KEY_LAST_STUDY_DATE, today)
            putString(KEY_TODAY_DATE, today)
            putInt(KEY_TODAY_LEARNED, newTodayLearned)
        }
        _stats.value = loadStats()
        StudyReminderWidgetProvider.updateAllWidgets(appContext)
    }

    fun resetProgress() {
        val currentLang = _stats.value.selectedLanguage
        val currentGoal = _stats.value.dailyGoal
        val currentSlow = _stats.value.ttsSlowMode
        prefs.edit {
            clear()
            putString(KEY_SELECTED_LANG, currentLang)
            putInt(KEY_DAILY_GOAL, currentGoal)
            putBoolean(KEY_TTS_SLOW, currentSlow)
            putInt(KEY_STREAK_DAYS, 1)
        }
        _stats.value = loadStats()
    }
}
