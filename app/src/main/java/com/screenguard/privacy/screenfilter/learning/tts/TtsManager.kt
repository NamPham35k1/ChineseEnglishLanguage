package com.screenguard.privacy.screenfilter.learning.tts

import android.content.Context
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import android.widget.Toast
import com.screenguard.privacy.screenfilter.learning.data.seed.LearningSeedData
import dagger.hilt.android.qualifiers.ApplicationContext
import java.net.URLEncoder
import java.util.Locale
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TtsManager @Inject constructor(
    @ApplicationContext private val context: Context
) : TextToSpeech.OnInitListener {

    private var tts: TextToSpeech? = null
    private var mediaPlayer: MediaPlayer? = null
    private var isReady = false
    private var pendingText: String? = null
    private var pendingLanguage: String = LearningSeedData.LANG_EN
    private var pendingSlow: Boolean = false
    private val mainHandler = Handler(Looper.getMainLooper())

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
            pendingText?.let { text ->
                speakOnlineFallback(text, pendingLanguage, pendingSlow)
                pendingText = null
            }
        }
    }

    fun speak(text: String, languageCode: String, slow: Boolean = false) {
        if (text.isBlank()) return
        stopOnlinePlayer()

        if (!isReady || tts == null) {
            pendingText = text
            pendingLanguage = languageCode
            pendingSlow = slow
            if (tts == null) initTts()
            return
        }

        val engine = tts
        if (engine != null && selectBestLocaleOrVoice(engine, languageCode)) {
            engine.setSpeechRate(if (slow) 0.65f else 0.95f)
            val speakResult = engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, "utt_${System.currentTimeMillis()}")
            if (speakResult == TextToSpeech.SUCCESS) return
        }

        // Offline voice pack missing on device -> fallback seamlessly to online TTS audio
        speakOnlineFallback(text, languageCode, slow)
    }

    private fun selectBestLocaleOrVoice(engine: TextToSpeech, languageCode: String): Boolean {
        val candidateLocales = if (languageCode == LearningSeedData.LANG_ZH) {
            listOf(
                Locale.SIMPLIFIED_CHINESE,
                Locale.forLanguageTag("zh-CN"),
                Locale.CHINESE,
                Locale.TAIWAN,
                Locale.forLanguageTag("cmn-CN")
            )
        } else {
            listOf(
                Locale.US,
                Locale.UK,
                Locale.ENGLISH
            )
        }

        for (locale in candidateLocales) {
            val res = engine.setLanguage(locale)
            if (res != TextToSpeech.LANG_MISSING_DATA && res != TextToSpeech.LANG_NOT_SUPPORTED) {
                return true
            }
        }

        // Fallback: check installed voices explicitly
        return try {
            val targetLang = if (languageCode == LearningSeedData.LANG_ZH) "zh" else "en"
            val voice = engine.voices?.firstOrNull { v ->
                !v.isNetworkConnectionRequired &&
                    (v.locale.language.equals(targetLang, ignoreCase = true) ||
                        (languageCode == LearningSeedData.LANG_ZH && v.name.contains("cmn", ignoreCase = true)))
            } ?: engine.voices?.firstOrNull { v ->
                v.locale.language.equals(targetLang, ignoreCase = true)
            }
            if (voice != null) {
                engine.voice = voice
                true
            } else {
                false
            }
        } catch (_: Exception) {
            false
        }
    }

    private fun speakOnlineFallback(text: String, languageCode: String, slow: Boolean) {
        val tl = if (languageCode == LearningSeedData.LANG_ZH) "zh-CN" else "en"
        val encoded = try {
            URLEncoder.encode(text, "UTF-8")
        } catch (_: Exception) {
            text
        }
        val url = "https://translate.google.com/translate_tts?ie=UTF-8&client=tw-ob&tl=$tl&q=$encoded"

        try {
            stopOnlinePlayer()
            val player = MediaPlayer().apply {
                setAudioAttributes(
                    AudioAttributes.Builder()
                        .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .build()
                )
                setDataSource(url)
                setOnPreparedListener { mp ->
                    try {
                        mp.playbackParams = mp.playbackParams.setSpeed(if (slow) 0.72f else 1.0f)
                    } catch (_: Exception) {
                    }
                    mp.start()
                }
                setOnCompletionListener { mp ->
                    mp.release()
                    if (mediaPlayer === mp) mediaPlayer = null
                }
                setOnErrorListener { mp, _, _ ->
                    mp.release()
                    if (mediaPlayer === mp) mediaPlayer = null
                    showMissingVoiceToast(languageCode)
                    true
                }
                prepareAsync()
            }
            mediaPlayer = player
        } catch (_: Exception) {
            showMissingVoiceToast(languageCode)
        }
    }

    private fun showMissingVoiceToast(languageCode: String) {
        val langName = if (languageCode == LearningSeedData.LANG_ZH) "Tiếng Trung (zh-CN)" else "Tiếng Anh"
        mainHandler.post {
            Toast.makeText(
                context,
                "Cần kết nối mạng hoặc tải gói giọng $langName trong Cài đặt → Chuyển văn bản thành giọng nói.",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    private fun stopOnlinePlayer() {
        try {
            mediaPlayer?.stop()
        } catch (_: Exception) {
        }
        try {
            mediaPlayer?.release()
        } catch (_: Exception) {
        }
        mediaPlayer = null
    }

    fun stop() {
        tts?.stop()
        stopOnlinePlayer()
    }
}
