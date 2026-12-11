package com.screenguard.privacy.screenfilter.learning.ui.hanzi

import android.view.View
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import com.google.android.material.button.MaterialButton
import com.screenguard.privacy.screenfilter.R
import com.screenguard.privacy.screenfilter.base.BaseActivity
import com.screenguard.privacy.screenfilter.base.CommonVM
import com.screenguard.privacy.screenfilter.databinding.ActivityHanziPracticeBinding
import com.screenguard.privacy.screenfilter.learning.data.entity.VocabEntity
import com.screenguard.privacy.screenfilter.learning.data.repository.LearningPreferences
import com.screenguard.privacy.screenfilter.learning.data.repository.LearningRepository
import com.screenguard.privacy.screenfilter.learning.data.seed.LearningSeedData
import com.screenguard.privacy.screenfilter.learning.tts.TtsManager
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class HanziPracticeActivity : BaseActivity<CommonVM, ActivityHanziPracticeBinding>() {

    @Inject
    lateinit var repository: LearningRepository

    @Inject
    lateinit var learningPreferences: LearningPreferences

    @Inject
    lateinit var ttsManager: TtsManager

    private var isZeroMode = true
    private val beginnerList = HanziBeginnerData.items
    private var beginnerIndex = 0

    private var hskVocabs: List<VocabEntity> = emptyList()
    private var hskIndex = 0
    private var currentChars: List<String> = emptyList()
    private var selectedCharIndex = 0

    override fun createViewModel(): Class<CommonVM> = CommonVM::class.java
    override fun getViewDataBinding(): ActivityHanziPracticeBinding =
        ActivityHanziPracticeBinding.inflate(layoutInflater)

    override fun initView() {
        binding.hanziCanvas.onStrokeCountChanged = { count ->
            if (isZeroMode) {
                val targetStrokes = beginnerList.getOrNull(beginnerIndex)?.strokeCount ?: 0
                binding.tvStrokeInfo.text = "Số nét đã viết: $count / $targetStrokes nét chuẩn"
            } else {
                binding.tvStrokeInfo.text = "Số nét đã viết: $count • Dùng ngón tay viết theo ô chữ điền"
            }
        }

        binding.btnModeZero.setOnClickListener {
            if (!isZeroMode) {
                isZeroMode = true
                updateModeUi()
                renderCurrent()
            }
        }

        binding.btnModeHsk.setOnClickListener {
            if (isZeroMode) {
                isZeroMode = false
                updateModeUi()
                renderCurrent()
            }
        }

        binding.btnQuickHanziQuiz.setOnClickListener {
            showQuickRecognitionQuiz()
        }

        binding.btnHanziSpeak.setOnClickListener {
            if (isZeroMode) {
                beginnerList.getOrNull(beginnerIndex)?.let { item ->
                    ttsManager.speak(item.char, LearningSeedData.LANG_ZH, false)
                }
            } else {
                hskVocabs.getOrNull(hskIndex)?.let { vocab ->
                    ttsManager.speak(vocab.word, LearningSeedData.LANG_ZH, false)
                }
            }
        }

        binding.btnHanziUndo.setOnClickListener { binding.hanziCanvas.undoStroke() }
        binding.btnHanziClear.setOnClickListener { binding.hanziCanvas.clearCanvas() }

        binding.btnToggleTemplate.setOnClickListener {
            val next = !binding.hanziCanvas.showTemplate
            binding.hanziCanvas.showTemplate = next
            binding.btnToggleTemplate.text = if (next) "👁️ Ẩn mẫu" else "👁️ Hiện mẫu"
        }

        binding.btnHanziPrev.setOnClickListener {
            if (isZeroMode) {
                if (beginnerIndex > 0) {
                    beginnerIndex--
                    renderCurrent()
                }
            } else {
                if (hskIndex > 0) {
                    hskIndex--
                    renderCurrent()
                }
            }
        }

        binding.btnHanziDoneNext.setOnClickListener {
            if (binding.hanziCanvas.getStrokeCount() > 0) {
                learningPreferences.recordLearningActivity(xpGain = 10, wordsLearnedDelta = 0)
                Toast.makeText(this, "Tuyệt vời! +10 XP luyện viết chữ Hán ✍️", Toast.LENGTH_SHORT).show()
            }

            if (isZeroMode) {
                beginnerIndex = (beginnerIndex + 1) % beginnerList.size
                renderCurrent()
            } else {
                if (selectedCharIndex + 1 < currentChars.size) {
                    selectedCharIndex++
                    selectHskCharacter(selectedCharIndex)
                } else if (hskVocabs.isNotEmpty()) {
                    hskIndex = (hskIndex + 1) % hskVocabs.size
                    renderCurrent()
                }
            }
        }

        updateModeUi()
        renderCurrent()
    }

    override fun bindViewModel() {
        lifecycleScope.launch {
            val selectedLevel = repository.userStats.value.selectedLevelZh
            hskVocabs = repository.getVocabsByLevel(LearningSeedData.LANG_ZH, selectedLevel)
                .ifEmpty { repository.getVocabsByLanguage(LearningSeedData.LANG_ZH) }
            if (!isZeroMode) {
                renderCurrent()
            }
        }
    }

    private fun updateModeUi() {
        binding.btnModeZero.setBackgroundColor(
            ContextCompat.getColor(this, if (isZeroMode) R.color.vl_green else R.color.vl_surface_alt)
        )
        binding.btnModeZero.setTextColor(
            ContextCompat.getColor(this, if (isZeroMode) R.color.white else R.color.vl_text_secondary)
        )
        binding.btnModeHsk.setBackgroundColor(
            ContextCompat.getColor(this, if (!isZeroMode) R.color.vl_red else R.color.vl_surface_alt)
        )
        binding.btnModeHsk.setTextColor(
            ContextCompat.getColor(this, if (!isZeroMode) R.color.white else R.color.vl_text_secondary)
        )
    }

    private fun renderCurrent() {
        if (isZeroMode) {
            renderBeginnerItem()
        } else {
            renderHskWord()
        }
    }

    private fun renderBeginnerItem() {
        val item = beginnerList.getOrNull(beginnerIndex) ?: return
        binding.tvHanziEmoji.visibility = View.VISIBLE
        binding.tvHanziEmoji.text = item.emoji
        binding.tvHanziCounter.text = "${beginnerIndex + 1} / ${beginnerList.size}"
        binding.tvHanziWord.text = "${item.char}  (${item.pinyin})"
        binding.tvHanziMeaning.text = "Hán Việt: ${item.hanViet} • Nghĩa: ${item.meaningVi}"

        binding.layoutBeginnerGuide.visibility = View.VISIBLE
        binding.tvStrokeOrderGuide.text = "✍️ ${item.strokeOrderVi}"
        binding.tvVisualStory.text = "💡 ${item.visualStoryVi}"
        binding.tvCompoundWords.text = "🔗 Từ ghép: ${item.compoundExample}"

        binding.layoutCharSelector.visibility = View.GONE
        binding.hanziCanvas.templateChar = item.char
        binding.tvStrokeInfo.text = "Số nét đã viết: 0 / ${item.strokeCount} nét chuẩn"
        binding.btnHanziPrev.isEnabled = beginnerIndex > 0
        binding.btnHanziDoneNext.text = "✅ Viết xong → Chữ tiếp (+10 XP)"
    }

    private fun renderHskWord() {
        val vocab = hskVocabs.getOrNull(hskIndex) ?: return
        binding.tvHanziEmoji.visibility = View.GONE
        binding.layoutBeginnerGuide.visibility = View.GONE
        binding.layoutCharSelector.visibility = View.VISIBLE

        binding.tvHanziCounter.text = "${hskIndex + 1} / ${hskVocabs.size}"
        binding.tvHanziWord.text = "${vocab.word}  (${vocab.phonetic})"
        val hv = if (vocab.hanViet.isNotBlank()) "Hán Việt: ${vocab.hanViet} • " else ""
        binding.tvHanziMeaning.text = "${hv}Nghĩa: ${vocab.meaningVi}"
        binding.btnHanziPrev.isEnabled = hskIndex > 0

        currentChars = vocab.word.filter { !it.isWhitespace() }.map { it.toString() }
        selectedCharIndex = 0
        rebuildCharButtons()
        selectHskCharacter(0)
    }

    private fun rebuildCharButtons() {
        binding.layoutCharSelector.removeAllViews()
        val density = resources.displayMetrics.density
        val marginPx = (6 * density).toInt()
        val sizePx = (44 * density).toInt()

        currentChars.forEachIndexed { idx, ch ->
            val btn = MaterialButton(this).apply {
                text = ch
                textSize = 18f
                insetTop = 0
                insetBottom = 0
                setPadding(0, 0, 0, 0)
                cornerRadius = (12 * density).toInt()
                layoutParams = LinearLayout.LayoutParams(sizePx, sizePx).apply {
                    marginEnd = marginPx
                }
                setOnClickListener {
                    selectedCharIndex = idx
                    selectHskCharacter(idx)
                }
            }
            binding.layoutCharSelector.addView(btn)
        }
    }

    private fun selectHskCharacter(index: Int) {
        val ch = currentChars.getOrNull(index) ?: return
        binding.hanziCanvas.templateChar = ch
        for (i in 0 until binding.layoutCharSelector.childCount) {
            val btn = binding.layoutCharSelector.getChildAt(i) as? MaterialButton ?: continue
            val active = i == index
            btn.setBackgroundColor(
                ContextCompat.getColor(this, if (active) R.color.vl_red else R.color.vl_surface)
            )
            btn.setTextColor(
                ContextCompat.getColor(this, if (active) R.color.white else R.color.vl_text_primary)
            )
        }
        binding.btnHanziDoneNext.text = if (index + 1 < currentChars.size) {
            "✅ Xong chữ \"$ch\" → Chữ tiếp"
        } else {
            "✅ Viết xong (+10 XP)"
        }
    }

    private fun showQuickRecognitionQuiz() {
        val target = beginnerList.random()
        val distractors = beginnerList.filter { it.char != target.char }.shuffled().take(3)
        val options = (distractors + target).shuffled()
        val optionLabels = options.map { "${it.emoji}  ${it.meaningVi} (${it.hanViet})" }.toTypedArray()
        val correctIdx = options.indexOfFirst { it.char == target.char }

        ttsManager.speak(target.char, LearningSeedData.LANG_ZH, false)

        AlertDialog.Builder(this)
            .setTitle("🎯 Chữ 「 ${target.char} 」 nghĩa là gì?")
            .setItems(optionLabels) { _, which ->
                if (which == correctIdx) {
                    learningPreferences.recordLearningActivity(xpGain = 10, wordsLearnedDelta = 0)
                    Toast.makeText(
                        this,
                        "Chính xác! 🎉 ${target.char} (${target.pinyin}) = ${target.meaningVi} (+10 XP)",
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    Toast.makeText(
                        this,
                        "Chưa đúng 😅 ${target.char} (${target.pinyin} • ${target.hanViet}) = ${target.meaningVi}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
            .setNeutralButton("Câu khác") { _, _ -> showQuickRecognitionQuiz() }
            .setNegativeButton("Đóng", null)
            .show()
    }
}
