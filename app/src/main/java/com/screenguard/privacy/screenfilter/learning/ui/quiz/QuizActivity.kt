package com.screenguard.privacy.screenfilter.learning.ui.quiz

import android.content.res.ColorStateList
import android.view.View
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import com.google.android.material.button.MaterialButton
import com.screenguard.privacy.screenfilter.R
import com.screenguard.privacy.screenfilter.base.BaseActivity
import com.screenguard.privacy.screenfilter.base.CommonVM
import com.screenguard.privacy.screenfilter.databinding.ActivityQuizBinding
import com.screenguard.privacy.screenfilter.learning.data.entity.VocabEntity
import com.screenguard.privacy.screenfilter.learning.data.repository.LearningRepository
import com.screenguard.privacy.screenfilter.learning.data.seed.LearningSeedData
import com.screenguard.privacy.screenfilter.learning.tts.TtsManager
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class QuizActivity : BaseActivity<CommonVM, ActivityQuizBinding>() {

    companion object {
        const val EXTRA_TOPIC_ID = "extra_topic_id"
        const val EXTRA_LANGUAGE = "extra_language"
        const val EXTRA_LEVEL_CODE = "extra_level_code"
    }

    private enum class QuestionType {
        TARGET_TO_VI,
        VI_TO_TARGET,
        LISTENING
    }

    private data class QuizQuestion(
        val type: QuestionType,
        val vocab: VocabEntity,
        val options: List<String>,
        val correctIndex: Int
    )

    @Inject
    lateinit var repository: LearningRepository

    @Inject
    lateinit var ttsManager: TtsManager

    private var questions: List<QuizQuestion> = emptyList()
    private var currentIndex = 0
    private var score = 0
    private var answered = false
    private var topicId: String = ""
    private var language: String = LearningSeedData.LANG_EN
    private var levelCode: String = "ALL"

    private val optionButtons: List<MaterialButton> by lazy {
        listOf(binding.btnOption0, binding.btnOption1, binding.btnOption2, binding.btnOption3)
    }

    override fun createViewModel(): Class<CommonVM> = CommonVM::class.java
    override fun getViewDataBinding(): ActivityQuizBinding =
        ActivityQuizBinding.inflate(layoutInflater)

    override fun initView() {
        optionButtons.forEachIndexed { index, button ->
            button.setOnClickListener { onOptionSelected(index) }
        }

        binding.btnQuizSpeak.setOnClickListener {
            questions.getOrNull(currentIndex)?.vocab?.let { vocab ->
                ttsManager.speak(vocab.word, vocab.language, false)
            }
        }

        binding.btnNextQuestion.setOnClickListener {
            if (currentIndex + 1 < questions.size) {
                currentIndex++
                renderQuestion()
            } else {
                showResult()
            }
        }

        binding.btnRetryQuiz.setOnClickListener { loadQuiz() }
        binding.btnDoneQuiz.setOnClickListener { finish() }
    }

    override fun bindViewModel() {
        topicId = intent.getStringExtra(EXTRA_TOPIC_ID).orEmpty()
        language = intent.getStringExtra(EXTRA_LANGUAGE) ?: LearningSeedData.LANG_EN
        levelCode = intent.getStringExtra(EXTRA_LEVEL_CODE) ?: "ALL"
        loadQuiz()
    }

    private fun loadQuiz() {
        lifecycleScope.launch {
            val allLangVocabs = repository.getVocabsByLanguage(language)
            val sourceVocabs = when {
                topicId.isNotBlank() -> repository.getVocabsByTopic(topicId)
                levelCode != "ALL" -> repository.getVocabsByLevel(language, levelCode).shuffled().take(10)
                else -> allLangVocabs.shuffled().take(10)
            }

            if (sourceVocabs.isEmpty() || allLangVocabs.size < 4) {
                Toast.makeText(this@QuizActivity, "Chưa đủ từ vựng để tạo bài Quiz.", Toast.LENGTH_SHORT).show()
                finish()
                return@launch
            }

            questions = sourceVocabs.shuffled().mapIndexed { idx, vocab ->
                val type = when (idx % 3) {
                    0 -> QuestionType.TARGET_TO_VI
                    1 -> QuestionType.VI_TO_TARGET
                    else -> QuestionType.LISTENING
                }
                val distractors = allLangVocabs
                    .filter { it.id != vocab.id }
                    .shuffled()
                    .take(3)

                val correctText = if (type == QuestionType.VI_TO_TARGET) {
                    "${vocab.word}  (${vocab.phonetic})"
                } else {
                    vocab.meaningVi
                }

                val wrongTexts = distractors.map { d ->
                    if (type == QuestionType.VI_TO_TARGET) "${d.word}  (${d.phonetic})" else d.meaningVi
                }

                val mixed = (wrongTexts + correctText).shuffled()
                QuizQuestion(
                    type = type,
                    vocab = vocab,
                    options = mixed,
                    correctIndex = mixed.indexOf(correctText)
                )
            }

            currentIndex = 0
            score = 0
            binding.layoutQuizResult.visibility = View.GONE
            binding.layoutQuizContent.visibility = View.VISIBLE
            renderQuestion()
        }
    }

    private fun renderQuestion() {
        val q = questions.getOrNull(currentIndex) ?: return
        answered = false

        binding.tvQuizCounter.text = "${currentIndex + 1} / ${questions.size}"
        binding.progressQuiz.progress = (((currentIndex + 1) * 100) / questions.size)
        binding.cardFeedback.visibility = View.GONE
        binding.layoutNextArea.visibility = View.GONE

        when (q.type) {
            QuestionType.TARGET_TO_VI -> {
                binding.tvQuestionType.text = "📖 Chọn nghĩa tiếng Việt đúng"
                binding.tvPromptMain.text = q.vocab.word
                binding.tvPromptSub.visibility = View.VISIBLE
                binding.tvPromptSub.text = if (q.vocab.hanViet.isNotBlank()) {
                    "${q.vocab.phonetic} • Hán Việt: ${q.vocab.hanViet}"
                } else {
                    q.vocab.phonetic
                }
                binding.btnQuizSpeak.visibility = View.VISIBLE
            }
            QuestionType.VI_TO_TARGET -> {
                binding.tvQuestionType.text = if (language == LearningSeedData.LANG_ZH) {
                    "✍️ Chọn từ Tiếng Trung tương ứng"
                } else {
                    "✍️ Chọn từ Tiếng Anh tương ứng"
                }
                binding.tvPromptMain.text = q.vocab.meaningVi
                binding.tvPromptSub.visibility = View.GONE
                binding.btnQuizSpeak.visibility = View.GONE
            }
            QuestionType.LISTENING -> {
                binding.tvQuestionType.text = "🎧 Nghe phát âm & chọn nghĩa đúng"
                binding.tvPromptMain.text = "🔊 Nhấn để nghe"
                binding.tvPromptSub.visibility = View.VISIBLE
                binding.tvPromptSub.text = "Lắng nghe kỹ rồi chọn nghĩa tiếng Việt"
                binding.btnQuizSpeak.visibility = View.VISIBLE
                ttsManager.speak(q.vocab.word, q.vocab.language, false)
            }
        }

        optionButtons.forEachIndexed { index, btn ->
            btn.text = q.options.getOrElse(index) { "" }
            btn.isEnabled = true
            btn.backgroundTintList = ColorStateList.valueOf(ContextCompat.getColor(this, R.color.vl_surface))
            btn.strokeColor = ColorStateList.valueOf(ContextCompat.getColor(this, R.color.vl_border))
            btn.setTextColor(ContextCompat.getColor(this, R.color.vl_text_primary))
        }
    }

    private fun onOptionSelected(selectedIndex: Int) {
        if (answered) return
        val q = questions.getOrNull(currentIndex) ?: return
        answered = true

        val isCorrect = selectedIndex == q.correctIndex
        if (isCorrect) {
            score++
            lifecycleScope.launch {
                repository.setVocabLearned(q.vocab.id, true)
            }
        }

        optionButtons.forEachIndexed { idx, btn ->
            btn.isEnabled = false
            when {
                idx == q.correctIndex -> {
                    btn.backgroundTintList = ColorStateList.valueOf(ContextCompat.getColor(this, R.color.vl_green_soft))
                    btn.strokeColor = ColorStateList.valueOf(ContextCompat.getColor(this, R.color.vl_green))
                    btn.setTextColor(ContextCompat.getColor(this, R.color.vl_green_dark))
                }
                idx == selectedIndex && !isCorrect -> {
                    btn.backgroundTintList = ColorStateList.valueOf(ContextCompat.getColor(this, R.color.vl_red_soft))
                    btn.strokeColor = ColorStateList.valueOf(ContextCompat.getColor(this, R.color.vl_red))
                    btn.setTextColor(ContextCompat.getColor(this, R.color.vl_red))
                }
            }
        }

        binding.cardFeedback.visibility = View.VISIBLE
        binding.layoutNextArea.visibility = View.VISIBLE
        if (isCorrect) {
            binding.cardFeedback.setCardBackgroundColor(ContextCompat.getColor(this, R.color.vl_green_soft))
            binding.tvFeedbackTitle.text = "Chính xác! 🎉 (+15 XP)"
            binding.tvFeedbackTitle.setTextColor(ContextCompat.getColor(this, R.color.vl_green_dark))
        } else {
            binding.cardFeedback.setCardBackgroundColor(ContextCompat.getColor(this, R.color.vl_red_soft))
            binding.tvFeedbackTitle.text = "Chưa chính xác 😅"
            binding.tvFeedbackTitle.setTextColor(ContextCompat.getColor(this, R.color.vl_red))
        }

        val hvText = if (q.vocab.hanViet.isNotBlank()) " • Hán Việt: ${q.vocab.hanViet}" else ""
        binding.tvFeedbackDetail.text =
            "${q.vocab.word} (${q.vocab.phonetic}$hvText) = ${q.vocab.meaningVi}\nVí dụ: ${q.vocab.exampleTarget}"
    }

    private fun showResult() {
        val xpEarned = score * 15
        lifecycleScope.launch {
            repository.saveQuizResult(
                language = language,
                topicId = topicId.ifBlank { "quick_$language" },
                score = score,
                totalQuestions = questions.size
            )
        }

        binding.layoutQuizContent.visibility = View.GONE
        binding.layoutNextArea.visibility = View.GONE
        binding.layoutQuizResult.visibility = View.VISIBLE

        val ratio = if (questions.isNotEmpty()) score.toFloat() / questions.size else 0f
        binding.tvResultEmoji.text = when {
            ratio >= 0.8f -> "🏆"
            ratio >= 0.5f -> "👏"
            else -> "💪"
        }
        binding.tvResultTitle.text = when {
            ratio >= 0.8f -> "Xuất sắc!"
            ratio >= 0.5f -> "Làm tốt lắm!"
            else -> "Cố gắng thêm nhé!"
        }
        binding.tvResultScore.text = "Đúng $score / ${questions.size} câu • +$xpEarned XP"
    }
}
