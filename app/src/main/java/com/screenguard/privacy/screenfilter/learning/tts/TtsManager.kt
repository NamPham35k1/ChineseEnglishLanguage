package com.screenguard.privacy.screenfilter.learning.tts

import android.content.Context
import android.speech.tts.TextToSpeech
import android.widget.Toast
import com.screenguard.privacy.screenfilter.learning.data.seed.LearningSeedData
import dagger.hilt.android.qualifiers.ApplicationContext
import java.util.Locale
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TtsManager @Inject constructor(
    @ApplicationContext private val context: Context
) : TextToSpeech.OnInitListener {

    private var tts: TextToSpeech? = null
    private var isReady = false
    private var pendingText: String? = null
    private var pendingLanguage: String = LearningSeedData.LANG_EN
    private var pendingSlow: Boolean = false

    init {
        initTts()
    }

    private fun initTts() {
        try {
            tts = TextToSpeech(context, this)
        } catch (_: Exception) {
            isReady = false
        }
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            isReady = true
            pendingText?.let { text ->
                speak(text, pendingLanguage, pendingSlow)
                pendingText = null
            }
        } else {
            isReady = false
        }
    }

    fun speak(text: String, languageCode: String, slow: Boolean = false) {
        if (text.isBlank()) return
        if (!isReady || tts == null) {
            pendingText = text
            pendingLanguage = languageCode
            pendingSlow = slow
            if (tts == null) initTts()
            return
        }

        val locale = when (languageCode) {
            LearningSeedData.LANG_ZH -> Locale.SIMPLIFIED_CHINESE
            else -> Locale.US
        }

        val result = tts?.setLanguage(locale) ?: TextToSpeech.LANG_NOT_SUPPORTED
        if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
            val langName = if (languageCode == LearningSeedData.LANG_ZH) "Tiếng Trung" else "Tiếng Anh"
            Toast.makeText(
                context,
                "Thiết bị chưa cài gói giọng đọc $langName (Text-to-Speech).",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        tts?.setSpeechRate(if (slow) 0.65f else 0.95f)
        tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "utt_${System.currentTimeMillis()}")
    }

    fun stop() {
        tts?.stop()
    }
}
