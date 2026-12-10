package com.screenguard.privacy.screenfilter.ui.fragment.fragment_compare

import android.content.res.ColorStateList
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.chip.Chip
import com.screenguard.privacy.screenfilter.R
import com.screenguard.privacy.screenfilter.base.BaseFragment
import com.screenguard.privacy.screenfilter.base.CommonVM
import com.screenguard.privacy.screenfilter.databinding.FragmentPhrasesBinding
import com.screenguard.privacy.screenfilter.learning.data.entity.PhraseEntity
import com.screenguard.privacy.screenfilter.learning.data.repository.LearningRepository
import com.screenguard.privacy.screenfilter.learning.data.seed.LearningSeedData
import com.screenguard.privacy.screenfilter.learning.tts.TtsManager
import com.screenguard.privacy.screenfilter.learning.ui.phrases.PhraseAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class CompareFragment : BaseFragment<CommonVM, FragmentPhrasesBinding>() {

    @Inject
    lateinit var repository: LearningRepository

    @Inject
    lateinit var ttsManager: TtsManager

    private lateinit var phraseAdapter: PhraseAdapter
    private var allPhrases: List<PhraseEntity> = emptyList()
    private var selectedCategory: String = "Tất cả"

    private val categories = listOf("Tất cả", "Chào hỏi", "Nhà hàng", "Du lịch", "Công việc", "Mua sắm", "Khẩn cấp")

    override fun createViewModel(): Class<CommonVM> = CommonVM::class.java
    override fun getViewDataBinging(): FragmentPhrasesBinding = FragmentPhrasesBinding.inflate(layoutInflater)

    override fun initView() {
        phraseAdapter = PhraseAdapter(
            onSpeak = { phrase, slow ->
                ttsManager.speak(phrase.textTarget, phrase.language, slow)
            },
            onToggleBookmark = { phrase ->
                viewLifecycleOwner.lifecycleScope.launch {
                    repository.togglePhraseBookmark(phrase.id, !phrase.isBookmarked)
                }
            }
        )

        binding.rvPhrases.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = phraseAdapter
        }

        setupCategoryChips()

        binding.btnSwitchLangPhrase.setOnClickListener {
            val current = repository.userStats.value.selectedLanguage
            val next = if (current == LearningSeedData.LANG_EN) LearningSeedData.LANG_ZH else LearningSeedData.LANG_EN
            repository.setSelectedLanguage(next)
        }
    }

    private fun setupCategoryChips() {
        binding.chipGroupCategories.removeAllViews()
        val ctx = requireContext()
        categories.forEachIndexed { index, cat ->
            val chip = Chip(ctx).apply {
                text = cat
                isCheckable = true
                isChecked = index == 0
                chipCornerRadius = 24f
                setTextColor(ContextCompat.getColor(ctx, R.color.vl_text_primary))
                chipBackgroundColor = ColorStateList(
                    arrayOf(
                        intArrayOf(android.R.attr.state_checked),
                        intArrayOf(-android.R.attr.state_checked)
                    ),
                    intArrayOf(
                        ContextCompat.getColor(ctx, R.color.vl_green_soft),
                        ContextCompat.getColor(ctx, R.color.vl_surface)
                    )
                )
                chipStrokeWidth = 2f
                chipStrokeColor = ColorStateList(
                    arrayOf(
                        intArrayOf(android.R.attr.state_checked),
                        intArrayOf(-android.R.attr.state_checked)
                    ),
                    intArrayOf(
                        ContextCompat.getColor(ctx, R.color.vl_green),
                        ContextCompat.getColor(ctx, R.color.vl_border)
                    )
                )
                setOnClickListener {
                    selectedCategory = cat
                    applyFilter()
                }
            }
            binding.chipGroupCategories.addView(chip)
        }
    }

    private fun applyFilter() {
        val filtered = if (selectedCategory == "Tất cả") {
            allPhrases
        } else {
            allPhrases.filter { it.category == selectedCategory }
        }
        phraseAdapter.submitList(filtered)
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    override fun bindViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            repository.ensureSeeded()
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    repository.userStats.collect { stats ->
                        val isEn = stats.selectedLanguage == LearningSeedData.LANG_EN
                        binding.btnSwitchLangPhrase.text = if (isEn) "🇬🇧 Tiếng Anh" else "🇨🇳 Tiếng Trung"
                        binding.btnSwitchLangPhrase.setBackgroundColor(
                            ContextCompat.getColor(requireContext(), if (isEn) R.color.vl_blue else R.color.vl_red)
                        )
                    }
                }
                launch {
                    repository.userStats
                        .map { it.selectedLanguage }
                        .flatMapLatest { lang -> repository.observePhrases(lang) }
                        .collect { list ->
                            allPhrases = list
                            applyFilter()
                        }
                }
            }
        }
    }
}
