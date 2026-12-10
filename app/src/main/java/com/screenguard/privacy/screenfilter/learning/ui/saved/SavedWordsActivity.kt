package com.screenguard.privacy.screenfilter.learning.ui.saved

import android.content.Intent
import android.view.View
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.screenguard.privacy.screenfilter.base.BaseActivity
import com.screenguard.privacy.screenfilter.base.CommonVM
import com.screenguard.privacy.screenfilter.databinding.ActivitySavedWordsBinding
import com.screenguard.privacy.screenfilter.learning.ai.AiExplainBottomSheet
import com.screenguard.privacy.screenfilter.learning.data.repository.LearningRepository
import com.screenguard.privacy.screenfilter.learning.tts.TtsManager
import com.screenguard.privacy.screenfilter.learning.ui.flashcard.FlashcardActivity
import com.screenguard.privacy.screenfilter.learning.ui.lesson.VocabAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class SavedWordsActivity : BaseActivity<CommonVM, ActivitySavedWordsBinding>() {

    @Inject
    lateinit var repository: LearningRepository

    @Inject
    lateinit var ttsManager: TtsManager

    private lateinit var vocabAdapter: VocabAdapter

    override fun createViewModel(): Class<CommonVM> = CommonVM::class.java
    override fun getViewDataBinding(): ActivitySavedWordsBinding =
        ActivitySavedWordsBinding.inflate(layoutInflater)

    override fun initView() {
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

        binding.rvSavedWords.apply {
            layoutManager = LinearLayoutManager(this@SavedWordsActivity)
            adapter = vocabAdapter
        }

        binding.btnReviewSavedFlashcard.setOnClickListener {
            val lang = repository.userStats.value.selectedLanguage
            val intent = Intent(this, FlashcardActivity::class.java).apply {
                putExtra(FlashcardActivity.EXTRA_LANGUAGE, lang)
                putExtra(FlashcardActivity.EXTRA_BOOKMARKED_ONLY, true)
            }
            startActivity(intent)
        }
    }

    override fun bindViewModel() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                repository.observeAllBookmarkedVocabs().collect { list ->
                    vocabAdapter.submitList(list)
                    binding.layoutEmptySaved.visibility = if (list.isEmpty()) View.VISIBLE else View.GONE
                    binding.rvSavedWords.visibility = if (list.isEmpty()) View.GONE else View.VISIBLE
                    binding.btnReviewSavedFlashcard.isEnabled = list.isNotEmpty()
                }
            }
        }
    }
}
