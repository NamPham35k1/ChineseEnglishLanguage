package com.screenguard.privacy.screenfilter.learning.ai

import android.content.Context
import androidx.core.content.edit

object AiPreferences {
    private const val PREF_NAME = "viet_lingua_ai_prefs"
    private const val KEY_GEMINI_API_KEY = "gemini_api_key"

    fun getApiKey(context: Context): String {
        val prefs = context.applicationContext.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return prefs.getString(KEY_GEMINI_API_KEY, "")?.trim().orEmpty()
    }

    fun setApiKey(context: Context, apiKey: String) {
        val prefs = context.applicationContext.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit { putString(KEY_GEMINI_API_KEY, apiKey.trim()) }
    }

    fun hasApiKey(context: Context): Boolean = getApiKey(context).isNotBlank()
}
