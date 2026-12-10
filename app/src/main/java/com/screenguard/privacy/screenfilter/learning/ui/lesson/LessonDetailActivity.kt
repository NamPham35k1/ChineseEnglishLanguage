package com.screenguard.privacy.screenfilter.learning.ui.lesson

import android.content.Intent
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.screenguard.privacy.screenfilter.base.BaseActivity
import com.screenguard.privacy.screenfilter.base.CommonVM
import com.screenguard.privacy.screenfilter.databinding.ActivityLessonDetailBinding
import com.screenguard.privacy.screenfilter.learning.ai.AiExplainBottomSheet
import com.screenguard.privacy.screenfilter.learning.data.repository.LearningRepository
import com.screenguard.privacy.screenfilter.learning.tts.TtsManager
import com.screenguard.privacy.screenfilter.learning.ui.flashcard.FlashcardActivity
import com.screenguard.privacy.screenfilter.learning.ui.quiz.QuizActivity
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class LessonDetailActivity : BaseActivity<CommonVM, ActivityLessonDetailBinding>() {

    companion object {
        const val EXTRA_TOPIC_ID = "extra_topic_id"
    }

    @Inject
    lateinit var repository: LearningRepository

    @Inject
    lateinit var ttsManager: TtsManager

    private lateinit var vocabAdapter: VocabAdapter
    private var topicId: String = ""
    private var topicLanguage: String = "EN"

    override fun createViewModel(): Class<CommonVM> = CommonVM::class.java
    override fun getViewDataBinding(): ActivityLessonDetailBinding =
        ActivityLessonDetailBinding.inflate(layoutInflater)

    override fun initView() {
        topicId = intent.getStringExtra(EXTRA_TOPIC_ID).orEmpty()
        if (topicId.isBlank()) {
            finish()
            return
        }

        vocabAdapter = VocabAdapter(
            onSpeakWord = { vocab ->
                val slow = repository.userStats.value.ttsSlowMode
                ttsManager.speak(vocab.word, vocab.language, slow)
            },
            onSpeakExample = { vocab ->
                val slow = repository.userStats.value.ttsSlowMode
                ttsManager.speak(vocab.exampleTarget, vocab.language, slow)
            },
            onToggleBookmark = { vocab ->
                lifecycleScope.launch {
                    repository.toggleVocabBookmark(vocab.id, !vocab.isBookmarked)
                }
            },
            onToggleLearned = { vocab ->
                lifecycleScope.launch {
                    repository.setVocabLearned(vocab.id, !vocab.isLearned)
                }
            },
            onAskAi = { vocab ->
                AiExplainBottomSheet.show(this, lifecycleScope, vocab)
            }
        )

        binding.rvVocabList.apply {
            layoutManager = LinearLayoutManager(this@LessonDetailActivity)
            adapter = vocabAdapter
        }

        binding.btnLessonFlashcard.setOnClickListener {
            val intent = Intent(this, FlashcardActivity::class.java).apply {
                putExtra(FlashcardActivity.EXTRA_TOPIC_ID, topicId)
                putExtra(FlashcardActivity.EXTRA_LANGUAGE, topicLanguage)
            }
            startActivity(intent)
        }

        binding.btnLessonQuiz.setOnClickListener {
            val intent = Intent(this, QuizActivity::class.java).apply {
                putExtra(QuizActivity.EXTRA_TOPIC_ID, topicId)
                putExtra(QuizActivity.EXTRA_LANGUAGE, topicLanguage)
            }
            startActivity(intent)
        }
    }

    override fun bindViewModel() {
        lifecycleScope.launch {
            val topic = repository.getTopicById(topicId)
            if (topic != null) {
                topicLanguage = topic.language
                binding.tvLessonTitle.text = "${topic.emoji} ${topic.titleVi}"
            }

            repeatOnLifecycle(Lifecycle.State.STARTED) {
                repository.observeVocabsByTopic(topicId).collect { list ->
                    vocabAdapter.submitList(list)
                    val learned = list.count { it.isLearned }
                    binding.tvLessonSubtitle.text = "$learned/${list.size} từ đã thuộc • Chạm vào ví dụ để nghe"
                }
            }
        }
    }
}
