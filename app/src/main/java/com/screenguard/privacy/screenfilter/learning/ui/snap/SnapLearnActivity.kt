package com.screenguard.privacy.screenfilter.learning.ui.snap

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.view.View
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.lifecycle.lifecycleScope
import com.screenguard.privacy.screenfilter.base.BaseActivity
import com.screenguard.privacy.screenfilter.base.CommonVM
import com.screenguard.privacy.screenfilter.databinding.ActivitySnapLearnBinding
import com.screenguard.privacy.screenfilter.learning.ai.AiApiKeyDialog
import com.screenguard.privacy.screenfilter.learning.ai.AiPreferences
import com.screenguard.privacy.screenfilter.learning.ai.GeminiAiService
import com.screenguard.privacy.screenfilter.learning.ai.SnapLearnResult
import com.screenguard.privacy.screenfilter.learning.data.entity.VocabEntity
import com.screenguard.privacy.screenfilter.learning.data.repository.LearningRepository
import com.screenguard.privacy.screenfilter.learning.data.seed.LearningSeedData
import com.screenguard.privacy.screenfilter.learning.tts.TtsManager
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class SnapLearnActivity : BaseActivity<CommonVM, ActivitySnapLearnBinding>() {

    @Inject
    lateinit var repository: LearningRepository

    @Inject
    lateinit var ttsManager: TtsManager

    private var currentResult: SnapLearnResult? = null

    private val takePictureLauncher = registerForActivityResult(
        ActivityResultContracts.TakePicturePreview()
    ) { bitmap: Bitmap? ->
        if (bitmap != null) {
            onBitmapReady(bitmap)
        }
    }

    private val pickImageLauncher = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        if (uri != null) {
            try {
                contentResolver.openInputStream(uri)?.use { stream ->
                    val bitmap = BitmapFactory.decodeStream(stream)
                    if (bitmap != null) {
                        onBitmapReady(bitmap)
                    }
                }
            } catch (_: Exception) {
                Toast.makeText(this, "Không thể đọc ảnh đã chọn.", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun createViewModel(): Class<CommonVM> = CommonVM::class.java
    override fun getViewDataBinding(): ActivitySnapLearnBinding =
        ActivitySnapLearnBinding.inflate(layoutInflater)

    override fun initView() {
        updateKeyBadge()

        binding.btnSnapApiKey.setOnClickListener {
            AiApiKeyDialog.show(this) { updateKeyBadge() }
        }

        binding.btnTakePhoto.setOnClickListener {
            try {
                takePictureLauncher.launch(null)
            } catch (_: Exception) {
                Toast.makeText(this, "Thiết bị không hỗ trợ chụp ảnh trực tiếp.", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnPickGallery.setOnClickListener {
            pickImageLauncher.launch("image/*")
        }

        binding.btnAnalyzeText.setOnClickListener {
            val query = binding.etSnapQuery.text.toString().trim()
            if (query.isBlank()) {
                Toast.makeText(this, "Hãy nhập từ hoặc cụm từ cần phân tích.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            runTextAnalysis(query)
        }

        binding.btnSnapSpeakEn.setOnClickListener {
            currentResult?.let {
                if (it.wordEn.isNotBlank()) ttsManager.speak(it.wordEn, LearningSeedData.LANG_EN, false)
            }
        }

        binding.btnSnapSpeakZh.setOnClickListener {
            currentResult?.let {
                if (it.wordZh.isNotBlank()) ttsManager.speak(it.wordZh, LearningSeedData.LANG_ZH, false)
            }
        }

        binding.btnSaveSnapEn.setOnClickListener {
            saveResultToNotebook(LearningSeedData.LANG_EN)
        }

        binding.btnSaveSnapZh.setOnClickListener {
            saveResultToNotebook(LearningSeedData.LANG_ZH)
        }
    }

    override fun bindViewModel() {
    }

    private fun updateKeyBadge() {
        val hasKey = AiPreferences.hasApiKey(this)
        binding.btnSnapApiKey.text = if (hasKey) "✨ Gemini AI" else "⚙️ Cài AI Key"
    }

    private fun onBitmapReady(bitmap: Bitmap) {
        binding.layoutPhotoPlaceholder.visibility = View.GONE
        binding.ivPreviewPhoto.visibility = View.VISIBLE
        binding.ivPreviewPhoto.setImageBitmap(bitmap)

        binding.layoutSnapLoading.visibility = View.VISIBLE
        binding.cardSnapResult.visibility = View.GONE

        lifecycleScope.launch {
            val result = GeminiAiService.analyzeImage(this@SnapLearnActivity, bitmap)
            showResult(result)
        }
    }

    private fun runTextAnalysis(query: String) {
        binding.layoutSnapLoading.visibility = View.VISIBLE
        binding.cardSnapResult.visibility = View.GONE

        lifecycleScope.launch {
            val result = GeminiAiService.analyzeTextQuery(this@SnapLearnActivity, query)
            showResult(result)
        }
    }

    private fun showResult(result: SnapLearnResult) {
        currentResult = result
        binding.layoutSnapLoading.visibility = View.GONE
        binding.cardSnapResult.visibility = View.VISIBLE

        val badgePrefix = if (result.poweredByGemini) "✨ Gemini AI • " else "🧠 "
        binding.tvSnapDetectedLabel.text = "$badgePrefix${result.detectedLabel}"
        binding.tvSnapMeaningVi.text = "🇻🇳 ${result.meaningVi}"
        binding.tvSnapWordEn.text = "🇬🇧 ${result.wordEn}"
        binding.tvSnapIpa.text = result.ipa
        binding.tvSnapWordZh.text = "🇨🇳 ${result.wordZh}"
        val hv = if (result.hanViet.isNotBlank()) " • Hán Việt: ${result.hanViet}" else ""
        binding.tvSnapPinyinHv.text = "${result.pinyin}$hv"

        val examples = buildString {
            if (result.exampleEn.isNotBlank()) append("🇬🇧 ${result.exampleEn}\n")
            if (result.exampleZh.isNotBlank()) append("🇨🇳 ${result.exampleZh}\n")
            if (result.exampleVi.isNotBlank()) append("🇻🇳 ${result.exampleVi}")
        }.trim()
        binding.tvSnapExamples.text = examples
        binding.tvSnapMemoryTip.text = "💡 ${result.memoryTipVi}"
    }

    private fun saveResultToNotebook(language: String) {
        val res = currentResult ?: return
        val isZh = language == LearningSeedData.LANG_ZH
        val word = if (isZh) res.wordZh else res.wordEn
        if (word.isBlank()) return

        val vocab = VocabEntity(
            id = "ai_${language.lowercase()}_${System.currentTimeMillis()}",
            topicId = if (isZh) "zh_greetings" else "en_greetings",
            language = language,
            word = word,
            phonetic = if (isZh) res.pinyin else res.ipa,
            hanViet = if (isZh) res.hanViet else "",
            meaningVi = res.meaningVi,
            exampleTarget = if (isZh) res.exampleZh.ifBlank { word } else res.exampleEn.ifBlank { word },
            exampleVi = res.exampleVi.ifBlank { res.meaningVi },
            isLearned = false,
            isBookmarked = true
        )

        lifecycleScope.launch {
            repository.saveCustomVocab(vocab)
            val langName = if (isZh) "Tiếng Trung" else "Tiếng Anh"
            Toast.makeText(
                this@SnapLearnActivity,
                "Đã lưu \"$word\" ($langName) vào Sổ tay & +10 XP!",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
