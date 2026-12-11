package com.screenguard.privacy.screenfilter.learning.ui.pronunciation

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.view.View
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import com.screenguard.privacy.screenfilter.R
import com.screenguard.privacy.screenfilter.base.BaseActivity
import com.screenguard.privacy.screenfilter.base.CommonVM
import com.screenguard.privacy.screenfilter.databinding.ActivityPronunciationBinding
import com.screenguard.privacy.screenfilter.learning.data.entity.PhraseEntity
import com.screenguard.privacy.screenfilter.learning.data.repository.LearningPreferences
import com.screenguard.privacy.screenfilter.learning.data.repository.LearningRepository
import com.screenguard.privacy.screenfilter.learning.data.seed.LearningSeedData
import com.screenguard.privacy.screenfilter.learning.tts.TtsManager
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class PronunciationActivity : BaseActivity<CommonVM, ActivityPronunciationBinding>() {

    companion object {
        const val EXTRA_LANGUAGE = "extra_language"
    }

    @Inject
    lateinit var repository: LearningRepository

    @Inject
    lateinit var learningPreferences: LearningPreferences

    @Inject
    lateinit var ttsManager: TtsManager

    private var phrases: List<PhraseEntity> = emptyList()
    private var currentIndex = 0
    private var language = LearningSeedData.LANG_EN
    private var speechRecognizer: SpeechRecognizer? = null
    private var isListening = false

    private val requestAudioPermission = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            startVoiceRecognition()
        } else {
            Toast.makeText(this, "Cần cấp quyền Micro để luyện nói & chấm điểm phát âm.", Toast.LENGTH_LONG).show()
        }
    }

    private val fallbackSpeechLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        val matches = result.data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
        val spoken = matches?.firstOrNull().orEmpty()
        if (spoken.isNotBlank()) {
            evaluateSpoken(spoken)
        }
    }

    override fun createViewModel(): Class<CommonVM> = CommonVM::class.java
    override fun getViewDataBinding(): ActivityPronunciationBinding =
        ActivityPronunciationBinding.inflate(layoutInflater)

    override fun initView() {
        language = intent.getStringExtra(EXTRA_LANGUAGE) ?: repository.userStats.value.selectedLanguage
        binding.tvPronTitle.text = if (language == LearningSeedData.LANG_ZH) {
            "🗣️ Luyện nói Tiếng Trung"
        } else {
            "🗣️ Luyện nói Tiếng Anh"
        }

        binding.btnPronListen.setOnClickListener {
            currentPhrase()?.let { ttsManager.speak(it.textTarget, it.language, false) }
        }

        binding.btnPronListenSlow.setOnClickListener {
            currentPhrase()?.let { ttsManager.speak(it.textTarget, it.language, true) }
        }

        binding.btnMicRecord.setOnClickListener {
            if (isListening) {
                stopListening()
            } else {
                checkAudioPermissionAndStart()
            }
        }

        binding.btnPronPrev.setOnClickListener {
            if (currentIndex > 0) {
                currentIndex--
                renderCurrentPhrase()
            }
        }

        binding.btnPronNext.setOnClickListener {
            if (currentIndex + 1 < phrases.size) {
                currentIndex++
                renderCurrentPhrase()
            } else {
                currentIndex = 0
                renderCurrentPhrase()
            }
        }
    }

    override fun bindViewModel() {
        lifecycleScope.launch {
            repository.ensureSeeded()
            phrases = repository.observePhrases(language).first()
            if (phrases.isEmpty()) {
                finish()
                return@launch
            }
            currentIndex = 0
            renderCurrentPhrase()
        }
    }

    private fun currentPhrase(): PhraseEntity? = phrases.getOrNull(currentIndex)

    private fun renderCurrentPhrase() {
        stopListening()
        val item = currentPhrase() ?: return
        binding.tvPronCounter.text = "${currentIndex + 1} / ${phrases.size}"
        binding.tvPronCategory.text = item.category
        binding.tvPronTarget.text = item.textTarget
        binding.tvPronPhonetic.text = item.phonetic
        binding.tvPronMeaning.text = item.meaningVi

        if (item.hanViet.isNotBlank()) {
            binding.tvPronHanViet.visibility = View.VISIBLE
            binding.tvPronHanViet.text = "Hán Việt: ${item.hanViet}"
        } else {
            binding.tvPronHanViet.visibility = View.GONE
        }

        binding.cardPronResult.visibility = View.GONE
        binding.tvMicStatus.text = "Nhấn nút Micro và đọc to, rõ ràng từng từ"
        binding.btnPronPrev.isEnabled = currentIndex > 0
    }

    private fun checkAudioPermissionAndStart() {
        val granted = ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.RECORD_AUDIO
        ) == PackageManager.PERMISSION_GRANTED
        if (granted) {
            startVoiceRecognition()
        } else {
            requestAudioPermission.launch(Manifest.permission.RECORD_AUDIO)
        }
    }

    private fun startVoiceRecognition() {
        ttsManager.stop()
        val langTag = if (language == LearningSeedData.LANG_ZH) "zh-CN" else "en-US"
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, langTag)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, langTag)
            putExtra(RecognizerIntent.EXTRA_ONLY_RETURN_LANGUAGE_PREFERENCE, langTag)
            putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 1)
            putExtra(RecognizerIntent.EXTRA_PROMPT, currentPhrase()?.textTarget ?: "Hãy đọc câu mẫu")
        }

        if (SpeechRecognizer.isRecognitionAvailable(this)) {
            if (speechRecognizer == null) {
                speechRecognizer = SpeechRecognizer.createSpeechRecognizer(this).apply {
                    setRecognitionListener(object : RecognitionListener {
                        override fun onReadyForSpeech(params: Bundle?) {
                            setListeningUi(true)
                        }

                        override fun onBeginningOfSpeech() {
                            binding.tvMicStatus.text = "🎤 Đang ghi âm giọng nói của bạn..."
                        }

                        override fun onRmsChanged(rmsdB: Float) {}
                        override fun onBufferReceived(buffer: ByteArray?) {}
                        override fun onEndOfSpeech() {
                            binding.tvMicStatus.text = "⏳ Đang chấm điểm phát âm..."
                        }

                        override fun onError(error: Int) {
                            setListeningUi(false)
                            binding.tvMicStatus.text = when (error) {
                                SpeechRecognizer.ERROR_NO_MATCH, SpeechRecognizer.ERROR_SPEECH_TIMEOUT ->
                                    "Chưa nghe rõ, hãy nhấn Micro và đọc lại nhé!"
                                SpeechRecognizer.ERROR_NETWORK, SpeechRecognizer.ERROR_NETWORK_TIMEOUT ->
                                    "Cần kết nối mạng để nhận diện giọng nói."
                                else -> "Không thể nhận diện (mã $error). Thử lại nhé!"
                            }
                        }

                        override fun onResults(results: Bundle?) {
                            setListeningUi(false)
                            val spoken = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                                ?.firstOrNull().orEmpty()
                            if (spoken.isNotBlank()) {
                                evaluateSpoken(spoken)
                            } else {
                                binding.tvMicStatus.text = "Chưa nhận diện được giọng nói. Thử lại nhé!"
                            }
                        }

                        override fun onPartialResults(partialResults: Bundle?) {}
                        override fun onEvent(eventType: Int, params: Bundle?) {}
                    })
                }
            }
            setListeningUi(true)
            speechRecognizer?.startListening(intent)
        } else {
            try {
                fallbackSpeechLauncher.launch(intent)
            } catch (_: Exception) {
                Toast.makeText(
                    this,
                    "Thiết bị chưa có dịch vụ nhận diện giọng nói Google.",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    private fun stopListening() {
        if (isListening) {
            try {
                speechRecognizer?.stopListening()
            } catch (_: Exception) {
            }
            setListeningUi(false)
        }
    }

    private fun setListeningUi(listening: Boolean) {
        isListening = listening
        if (listening) {
            binding.btnMicRecord.text = "⏹️ Đang nghe... (Chạm để dừng)"
            binding.btnMicRecord.setBackgroundColor(ContextCompat.getColor(this, R.color.vl_red))
            binding.tvMicStatus.text = "🎤 Hãy đọc câu mẫu ngay bây giờ!"
        } else {
            binding.btnMicRecord.text = "🎙️ Nhấn để đọc câu trên"
            binding.btnMicRecord.setBackgroundColor(ContextCompat.getColor(this, R.color.vl_green))
        }
    }

    private fun evaluateSpoken(spoken: String) {
        val phrase = currentPhrase() ?: return
        val eval = PronunciationScorer.evaluate(phrase.textTarget, spoken, phrase.language)

        binding.cardPronResult.visibility = View.VISIBLE
        binding.tvPronScorePercent.text = "${eval.scorePercent}%"
        binding.tvPronFeedbackTitle.text = eval.feedbackTitle
        binding.tvPronColored.text = eval.coloredTarget
        binding.tvPronHeard.text = "Bạn vừa nói: \"$spoken\""
        binding.tvPronTip.text = eval.feedbackTip

        val colorRes = when {
            eval.scorePercent >= 75 -> R.color.vl_green
            eval.scorePercent >= 50 -> R.color.vl_orange
            else -> R.color.vl_red
        }
        binding.tvPronScorePercent.setTextColor(ContextCompat.getColor(this, colorRes))
        binding.cardPronResult.strokeColor = ContextCompat.getColor(this, colorRes)

        if (eval.scorePercent >= 75) {
            learningPreferences.recordLearningActivity(xpGain = 15, wordsLearnedDelta = 0)
            binding.tvMicStatus.text = "🎉 Tuyệt vời! Bạn nhận được +15 XP luyện nói!"
        } else {
            binding.tvMicStatus.text = "Thử nghe lại câu mẫu và đọc lại để đạt trên 75% nhé!"
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        try {
            speechRecognizer?.destroy()
        } catch (_: Exception) {
        }
    }
}
