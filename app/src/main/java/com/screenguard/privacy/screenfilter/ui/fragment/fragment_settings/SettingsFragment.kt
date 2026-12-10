package com.screenguard.privacy.screenfilter.ui.fragment.fragment_settings

import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.google.android.material.button.MaterialButton
import com.screenguard.privacy.screenfilter.R
import com.screenguard.privacy.screenfilter.base.BaseFragment
import com.screenguard.privacy.screenfilter.base.CommonVM
import com.screenguard.privacy.screenfilter.databinding.FragmentProgressBinding
import com.screenguard.privacy.screenfilter.learning.ai.AiApiKeyDialog
import com.screenguard.privacy.screenfilter.learning.ai.AiPreferences
import com.screenguard.privacy.screenfilter.learning.data.repository.LearningRepository
import com.screenguard.privacy.screenfilter.learning.data.seed.LearningSeedData
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class SettingsFragment : BaseFragment<CommonVM, FragmentProgressBinding>() {

    @Inject
    lateinit var repository: LearningRepository

    override fun createViewModel(): Class<CommonVM> = CommonVM::class.java
    override fun getViewDataBinging(): FragmentProgressBinding = FragmentProgressBinding.inflate(layoutInflater)

    override fun initView() {
        binding.btnGoal5.setOnClickListener { repository.setDailyGoal(5) }
        binding.btnGoal10.setOnClickListener { repository.setDailyGoal(10) }
        binding.btnGoal15.setOnClickListener { repository.setDailyGoal(15) }
        binding.btnGoal20.setOnClickListener { repository.setDailyGoal(20) }

        binding.switchSlowTts.setOnCheckedChangeListener { _, isChecked ->
            repository.setTtsSlowMode(isChecked)
        }

        updateAiKeyButtonLabel()
        binding.btnConfigureGeminiKey.setOnClickListener {
            AiApiKeyDialog.show(requireContext()) {
                updateAiKeyButtonLabel()
            }
        }

        binding.btnResetProgress.setOnClickListener {
            AlertDialog.Builder(requireContext())
                .setTitle("Đặt lại tiến độ?")
                .setMessage("Toàn bộ điểm XP, chuỗi ngày học, từ đã thuộc và lịch sử Quiz sẽ được đặt lại về 0.")
                .setPositiveButton("Đặt lại") { _, _ ->
                    viewLifecycleOwner.lifecycleScope.launch {
                        repository.resetAllProgress()
                        Toast.makeText(requireContext(), "Đã đặt lại tiến độ học.", Toast.LENGTH_SHORT).show()
                    }
                }
                .setNegativeButton("Hủy", null)
                .show()
        }
    }

    override fun bindViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            repository.ensureSeeded()
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    repository.userStats.collect { stats ->
                        binding.tvStatStreak.text = "${stats.streakDays} ngày"
                        binding.tvStatXp.text = "${stats.totalXp} XP"
                        if (binding.switchSlowTts.isChecked != stats.ttsSlowMode) {
                            binding.switchSlowTts.isChecked = stats.ttsSlowMode
                        }
                        updateGoalButtons(stats.dailyGoal)
                    }
                }

                launch {
                    combine(
                        repository.observeTotalLearnedCount(),
                        repository.observeTotalVocabCount()
                    ) { learned, total -> learned to total }
                        .collect { (learned, total) ->
                            binding.tvStatWords.text = "$learned / $total"
                        }
                }

                launch {
                    combine(
                        repository.observeLearnedCount(LearningSeedData.LANG_EN),
                        repository.observeTotalVocabCountByLanguage(LearningSeedData.LANG_EN)
                    ) { learned, total -> learned to total }
                        .collect { (learned, total) ->
                            binding.tvEnLearned.text = "$learned / $total từ"
                            binding.progressEn.max = total.coerceAtLeast(1)
                            binding.progressEn.progress = learned
                        }
                }

                launch {
                    combine(
                        repository.observeLearnedCount(LearningSeedData.LANG_ZH),
                        repository.observeTotalVocabCountByLanguage(LearningSeedData.LANG_ZH)
                    ) { learned, total -> learned to total }
                        .collect { (learned, total) ->
                            binding.tvZhLearned.text = "$learned / $total từ"
                            binding.progressZh.max = total.coerceAtLeast(1)
                            binding.progressZh.progress = learned
                        }
                }

                launch {
                    repository.observeQuizResults().collect { results ->
                        val totalQ = results.sumOf { it.totalQuestions }
                        val totalCorrect = results.sumOf { it.score }
                        val accuracy = if (totalQ > 0) (totalCorrect * 100) / totalQ else 0
                        binding.tvStatAccuracy.text = "$accuracy%"
                    }
                }
            }
        }
    }

    private fun updateGoalButtons(goal: Int) {
        val ctx = requireContext()
        val pairs: List<Pair<MaterialButton, Int>> = listOf(
            binding.btnGoal5 to 5,
            binding.btnGoal10 to 10,
            binding.btnGoal15 to 15,
            binding.btnGoal20 to 20
        )
        pairs.forEach { (btn, value) ->
            val selected = value == goal
            btn.setBackgroundColor(
                ContextCompat.getColor(ctx, if (selected) R.color.vl_green else R.color.vl_surface)
            )
            btn.setTextColor(
                ContextCompat.getColor(ctx, if (selected) R.color.white else R.color.vl_text_primary)
            )
        }
    }

    private fun updateAiKeyButtonLabel() {
        val hasKey = AiPreferences.hasApiKey(requireContext())
        binding.btnConfigureGeminiKey.text = if (hasKey) {
            "✨ Gemini AI: Đã kích hoạt (Chạm để đổi Key)"
        } else {
            "🤖 Cấu hình Gemini AI Key (Camera & Giải thích)"
        }
    }
}
