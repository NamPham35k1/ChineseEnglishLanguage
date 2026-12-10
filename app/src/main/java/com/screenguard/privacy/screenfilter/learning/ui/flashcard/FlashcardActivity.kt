package com.screenguard.privacy.screenfilter.learning.ui.flashcard

import android.view.View
import android.widget.Toast
import androidx.lifecycle.lifecycleScope
import com.screenguard.privacy.screenfilter.base.BaseActivity
import com.screenguard.privacy.screenfilter.base.CommonVM
import com.screenguard.privacy.screenfilter.databinding.ActivityFlashcardBinding
import com.screenguard.privacy.screenfilter.learning.ai.AiExplainBottomSheet
import com.screenguard.privacy.screenfilter.learning.data.entity.VocabEntity
import com.screenguard.privacy.screenfilter.learning.data.repository.LearningRepository
import com.screenguard.privacy.screenfilter.learning.data.seed.LearningSeedData
import com.screenguard.privacy.screenfilter.learning.srs.SrsEngine
import com.screenguard.privacy.screenfilter.learning.srs.SrsRating
import com.screenguard.privacy.screenfilter.learning.tts.TtsManager
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class FlashcardActivity : BaseActivity<CommonVM, ActivityFlashcardBinding>() {

    companion object {
        const val EXTRA_TOPIC_ID = "extra_topic_id"
        const val EXTRA_LANGUAGE = "extra_language"
        const val EXTRA_BOOKMARKED_ONLY = "extra_bookmarked_only"
        const val EXTRA_SRS_MODE = "extra_srs_mode"
    }

    @Inject
    lateinit var repository: LearningRepository

    @Inject
    lateinit var ttsManager: TtsManager

    private var cards: List<VocabEntity> = emptyList()
    private var currentIndex = 0
    private var isShowingBack = false
    private var knownCount = 0
    private var srsMode = false

    override fun createViewModel(): Class<CommonVM> = CommonVM::class.java
    override fun getViewDataBinding(): ActivityFlashcardBinding =
        ActivityFlashcardBinding.inflate(layoutInflater)

    override fun initView() {
        binding.cardFlashcard.setOnClickListener { flipCard() }

        binding.btnCardSpeak.setOnClickListener {
            currentCard()?.let { ttsManager.speak(it.word, it.language, false) }
        }

        binding.btnCardSpeakSlow.setOnClickListener {
            currentCard()?.let { ttsManager.speak(it.word, it.language, true) }
        }

        binding.btnCardAiExplain.setOnClickListener {
            currentCard()?.let { vocab ->
                AiExplainBottomSheet.show(this, lifecycleScope, vocab)
            }
        }

        binding.btnNeedReview.setOnClickListener {
            moveNext()
        }

        binding.btnKnown.setOnClickListener {
            currentCard()?.let { card ->
                knownCount++
                lifecycleScope.launch {
                    repository.reviewVocabWithSrs(card, SrsRating.GOOD)
                }
            }
            moveNext()
        }

        binding.btnSrsAgain.setOnClickListener { handleSrsRating(SrsRating.AGAIN) }
        binding.btnSrsHard.setOnClickListener { handleSrsRating(SrsRating.HARD) }
        binding.btnSrsGood.setOnClickListener { handleSrsRating(SrsRating.GOOD) }
        binding.btnSrsEasy.setOnClickListener { handleSrsRating(SrsRating.EASY) }

        binding.btnFinishFlashcard.setOnClickListener { finish() }
    }

    private fun handleSrsRating(rating: SrsRating) {
        val card = currentCard() ?: return
        if (rating != SrsRating.AGAIN) knownCount++
        lifecycleScope.launch {
            repository.reviewVocabWithSrs(card, rating)
        }
        moveNext()
    }

    override fun bindViewModel() {
        val topicId = intent.getStringExtra(EXTRA_TOPIC_ID)
        val language = intent.getStringExtra(EXTRA_LANGUAGE) ?: LearningSeedData.LANG_EN
        val bookmarkedOnly = intent.getBooleanExtra(EXTRA_BOOKMARKED_ONLY, false)
        srsMode = intent.getBooleanExtra(EXTRA_SRS_MODE, false)

        binding.layoutBottomControls.visibility = if (srsMode) View.GONE else View.VISIBLE
        binding.layoutSrsControls.visibility = if (srsMode) View.VISIBLE else View.GONE

        lifecycleScope.launch {
            val loaded = when {
                srsMode -> repository.getDueReviewVocabs(language, limit = 12)
                bookmarkedOnly -> repository.getBookmarkedVocabs(language)
                !topicId.isNullOrBlank() -> repository.getVocabsByTopic(topicId)
                else -> repository.getVocabsByLanguage(language).shuffled().take(12)
            }

            if (loaded.isEmpty()) {
                val msg = if (srsMode) {
                    "Tuyệt vời! Bạn không còn từ nào đến hạn ôn tập lúc này 🎉"
                } else {
                    "Chưa có từ vựng nào để ôn tập."
                }
                Toast.makeText(this@FlashcardActivity, msg, Toast.LENGTH_SHORT).show()
                finish()
                return@launch
            }

            cards = loaded
            currentIndex = 0
            knownCount = 0
            renderCurrentCard()
        }
    }

    private fun currentCard(): VocabEntity? = cards.getOrNull(currentIndex)

    private fun renderCurrentCard() {
        val card = currentCard() ?: return
        isShowingBack = false

        binding.layoutFront.visibility = View.VISIBLE
        binding.layoutBack.visibility = View.GONE
        binding.tvCardSideHint.text = if (srsMode) {
            "🧠 SRS Thông minh • Chạm thẻ để lật"
        } else {
            "Chạm vào thẻ để lật xem nghĩa"
        }

        binding.tvCardCounter.text = "${currentIndex + 1} / ${cards.size}"
        binding.progressFlashcard.progress = (((currentIndex + 1) * 100) / cards.size)

        binding.tvFrontWord.text = card.word
        binding.tvFrontPhonetic.text = card.phonetic

        binding.tvBackMeaning.text = card.meaningVi
        if (card.hanViet.isNotBlank()) {
            binding.tvBackHanViet.visibility = View.VISIBLE
            binding.tvBackHanViet.text = "Hán Việt: ${card.hanViet}"
        } else {
            binding.tvBackHanViet.visibility = View.GONE
        }

        binding.tvBackExampleTarget.text = card.exampleTarget
        binding.tvBackExampleVi.text = card.exampleVi
        if (card.examplePhonetic.isNotBlank()) {
            binding.tvBackExamplePhonetic.visibility = View.VISIBLE
            binding.tvBackExamplePhonetic.text = card.examplePhonetic
        } else {
            binding.tvBackExamplePhonetic.visibility = View.GONE
        }

        if (srsMode) {
            binding.btnSrsAgain.text = "Quên\n${SrsEngine.previewIntervalLabel(card, SrsRating.AGAIN)}"
            binding.btnSrsHard.text = "Khó\n${SrsEngine.previewIntervalLabel(card, SrsRating.HARD)}"
            binding.btnSrsGood.text = "Nhớ\n${SrsEngine.previewIntervalLabel(card, SrsRating.GOOD)}"
            binding.btnSrsEasy.text = "Rất dễ\n${SrsEngine.previewIntervalLabel(card, SrsRating.EASY)}"
        }
    }

    private fun flipCard() {
        binding.cardFlashcard.animate()
            .scaleX(0f)
            .setDuration(120)
            .withEndAction {
                isShowingBack = !isShowingBack
                binding.layoutFront.visibility = if (isShowingBack) View.GONE else View.VISIBLE
                binding.layoutBack.visibility = if (isShowingBack) View.VISIBLE else View.GONE
                binding.tvCardSideHint.text = if (isShowingBack) {
                    "Chạm lại để xem mặt chữ"
                } else {
                    "Chạm vào thẻ để lật xem nghĩa"
                }
                binding.cardFlashcard.animate().scaleX(1f).setDuration(120).start()
            }
            .start()
    }

    private fun moveNext() {
        if (currentIndex + 1 < cards.size) {
            currentIndex++
            renderCurrentCard()
        } else {
            binding.layoutCardArea.visibility = View.GONE
            binding.layoutBottomControls.visibility = View.GONE
            binding.layoutSrsControls.visibility = View.GONE
            binding.layoutComplete.visibility = View.VISIBLE
            binding.tvCompleteStats.text = if (srsMode) {
                "Hoàn thành lịch ôn SRS! AI đã tự động lên lịch nhắc lại thông minh cho ${cards.size} từ."
            } else {
                "Bạn đã ghi nhớ $knownCount/${cards.size} từ (+${knownCount * 12} XP)!"
            }
        }
    }
}
