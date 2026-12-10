package com.screenguard.privacy.screenfilter.learning.reminder

import android.content.Context
import androidx.core.content.edit
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale

data class ReminderConfig(
    val enabled: Boolean = false,
    val hour: Int = 20,
    val minute: Int = 0,
    val languageMode: String = MODE_BOTH // "EN", "ZH", "BOTH"
) {
    companion object {
        const val MODE_EN = "EN"
        const val MODE_ZH = "ZH"
        const val MODE_BOTH = "BOTH"
    }

    fun formattedTime(): String = String.format(Locale.US, "%02d:%02d", hour, minute)

    fun slotLabel(): String = when (hour) {
        in 5..10 -> "Buổi sáng"
        in 11..13 -> "Buổi trưa"
        in 14..17 -> "Buổi chiều"
        in 18..21 -> "Buổi tối"
        else -> "Ban đêm"
    }

    fun languageLabel(): String = when (languageMode) {
        MODE_EN -> "Tiếng Anh"
        MODE_ZH -> "Tiếng Trung"
        else -> "Anh & Trung"
    }
}

object ReminderPreferences {

    private const val PREF_NAME = "viet_lingua_reminder_prefs"
    private const val KEY_ENABLED = "reminder_enabled"
    private const val KEY_HOUR = "reminder_hour"
    private const val KEY_MINUTE = "reminder_minute"
    private const val KEY_LANG_MODE = "reminder_lang_mode"

    private val _configFlow = MutableStateFlow<ReminderConfig?>(null)

    fun getConfig(context: Context): ReminderConfig {
        val prefs = context.applicationContext.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return ReminderConfig(
            enabled = prefs.getBoolean(KEY_ENABLED, false),
            hour = prefs.getInt(KEY_HOUR, 20),
            minute = prefs.getInt(KEY_MINUTE, 0),
            languageMode = prefs.getString(KEY_LANG_MODE, ReminderConfig.MODE_BOTH)
                ?: ReminderConfig.MODE_BOTH
        )
    }

    fun observeConfig(context: Context): StateFlow<ReminderConfig> {
        if (_configFlow.value == null) {
            _configFlow.value = getConfig(context)
        }
        @Suppress("UNCHECKED_CAST")
        return _configFlow.asStateFlow() as StateFlow<ReminderConfig>
    }

    fun saveConfig(context: Context, config: ReminderConfig) {
        val prefs = context.applicationContext.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit {
            putBoolean(KEY_ENABLED, config.enabled)
            putInt(KEY_HOUR, config.hour)
            putInt(KEY_MINUTE, config.minute)
            putString(KEY_LANG_MODE, config.languageMode)
        }
        _configFlow.value = config
    }
}
