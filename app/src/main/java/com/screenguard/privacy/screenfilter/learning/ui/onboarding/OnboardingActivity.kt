package com.screenguard.privacy.screenfilter.learning.ui.onboarding

import android.content.Intent
import android.view.View
import androidx.core.content.ContextCompat
import com.google.android.material.button.MaterialButton
import com.screenguard.privacy.screenfilter.R
import com.screenguard.privacy.screenfilter.base.BaseActivity
import com.screenguard.privacy.screenfilter.base.CommonVM
import com.screenguard.privacy.screenfilter.databinding.ActivityOnboardingBinding
import com.screenguard.privacy.screenfilter.learning.data.repository.LearningRepository
import com.screenguard.privacy.screenfilter.learning.data.seed.LearningSeedData
import com.screenguard.privacy.screenfilter.ui.feature.main.MainActivity
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class OnboardingActivity : BaseActivity<CommonVM, ActivityOnboardingBinding>() {

    @Inject
    lateinit var repository: LearningRepository

    private var step = 1
    private var selectedLang = LearningSeedData.LANG_EN
    private var selectedLevelIndex = 1 // 1, 2, 3
    private var selectedGoal = 10

    override fun createViewModel(): Class<CommonVM> = CommonVM::class.java
    override fun getViewDataBinding(): ActivityOnboardingBinding =
        ActivityOnboardingBinding.inflate(layoutInflater)

    override fun initView() {
        binding.btnSkipOnboarding.setOnClickListener {
            finishOnboarding()
        }

        binding.cardPickEn.setOnClickListener {
            selectedLang = LearningSeedData.LANG_EN
            renderStep1()
        }
        binding.cardPickZh.setOnClickListener {
            selectedLang = LearningSeedData.LANG_ZH
            renderStep1()
        }

        binding.btnOnboardLevel1.setOnClickListener {
            selectedLevelIndex = 1
            renderStep2()
        }
        binding.btnOnboardLevel2.setOnClickListener {
            selectedLevelIndex = 2
            renderStep2()
        }
        binding.btnOnboardLevel3.setOnClickListener {
            selectedLevelIndex = 3
            renderStep2()
        }

        binding.btnOnboardGoal5.setOnClickListener {
            selectedGoal = 5
            renderStep3()
        }
        binding.btnOnboardGoal10.setOnClickListener {
            selectedGoal = 10
            renderStep3()
        }
        binding.btnOnboardGoal15.setOnClickListener {
            selectedGoal = 15
            renderStep3()
        }

        binding.btnOnboardNext.setOnClickListener {
            if (step < 3) {
                step++
                renderCurrentStep()
            } else {
                finishOnboarding()
            }
        }

        renderCurrentStep()
    }

    override fun bindViewModel() {
    }

    private fun renderCurrentStep() {
        binding.layoutStep1.visibility = if (step == 1) View.VISIBLE else View.GONE
        binding.layoutStep2.visibility = if (step == 2) View.VISIBLE else View.GONE
        binding.layoutStep3.visibility = if (step == 3) View.VISIBLE else View.GONE
        binding.progressOnboarding.progress = step * 33 + if (step == 3) 1 else 0

        when (step) {
            1 -> {
                binding.tvOnboardEmoji.text = "🌏"
                binding.tvOnboardTitle.text = "Bạn muốn bắt đầu với ngôn ngữ nào?"
                binding.tvOnboardSubtitle.text = "Bạn có thể chuyển đổi qua lại giữa Tiếng Anh và Tiếng Trung bất kỳ lúc nào."
                binding.btnOnboardNext.text = "Tiếp tục"
                renderStep1()
            }
            2 -> {
                val isZh = selectedLang == LearningSeedData.LANG_ZH
                binding.tvOnboardEmoji.text = if (isZh) "🏮" else "🎓"
                binding.tvOnboardTitle.text = if (isZh) {
                    "Trình độ Tiếng Trung hiện tại của bạn?"
                } else {
                    "Trình độ Tiếng Anh hiện tại của bạn?"
                }
                binding.tvOnboardSubtitle.text = "App sẽ hiển thị sẵn đúng các bài học phù hợp nhất với trình độ của bạn."
                binding.btnOnboardLevel1.text = if (isZh) "🌱 Mới bắt đầu từ số 0 (HSK 1)" else "🌱 Mới bắt đầu (A1 Cơ bản)"
                binding.btnOnboardLevel2.text = if (isZh) "🚀 Đã biết cơ bản (HSK 2)" else "🚀 Đã biết cơ bản (A2 Sơ trung)"
                binding.btnOnboardLevel3.text = if (isZh) "🏆 Giao tiếp trung cấp (HSK 3)" else "🏆 Giao tiếp trung cấp (B1 Trung cấp)"
                binding.btnOnboardNext.text = "Tiếp tục"
                renderStep2()
            }
            3 -> {
                binding.tvOnboardEmoji.text = "🎯"
                binding.tvOnboardTitle.text = "Chọn mục tiêu học mỗi ngày"
                binding.tvOnboardSubtitle.text = "Chỉ 5–10 phút mỗi ngày giúp bạn duy trì chuỗi Streak và nhớ từ cực lâu."
                binding.btnOnboardNext.text = "Bắt đầu học ngay 🚀"
                renderStep3()
            }
        }
    }

    private fun renderStep1() {
        val isEn = selectedLang == LearningSeedData.LANG_EN
        binding.cardPickEn.strokeColor = ContextCompat.getColor(this, if (isEn) R.color.vl_blue else R.color.vl_border)
        binding.cardPickZh.strokeColor = ContextCompat.getColor(this, if (!isEn) R.color.vl_red else R.color.vl_border)
    }

    private fun renderStep2() {
        val pairs: List<Pair<MaterialButton, Int>> = listOf(
            binding.btnOnboardLevel1 to 1,
            binding.btnOnboardLevel2 to 2,
            binding.btnOnboardLevel3 to 3
        )
        pairs.forEach { (btn, idx) ->
            val active = idx == selectedLevelIndex
            btn.setBackgroundColor(ContextCompat.getColor(this, if (active) R.color.vl_green_soft else R.color.vl_surface))
            btn.setTextColor(ContextCompat.getColor(this, if (active) R.color.vl_green_dark else R.color.vl_text_primary))
        }
    }

    private fun renderStep3() {
        val pairs: List<Pair<MaterialButton, Int>> = listOf(
            binding.btnOnboardGoal5 to 5,
            binding.btnOnboardGoal10 to 10,
            binding.btnOnboardGoal15 to 15
        )
        pairs.forEach { (btn, goal) ->
            val active = goal == selectedGoal
            btn.setBackgroundColor(ContextCompat.getColor(this, if (active) R.color.vl_green_soft else R.color.vl_surface))
            btn.setTextColor(ContextCompat.getColor(this, if (active) R.color.vl_green_dark else R.color.vl_text_primary))
        }
    }

    private fun finishOnboarding() {
        val isZh = selectedLang == LearningSeedData.LANG_ZH
        val levelCode = when (selectedLevelIndex) {
            1 -> if (isZh) "HSK1" else "A1"
            2 -> if (isZh) "HSK2" else "A2"
            else -> if (isZh) "HSK3" else "B1"
        }
        repository.setSelectedLanguage(selectedLang)
        repository.setSelectedLevel(selectedLang, levelCode)
        repository.setDailyGoal(selectedGoal)
        OnboardingPreferences.setCompleted(this, true)

        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }
}
