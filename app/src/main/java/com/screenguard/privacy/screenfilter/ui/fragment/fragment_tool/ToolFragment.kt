package com.screenguard.privacy.screenfilter.ui.fragment.fragment_tool

import android.content.Intent
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.screenguard.privacy.screenfilter.R
import com.screenguard.privacy.screenfilter.base.BaseFragment
import com.screenguard.privacy.screenfilter.base.CommonVM
import com.screenguard.privacy.screenfilter.databinding.FragmentPracticeBinding
import com.screenguard.privacy.screenfilter.learning.data.repository.LearningRepository
import com.screenguard.privacy.screenfilter.learning.data.seed.LearningSeedData
import com.screenguard.privacy.screenfilter.learning.ui.alphabet.AlphabetActivity
import com.screenguard.privacy.screenfilter.learning.ui.flashcard.FlashcardActivity
import com.screenguard.privacy.screenfilter.learning.ui.hanzi.HanziPracticeActivity
import com.screenguard.privacy.screenfilter.learning.ui.pronunciation.PronunciationActivity
import com.screenguard.privacy.screenfilter.learning.ui.quiz.QuizActivity
import com.screenguard.privacy.screenfilter.learning.ui.saved.SavedWordsActivity
import com.screenguard.privacy.screenfilter.learning.ui.snap.SnapLearnActivity
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class ToolFragment : BaseFragment<CommonVM, FragmentPracticeBinding>() {

    @Inject
    lateinit var repository: LearningRepository

    override fun createViewModel(): Class<CommonVM> = CommonVM::class.java
    override fun getViewDataBinging(): FragmentPracticeBinding = FragmentPracticeBinding.inflate(layoutInflater)

    override fun initView() {
        binding.btnSwitchLangPractice.setOnClickListener {
            val current = repository.userStats.value.selectedLanguage
            val next = if (current == LearningSeedData.LANG_EN) LearningSeedData.LANG_ZH else LearningSeedData.LANG_EN
            repository.setSelectedLanguage(next)
        }

        binding.cardAlphabetMode.setOnClickListener {
            val lang = repository.userStats.value.selectedLanguage
            val intent = Intent(requireContext(), AlphabetActivity::class.java).apply {
                putExtra(AlphabetActivity.EXTRA_LANGUAGE, lang)
            }
            startActivity(intent)
        }

        binding.cardSnapLearnMode.setOnClickListener {
            startActivity(Intent(requireContext(), SnapLearnActivity::class.java))
        }

        binding.cardSrsMode.setOnClickListener {
            val lang = repository.userStats.value.selectedLanguage
            val intent = Intent(requireContext(), FlashcardActivity::class.java).apply {
                putExtra(FlashcardActivity.EXTRA_LANGUAGE, lang)
                putExtra(FlashcardActivity.EXTRA_SRS_MODE, true)
            }
            startActivity(intent)
        }

        binding.cardPronunciationMode.setOnClickListener {
            val lang = repository.userStats.value.selectedLanguage
            val intent = Intent(requireContext(), PronunciationActivity::class.java).apply {
                putExtra(PronunciationActivity.EXTRA_LANGUAGE, lang)
            }
            startActivity(intent)
        }

        binding.cardHanziWritingMode.setOnClickListener {
            startActivity(Intent(requireContext(), HanziPracticeActivity::class.java))
        }

        binding.cardFlashcardMode.setOnClickListener {
            val lang = repository.userStats.value.selectedLanguage
            val intent = Intent(requireContext(), FlashcardActivity::class.java).apply {
                putExtra(FlashcardActivity.EXTRA_LANGUAGE, lang)
            }
            startActivity(intent)
        }

        binding.cardQuizMode.setOnClickListener {
            val lang = repository.userStats.value.selectedLanguage
            val intent = Intent(requireContext(), QuizActivity::class.java).apply {
                putExtra(QuizActivity.EXTRA_LANGUAGE, lang)
            }
            startActivity(intent)
        }

        binding.cardSavedWordsMode.setOnClickListener {
            startActivity(Intent(requireContext(), SavedWordsActivity::class.java))
        }
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    override fun bindViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            repository.ensureSeeded()
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    repository.userStats.collect { stats ->
                        val isEn = stats.selectedLanguage == LearningSeedData.LANG_EN
                        binding.btnSwitchLangPractice.text = if (isEn) "🇬🇧 Tiếng Anh" else "🇨🇳 Tiếng Trung"
                        binding.btnSwitchLangPractice.setBackgroundColor(
                            ContextCompat.getColor(requireContext(), if (isEn) R.color.vl_blue else R.color.vl_red)
                        )
                        if (isEn) {
                            binding.tvTipTitle.text = "💡 Mẹo học Tiếng Anh cho người Việt"
                            binding.tvTipBody.text = "• Chú ý âm cuối (ending sounds) như /s/, /t/, /d/, /k/.\n• Luyện nghe tốc độ chậm (🐢) trước, sau đó đọc nhại lại (shadowing) theo tốc độ chuẩn.\n• Học từ vựng kèm câu ví dụ giúp nhớ ngữ cảnh lâu gấp 3 lần."
                        } else {
                            binding.tvTipTitle.text = "💡 Mẹo học Tiếng Trung cho người Việt"
                            binding.tvTipBody.text = "• Tận dụng âm Hán Việt (ví dụ: 医院 = Y viện, 机场 = Cơ trường) để đoán nghĩa cực nhanh!\n• Luyện kỹ 4 thanh điệu Pinyin (ā á ǎ à) vì đổi thanh điệu sẽ đổi hoàn toàn nghĩa.\n• Ôn Flashcard hằng ngày để quen mặt chữ Hán giản thể."
                        }
                    }
                }

                launch {
                    repository.userStats
                        .map { it.selectedLanguage }
                        .flatMapLatest { lang -> repository.observeDueReviewCount(lang) }
                        .collect { dueCount ->
                            binding.tvSrsDueSubtitle.text = if (dueCount > 0) {
                                "Có $dueCount từ đến hạn ôn tập ngay hôm nay theo thuật toán SM-2."
                            } else {
                                "Tuyệt vời! Bạn đã ôn hết từ đến hạn hôm nay 🎉"
                            }
                        }
                }

                launch {
                    repository.userStats
                        .map { it.selectedLanguage }
                        .flatMapLatest { lang -> repository.observeBookmarkedVocabs(lang) }
                        .collect { saved ->
                            binding.tvSavedCountSubtitle.text =
                                "Bạn đang có ${saved.size} từ đã đánh dấu để ôn tập lại."
                        }
                }
            }
        }
    }
}
