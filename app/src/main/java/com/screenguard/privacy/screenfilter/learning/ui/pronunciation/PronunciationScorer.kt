package com.screenguard.privacy.screenfilter.learning.ui.pronunciation

import android.graphics.Color
import android.text.SpannableStringBuilder
import android.text.Spanned
import android.text.style.ForegroundColorSpan
import com.screenguard.privacy.screenfilter.learning.data.seed.LearningSeedData

data class PronunciationEvaluation(
    val scorePercent: Int,
    val coloredTarget: SpannableStringBuilder,
    val feedbackTitle: String,
    val feedbackTip: String
)

object PronunciationScorer {

    private val colorCorrect = Color.parseColor("#46A302")
    private val colorMissed = Color.parseColor("#FF4B4B")

    fun evaluate(target: String, spoken: String, language: String): PronunciationEvaluation {
        return if (language == LearningSeedData.LANG_ZH) {
            evaluateChinese(target, spoken)
        } else {
            evaluateEnglish(target, spoken)
        }
    }

    private fun evaluateEnglish(target: String, spoken: String): PronunciationEvaluation {
        val targetTokens = target.trim().split(Regex("\\s+")).filter { it.isNotBlank() }
        val spokenWords = spoken.lowercase()
            .replace(Regex("[^a-z0-9'\\s]"), " ")
            .split(Regex("\\s+"))
            .filter { it.isNotBlank() }
            .toMutableList()

        val ssb = SpannableStringBuilder()
        var matched = 0

        targetTokens.forEachIndexed { idx, rawToken ->
            if (idx > 0) ssb.append(" ")
            val clean = rawToken.lowercase().replace(Regex("[^a-z0-9']"), "")
            val foundIndex = spokenWords.indexOfFirst { it == clean || isCloseMatch(it, clean) }
            val isMatch = clean.isEmpty() || foundIndex >= 0
            if (foundIndex >= 0) {
                spokenWords.removeAt(foundIndex)
                matched++
            } else if (clean.isEmpty()) {
                matched++
            }

            val start = ssb.length
            ssb.append(rawToken)
            ssb.setSpan(
                ForegroundColorSpan(if (isMatch) colorCorrect else colorMissed),
                start,
                ssb.length,
                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
            )
        }

        val score = if (targetTokens.isEmpty()) 0 else ((matched * 100) / targetTokens.size).coerceIn(0, 100)
        return buildResult(score, ssb, isZh = false)
    }

    private fun evaluateChinese(target: String, spoken: String): PronunciationEvaluation {
        val spokenChars = spoken.filter { isCjkChar(it) }.toMutableList()
        val ssb = SpannableStringBuilder()
        var totalCjk = 0
        var matched = 0

        for (ch in target) {
            val start = ssb.length
            ssb.append(ch)
            if (isCjkChar(ch)) {
                totalCjk++
                val idx = spokenChars.indexOf(ch)
                val isMatch = idx >= 0
                if (isMatch) {
                    spokenChars.removeAt(idx)
                    matched++
                }
                ssb.setSpan(
                    ForegroundColorSpan(if (isMatch) colorCorrect else colorMissed),
                    start,
                    ssb.length,
                    Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
                )
            }
        }

        val score = if (totalCjk == 0) 0 else ((matched * 100) / totalCjk).coerceIn(0, 100)
        return buildResult(score, ssb, isZh = true)
    }

    private fun buildResult(score: Int, colored: SpannableStringBuilder, isZh: Boolean): PronunciationEvaluation {
        val title = when {
            score >= 90 -> "Xuất sắc! Phát âm cực chuẩn 🏆"
            score >= 75 -> "Rất tốt! Gần như hoàn hảo 👏"
            score >= 50 -> "Khá ổn! Thử đọc chậm lại một chút 💪"
            else -> "Nghe lại mẫu rồi đọc rõ từng chữ nhé 🎧"
        }
        val tip = if (isZh) {
            "Chữ màu xanh = nhận diện chuẩn • Chữ màu đỏ = cần đọc rõ thanh điệu hơn."
        } else {
            "Từ màu xanh = phát âm chuẩn • Từ màu đỏ = chú ý trọng âm & âm cuối."
        }
        return PronunciationEvaluation(
            scorePercent = score,
            coloredTarget = colored,
            feedbackTitle = title,
            feedbackTip = tip
        )
    }

    private fun isCjkChar(ch: Char): Boolean {
        val code = ch.code
        return code in 0x4E00..0x9FFF || code in 0x3400..0x4DBF
    }

    private fun isCloseMatch(a: String, b: String): Boolean {
        if (a.length < 4 || b.length < 4) return false
        if (kotlin.math.abs(a.length - b.length) > 1) return false
        var diffs = 0
        val minLen = minOf(a.length, b.length)
        for (i in 0 until minLen) {
            if (a[i] != b[i]) diffs++
        }
        diffs += kotlin.math.abs(a.length - b.length)
        return diffs <= 1
    }
}
