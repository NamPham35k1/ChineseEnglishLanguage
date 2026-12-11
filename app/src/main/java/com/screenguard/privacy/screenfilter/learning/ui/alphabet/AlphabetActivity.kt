package com.screenguard.privacy.screenfilter.learning.ui.alphabet

import android.view.View
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.GridLayoutManager
import com.google.android.material.button.MaterialButton
import com.screenguard.privacy.screenfilter.R
import com.screenguard.privacy.screenfilter.base.BaseActivity
import com.screenguard.privacy.screenfilter.base.CommonVM
import com.screenguard.privacy.screenfilter.databinding.ActivityAlphabetBinding
import com.screenguard.privacy.screenfilter.learning.data.repository.LearningRepository
import com.screenguard.privacy.screenfilter.learning.data.seed.LearningSeedData
import com.screenguard.privacy.screenfilter.learning.tts.TtsManager
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class AlphabetActivity : BaseActivity<CommonVM, ActivityAlphabetBinding>() {

    companion object {
        const val EXTRA_LANGUAGE = "extra_language"
    }

    @Inject
    lateinit var repository: LearningRepository

    @Inject
    lateinit var ttsManager: TtsManager

    private lateinit var adapter: AlphabetAdapter
    private var selectedLang = LearningSeedData.LANG_ZH
    private var zhSubTab = 0 // 0 = Tones, 1 = Initials, 2 = Finals
    private var currentSelectedItem: AlphabetItem? = null

    override fun createViewModel(): Class<CommonVM> = CommonVM::class.java
    override fun getViewDataBinding(): ActivityAlphabetBinding =
        ActivityAlphabetBinding.inflate(layoutInflater)

    override fun initView() {
        selectedLang = intent.getStringExtra(EXTRA_LANGUAGE)
            ?: repository.userStats.value.selectedLanguage

        adapter = AlphabetAdapter { item, _ ->
            showDetail(item)
            ttsManager.speak(item.speakText, item.language, false)
        }

        binding.rvAlphabetGrid.adapter = adapter

        binding.btnAlphaZh.setOnClickListener {
            selectedLang = LearningSeedData.LANG_ZH
            renderTab()
        }

        binding.btnAlphaEn.setOnClickListener {
            selectedLang = LearningSeedData.LANG_EN
            renderTab()
        }

        binding.btnTabTones.setOnClickListener {
            zhSubTab = 0
            renderTab()
        }
        binding.btnTabInitials.setOnClickListener {
            zhSubTab = 1
            renderTab()
        }
        binding.btnTabFinals.setOnClickListener {
            zhSubTab = 2
            renderTab()
        }

        binding.btnDetailSpeak.setOnClickListener {
            currentSelectedItem?.let { ttsManager.speak(it.speakText, it.language, false) }
        }
        binding.btnDetailSpeakSlow.setOnClickListener {
            currentSelectedItem?.let { ttsManager.speak(it.speakText, it.language, true) }
        }

        renderTab()
    }

    override fun bindViewModel() {
    }

    private fun renderTab() {
        val isZh = selectedLang == LearningSeedData.LANG_ZH

        binding.btnAlphaZh.setBackgroundColor(
            ContextCompat.getColor(this, if (isZh) R.color.vl_red else R.color.vl_surface_alt)
        )
        binding.btnAlphaZh.setTextColor(
            ContextCompat.getColor(this, if (isZh) R.color.white else R.color.vl_text_secondary)
        )
        binding.btnAlphaEn.setBackgroundColor(
            ContextCompat.getColor(this, if (!isZh) R.color.vl_blue else R.color.vl_surface_alt)
        )
        binding.btnAlphaEn.setTextColor(
            ContextCompat.getColor(this, if (!isZh) R.color.white else R.color.vl_text_secondary)
        )

        binding.layoutZhSubTabs.visibility = if (isZh) View.VISIBLE else View.GONE

        if (isZh) {
            val tabs: List<Pair<MaterialButton, Int>> = listOf(
                binding.btnTabTones to 0,
                binding.btnTabInitials to 1,
                binding.btnTabFinals to 2
            )
            tabs.forEach { (btn, idx) ->
                val active = idx == zhSubTab
                btn.setBackgroundColor(
                    ContextCompat.getColor(this, if (active) R.color.vl_green else R.color.vl_surface)
                )
                btn.setTextColor(
                    ContextCompat.getColor(this, if (active) R.color.white else R.color.vl_text_primary)
                )
            }
        }

        val list = if (!isZh) {
            AlphabetData.englishLetters
        } else {
            when (zhSubTab) {
                0 -> AlphabetData.chineseTones
                1 -> AlphabetData.chineseInitials
                else -> AlphabetData.chineseFinals
            }
        }

        val spanCount = if (isZh && zhSubTab == 0) 2 else 3
        binding.rvAlphabetGrid.layoutManager = GridLayoutManager(this, spanCount)
        adapter.submitList(list, 0)
        list.firstOrNull()?.let { showDetail(it) }
    }

    private fun showDetail(item: AlphabetItem) {
        currentSelectedItem = item
        binding.tvDetailSymbol.text = "${item.symbol}  •  ${item.phonetic}"
        binding.tvDetailExample.text = "Ví dụ: ${item.example}"
        binding.tvDetailGuide.text = "💡 Cách đọc: ${item.viGuide}"
    }
}
