package com.screenguard.privacy.screenfilter.learning.srs

import com.screenguard.privacy.screenfilter.learning.data.entity.VocabEntity
import kotlin.math.max
import kotlin.math.roundToInt

enum class SrsRating(val quality: Int, val labelVi: String) {
    AGAIN(1, "Quên"),
    HARD(3, "Khó"),
    GOOD(4, "Nhớ"),
    EASY(5, "Rất dễ")
}

data class SrsUpdateResult(
    val easeFactor: Float,
    val intervalDays: Int,
    val nextReviewAt: Long,
    val srsLevel: Int,
    val isLearned: Boolean,
    val nextReviewLabel: String
)

object SrsEngine {

    private const val DAY_MS = 24L * 60L * 60L * 1000L

    fun calculateNext(vocab: VocabEntity, rating: SrsRating, nowMs: Long = System.currentTimeMillis()): SrsUpdateResult {
        var ease = vocab.easeFactor.coerceAtLeast(1.3f)
        var reps = vocab.srsLevel
        val q = rating.quality

        val newIntervalDays: Int
        val nextAt: Long
        val label: String

        if (q < 3) {
            // Forgot -> reset repetitions, review again soon (10 minutes)
            reps = 0
            newIntervalDays = 0
            nextAt = nowMs + 10L * 60L * 1000L
            label = "10 phút"
        } else {
            reps += 1
            newIntervalDays = when (reps) {
                1 -> if (rating == SrsRating.EASY) 3 else 1
                2 -> if (rating == SrsRating.HARD) 3 else if (rating == SrsRating.EASY) 7 else 4
                else -> {
                    val mult = when (rating) {
                        SrsRating.HARD -> 1.2f
                        SrsRating.EASY -> ease * 1.3f
                        else -> ease
                    }
                    max(1, (vocab.intervalDays.coerceAtLeast(1) * mult).roundToInt())
                }
            }
            nextAt = nowMs + newIntervalDays * DAY_MS
            label = if (newIntervalDays == 1) "1 ngày" else "$newIntervalDays ngày"
        }

        // SM-2 ease factor update
        ease = (ease + (0.1f - (5 - q) * (0.08f + (5 - q) * 0.02f))).coerceIn(1.3f, 3.0f)

        return SrsUpdateResult(
            easeFactor = ease,
            intervalDays = newIntervalDays,
            nextReviewAt = nextAt,
            srsLevel = reps,
            isLearned = q >= 3,
            nextReviewLabel = label
        )
    }

    fun previewIntervalLabel(vocab: VocabEntity, rating: SrsRating): String {
        return calculateNext(vocab, rating).nextReviewLabel
    }
}
