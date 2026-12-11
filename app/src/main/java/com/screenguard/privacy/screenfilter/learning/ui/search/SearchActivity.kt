package com.screenguard.privacy.screenfilter.learning.ui.search

import android.text.Editable
import android.text.TextWatcher
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.screenguard.privacy.screenfilter.base.BaseActivity
import com.screenguard.privacy.screenfilter.base.CommonVM
import com.screenguard.privacy.screenfilter.databinding.ActivitySearchBinding
import com.screenguard.privacy.screenfilter.learning.ai.AiExplainBottomSheet
import com.screenguard.privacy.screenfilter.learning.data.entity.VocabEntity
import com.screenguard.privacy.screenfilter.learning.data.repository.LearningRepository
import com.screenguard.privacy.screenfilter.learning.data.seed.LearningSeedData
import com.screenguard.privacy.screenfilter.learning.tts.TtsManager
import com.screenguard.privacy.screenfilter.learning.ui.lesson.VocabAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class SearchActivity : BaseActivity<CommonVM, ActivitySearchBinding>() {

    @Inject
    lateinit var repository: LearningRepository

    @Inject
    lateinit var ttsManager: TtsManager

    private lateinit var vocabAdapter: VocabAdapter
    private var allVocabs: List<VocabEntity> = emptyList()

    override fun createViewModel(): Class<CommonVM> = CommonVM::class.java
    override fun getViewDataBinding(): ActivitySearchBinding =
        ActivitySearchBinding.inflate(layoutInflater)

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
                    refreshList(binding.etSearchVocab.text.toString())
                }
            },
            onToggleLearned = { vocab ->
                lifecycleScope.launch {
                    repository.setVocabLearned(vocab.id, !vocab.isLearned)
                    refreshList(binding.etSearchVocab.text.toString())
                }
            },
            onAskAi = { vocab ->
                AiExplainBottomSheet.show(this, lifecycleScope, vocab)
            }
        )

        binding.rvSearchResults.apply {
            layoutManager = LinearLayoutManager(this@SearchActivity)
            adapter = vocabAdapter
        }

        binding.etSearchVocab.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                filter(s?.toString().orEmpty())
            }
            override fun afterTextChanged(s: Editable?) {}
        })
        binding.etSearchVocab.requestFocus()
    }

    override fun bindViewModel() {
        lifecycleScope.launch {
            refreshList("")
        }
    }

    private suspend fun refreshList(currentQuery: String) {
        val en = repository.getVocabsByLanguage(LearningSeedData.LANG_EN)
        val zh = repository.getVocabsByLanguage(LearningSeedData.LANG_ZH)
        allVocabs = en + zh
        filter(currentQuery)
    }

    private fun filter(query: String) {
        val q = query.trim().lowercase()
        val matched = if (q.isEmpty()) {
            allVocabs.take(20)
        } else {
            allVocabs.filter { v ->
                v.word.lowercase().contains(q) ||
                    v.phonetic.lowercase().contains(q) ||
                    v.hanViet.lowercase().contains(q) ||
                    v.meaningVi.lowercase().contains(q)
            }
        }
        vocabAdapter.submitList(matched)
        binding.tvSearchResultCount.text = if (q.isEmpty()) {
            "Gợi ý nhanh (${allVocabs.size} từ có sẵn) — Gõ từ cần tra ở trên"
        } else {
            "Tìm thấy ${matched.size} kết quả cho \"$query\""
        }
    }
}
