package com.screenguard.privacy.screenfilter.ui.fragment.fragment_home

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.button.MaterialButton
import com.screenguard.privacy.screenfilter.R
import com.screenguard.privacy.screenfilter.base.BaseFragment
import com.screenguard.privacy.screenfilter.base.CommonVM
import com.screenguard.privacy.screenfilter.databinding.FragmentHomeBinding
import com.screenguard.privacy.screenfilter.learning.data.entity.TopicWithProgress
import com.screenguard.privacy.screenfilter.learning.data.repository.LearningRepository
import com.screenguard.privacy.screenfilter.learning.data.seed.LearningSeedData
import com.screenguard.privacy.screenfilter.learning.reminder.ReminderPreferences
import com.screenguard.privacy.screenfilter.learning.reminder.ReminderSetupDialog
import com.screenguard.privacy.screenfilter.learning.theme.ThemePreferences
import com.screenguard.privacy.screenfilter.learning.ui.alphabet.AlphabetActivity
import com.screenguard.privacy.screenfilter.learning.ui.flashcard.FlashcardActivity
import com.screenguard.privacy.screenfilter.learning.ui.home.TopicAdapter
import com.screenguard.privacy.screenfilter.learning.ui.lesson.LessonDetailActivity
import com.screenguard.privacy.screenfilter.learning.ui.quiz.QuizActivity
import com.screenguard.privacy.screenfilter.learning.ui.search.SearchActivity
import com.screenguard.privacy.screenfilter.learning.ui.snap.SnapLearnActivity
import com.screenguard.privacy.screenfilter.learning.widget.StudyReminderWidgetProvider
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class HomeFragment : BaseFragment<CommonVM, FragmentHomeBinding>() {

    @Inject
    lateinit var repository: LearningRepository

    private lateinit var topicAdapter: TopicAdapter
    private var allLanguageTopics: List<TopicWithProgress> = emptyList()
    private var pendingAfterNotifPermission: (() -> Unit)? = null

    private val requestNotifPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            pendingAfterNotifPermission?.invoke()
        } else {
            Toast.makeText(
                requireContext(),
                "Cần cấp quyền Thông báo để nhận nhắc nhở học theo khung giờ.",
                Toast.LENGTH_LONG
            ).show()
        }
        pendingAfterNotifPermission = null
    }

    override fun createViewModel(): Class<CommonVM> = CommonVM::class.java
    override fun getViewDataBinging(): FragmentHomeBinding = FragmentHomeBinding.inflate(layoutInflater)

    override fun initView() {
        topicAdapter = TopicAdapter { topicWithProgress ->
            val intent = Intent(requireContext(), LessonDetailActivity::class.java).apply {
                putExtra(LessonDetailActivity.EXTRA_TOPIC_ID, topicWithProgress.topic.id)
            }
            startActivity(intent)
        }

        binding.rvTopics.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = topicAdapter
        }

        binding.tvQuickThemeIcon.text = if (ThemePreferences.isCurrentlyDark(requireContext())) "☀️" else "🌙"
        binding.btnQuickThemeToggle.setOnClickListener {
            ThemePreferences.toggleLightDark(requireContext())
        }

        binding.cardHomeSearch.setOnClickListener {
            startActivity(Intent(requireContext(), SearchActivity::class.java))
        }

        binding.btnLangEn.setOnClickListener {
            repository.setSelectedLanguage(LearningSeedData.LANG_EN)
        }

        binding.btnLangZh.setOnClickListener {
            repository.setSelectedLanguage(LearningSeedData.LANG_ZH)
        }

        binding.btnQuickFlashcard.setOnClickListener {
            val lang = repository.userStats.value.selectedLanguage
            val intent = Intent(requireContext(), FlashcardActivity::class.java).apply {
                putExtra(FlashcardActivity.EXTRA_LANGUAGE, lang)
                putExtra(FlashcardActivity.EXTRA_SRS_MODE, true)
            }
            startActivity(intent)
        }

        binding.btnQuickQuiz.setOnClickListener {
            val stats = repository.userStats.value
            val intent = Intent(requireContext(), QuizActivity::class.java).apply {
                putExtra(QuizActivity.EXTRA_LANGUAGE, stats.selectedLanguage)
                putExtra(QuizActivity.EXTRA_LEVEL_CODE, stats.currentSelectedLevel())
            }
            startActivity(intent)
        }

        binding.btnQuickAiCamera.setOnClickListener {
            startActivity(Intent(requireContext(), SnapLearnActivity::class.java))
        }

        // Level filter click listeners
        binding.btnLevelAll.setOnClickListener { selectLevel("ALL") }
        binding.btnLevel1.setOnClickListener {
            val lang = repository.userStats.value.selectedLanguage
            selectLevel(if (lang == LearningSeedData.LANG_ZH) "HSK1" else "A1")
        }
        binding.btnLevel2.setOnClickListener {
            val lang = repository.userStats.value.selectedLanguage
            selectLevel(if (lang == LearningSeedData.LANG_ZH) "HSK2" else "A2")
        }
        binding.btnLevel3.setOnClickListener {
            val lang = repository.userStats.value.selectedLanguage
            selectLevel(if (lang == LearningSeedData.LANG_ZH) "HSK3" else "B1")
        }

        binding.btnLevelQuiz.setOnClickListener {
            val stats = repository.userStats.value
            val intent = Intent(requireContext(), QuizActivity::class.java).apply {
                putExtra(QuizActivity.EXTRA_LANGUAGE, stats.selectedLanguage)
                putExtra(QuizActivity.EXTRA_LEVEL_CODE, stats.currentSelectedLevel())
            }
            startActivity(intent)
        }

        val openReminderSetup = {
            ReminderSetupDialog.show(requireContext()) { onGranted ->
                ensureNotificationPermission(onGranted)
            }
        }
        binding.cardHomeReminder.setOnClickListener { openReminderSetup() }
        binding.btnConfigureReminder.setOnClickListener { openReminderSetup() }

        binding.cardHomeAlphabet.setOnClickListener {
            val lang = repository.userStats.value.selectedLanguage
            val intent = Intent(requireContext(), AlphabetActivity::class.java).apply {
                putExtra(AlphabetActivity.EXTRA_LANGUAGE, lang)
            }
            startActivity(intent)
        }

        if (requireActivity().intent?.getBooleanExtra(StudyReminderWidgetProvider.EXTRA_OPEN_REMINDER_DIALOG, false) == true) {
            requireActivity().intent?.removeExtra(StudyReminderWidgetProvider.EXTRA_OPEN_REMINDER_DIALOG)
            openReminderSetup()
        }
    }

    private fun selectLevel(levelCode: String) {
        val lang = repository.userStats.value.selectedLanguage
        repository.setSelectedLevel(lang, levelCode)
    }

    private fun ensureNotificationPermission(onGranted: () -> Unit) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            val granted = ContextCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
            if (granted) {
                onGranted()
            } else {
                pendingAfterNotifPermission = onGranted
                requestNotifPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        } else {
            onGranted()
        }
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    override fun bindViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            repository.ensureSeeded()
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    repository.userStats.collect { stats ->
                        binding.tvStreak.text = "🔥 ${stats.streakDays}"
                        binding.tvXp.text = "⭐ ${stats.totalXp} XP"
                        binding.tvDailyGoalCount.text = "${stats.todayLearnedCount} / ${stats.dailyGoal} từ"
                        val progress = if (stats.dailyGoal > 0) {
                            ((stats.todayLearnedCount * 100) / stats.dailyGoal).coerceIn(0, 100)
                        } else 0
                        binding.progressDaily.progress = progress
                        binding.tvDailyMotivation.text = when {
                            stats.todayLearnedCount >= stats.dailyGoal -> "Tuyệt vời! Bạn đã hoàn thành mục tiêu hôm nay 🎉"
                            stats.todayLearnedCount > 0 -> "Cố lên! Chỉ còn ${stats.dailyGoal - stats.todayLearnedCount} từ nữa thôi!"
                            else -> "Học đều đặn mỗi ngày để giữ chuỗi streak nhé!"
                        }
                        updateLanguageButtons(stats.selectedLanguage)
                        updateLevelButtons(stats.selectedLanguage, stats.currentSelectedLevel())
                        applyTopicFilter(stats.currentSelectedLevel())
                    }
                }

                launch {
                    ReminderPreferences.observeConfig(requireContext()).collect { config ->
                        if (config.enabled) {
                            binding.tvHomeReminderTitle.text = "Nhắc học lúc ${config.formattedTime()} (${config.slotLabel()})"
                            binding.tvHomeReminderStatus.text = "Đang bật • ${config.languageLabel()} • Widget đã đồng bộ"
                            binding.btnConfigureReminder.text = "Đổi giờ"
                        } else {
                            binding.tvHomeReminderTitle.text = "Nhắc học theo khung giờ"
                            binding.tvHomeReminderStatus.text = "Chưa bật • Chạm để đặt giờ & ghim Widget"
                            binding.btnConfigureReminder.text = "Cài giờ"
                        }
                    }
                }

                launch {
                    repository.userStats
                        .map { it.selectedLanguage }
                        .flatMapLatest { lang -> repository.observeTopicsWithProgress(lang) }
                        .collect { topics ->
                            allLanguageTopics = topics
                            applyTopicFilter(repository.userStats.value.currentSelectedLevel())
                        }
                }
            }
        }
    }

    private fun applyTopicFilter(levelCode: String) {
        val filtered = if (levelCode == "ALL") {
            allLanguageTopics
        } else {
            allLanguageTopics.filter { it.topic.levelCode == levelCode }
        }
        topicAdapter.submitList(filtered)
        val learned = filtered.sumOf { it.learnedWords }
        val total = filtered.sumOf { it.totalWords }
        binding.tvLearnedSummary.text = "$learned/$total từ đã thuộc"
    }

    private fun updateLevelButtons(language: String, selectedLevel: String) {
        val ctx = requireContext()
        val isZh = language == LearningSeedData.LANG_ZH

        binding.btnLevel1.text = if (isZh) "🌱 HSK 1" else "🌱 A1 Cơ bản"
        binding.btnLevel2.text = if (isZh) "🚀 HSK 2" else "🚀 A2 Sơ trung"
        binding.btnLevel3.text = if (isZh) "🏆 HSK 3" else "🏆 B1 Trung cấp"

        val pairs: List<Triple<MaterialButton, String, Int>> = listOf(
            Triple(binding.btnLevelAll, "ALL", R.color.vl_text_primary),
            Triple(binding.btnLevel1, if (isZh) "HSK1" else "A1", R.color.vl_green),
            Triple(binding.btnLevel2, if (isZh) "HSK2" else "A2", R.color.vl_blue),
            Triple(binding.btnLevel3, if (isZh) "HSK3" else "B1", R.color.vl_purple)
        )

        pairs.forEach { (btn, code, activeColorRes) ->
            val active = code == selectedLevel
            btn.setBackgroundColor(
                ContextCompat.getColor(ctx, if (active) activeColorRes else R.color.vl_surface)
            )
            btn.setTextColor(
                ContextCompat.getColor(ctx, if (active) R.color.white else R.color.vl_text_primary)
            )
        }

        binding.tvLevelDescription.text = when (selectedLevel) {
            "A1" -> "A1 Cơ bản: Nền tảng giao tiếp hằng ngày cho người mới bắt đầu."
            "A2" -> "A2 Sơ trung cấp: Tự tin du lịch, mua sắm, công việc & sức khỏe."
            "B1" -> "B1 Trung cấp: Thảo luận quan điểm, công nghệ AI & đàm phán."
            "HSK1" -> "HSK 1 Nhập môn: Chào hỏi, ăn uống, thời gian & gia đình (150 từ chuẩn)."
            "HSK2" -> "HSK 2 Sơ cấp: Giao tiếp du lịch, mua sắm, công việc & sức khỏe."
            "HSK3" -> "HSK 3 Trung cấp: Diễn đạt quan điểm, văn hóa & công nghệ hiện đại."
            else -> if (isZh) {
                "Toàn bộ lộ trình Tiếng Trung từ HSK 1 → HSK 3. Chọn cấp độ phù hợp với bạn!"
            } else {
                "Toàn bộ lộ trình Tiếng Anh từ A1 → B1. Chọn cấp độ phù hợp với bạn!"
            }
        }
    }

    private fun updateLanguageButtons(selectedLang: String) {
        val isEn = selectedLang == LearningSeedData.LANG_EN
        val ctx = requireContext()

        binding.tvTopicsHeading.text = if (isEn) "Lộ trình Tiếng Anh" else "Lộ trình Tiếng Trung"

        binding.btnLangEn.apply {
            setBackgroundColor(
                ContextCompat.getColor(ctx, if (isEn) R.color.vl_blue else R.color.transparent)
            )
            setTextColor(
                ContextCompat.getColor(ctx, if (isEn) R.color.white else R.color.vl_text_secondary)
            )
        }

        binding.btnLangZh.apply {
            setBackgroundColor(
                ContextCompat.getColor(ctx, if (!isEn) R.color.vl_red else R.color.transparent)
            )
            setTextColor(
                ContextCompat.getColor(ctx, if (!isEn) R.color.white else R.color.vl_text_secondary)
            )
        }
    }
}
