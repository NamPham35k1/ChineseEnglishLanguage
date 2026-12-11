package com.screenguard.privacy.screenfilter.learning.ui.onboarding

import android.content.Context
import androidx.core.content.edit

object OnboardingPreferences {
    private const val PREF_NAME = "viet_lingua_onboarding_prefs"
    private const val KEY_COMPLETED = "onboarding_completed"

    fun isCompleted(context: Context): Boolean {
        val prefs = context.applicationContext.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return prefs.getBoolean(KEY_COMPLETED, false)
    }

    fun setCompleted(context: Context, completed: Boolean = true) {
        val prefs = context.applicationContext.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit { putBoolean(KEY_COMPLETED, completed) }
    }
}
