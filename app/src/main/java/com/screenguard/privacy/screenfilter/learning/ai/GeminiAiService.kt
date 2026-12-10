package com.screenguard.privacy.screenfilter.learning.ai

import android.content.Context
import android.graphics.Bitmap
import android.util.Base64
import com.google.gson.Gson
import com.google.gson.JsonArray
import com.google.gson.JsonObject
import com.google.gson.JsonParser
import com.screenguard.privacy.screenfilter.learning.data.entity.VocabEntity
import com.screenguard.privacy.screenfilter.learning.data.seed.LearningSeedData
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.ByteArrayOutputStream
import java.net.HttpURLConnection
import java.net.URL

data class SnapLearnResult(
    val detectedLabel: String,
    val wordEn: String,
    val ipa: String,
    val wordZh: String,
    val pinyin: String,
    val hanViet: String,
    val meaningVi: String,
    val exampleEn: String,
    val exampleZh: String,
    val exampleVi: String,
    val memoryTipVi: String,
    val poweredByGemini: Boolean
)

data class AiExplanationResult(
    val title: String,
    val breakdownVi: String,
    val poweredByGemini: Boolean
)

object GeminiAiService {

    private val gson = Gson()
    private const val MODEL_NAME = "gemini-2.5-flash"

    suspend fun analyzeImage(context: Context, bitmap: Bitmap): SnapLearnResult =
        withContext(Dispatchers.IO) {
            val apiKey = AiPreferences.getApiKey(context)
            if (apiKey.isNotBlank()) {
                try {
                    val base64Jpeg = bitmapToBase64(bitmap)
                    val prompt = """
                        Bạn là gia sư Tiếng Anh và Tiếng Trung cho người Việt.
                        Hãy nhìn bức ảnh này, nhận diện 1 đồ vật hoặc chữ/món ăn chính nổi bật nhất trong ảnh.
                        Trả về DUY NHẤT một JSON object hợp lệ (không bọc markdown ```json) với đúng các key sau:
                        {
                          "detectedLabel": "Tên đồ vật/chữ nhận diện bằng tiếng Việt ngắn gọn",
                          "wordEn": "Từ tiếng Anh chuẩn",
                          "ipa": "Phiên âm IPA",
                          "wordZh": "Từ tiếng Trung giản thể",
                          "pinyin": "Pinyin có dấu thanh điệu",
                          "hanViet": "Âm Hán Việt",
                          "meaningVi": "Nghĩa tiếng Việt ngắn gọn",
                          "exampleEn": "1 câu ví dụ tiếng Anh tự nhiên",
                          "exampleZh": "1 câu ví dụ tiếng Trung giản thể",
                          "exampleVi": "Nghĩa tiếng Việt của câu ví dụ",
                          "memoryTipVi": "1 mẹo nhớ nhanh cho người Việt (dùng Hán Việt hoặc liên tưởng)"
                        }
                    """.trimIndent()

                    val raw = callGemini(apiKey, prompt, base64Jpeg)
                    val parsed = parseSnapJson(raw, poweredByGemini = true)
                    if (parsed != null) return@withContext parsed
                } catch (_: Exception) {
                    // Fallback gracefully below
                }
            }
            offlineImageFallback(bitmap)
        }

    suspend fun analyzeTextQuery(context: Context, query: String): SnapLearnResult =
        withContext(Dispatchers.IO) {
            val trimmed = query.trim()
            val apiKey = AiPreferences.getApiKey(context)
            if (apiKey.isNotBlank() && trimmed.isNotBlank()) {
                try {
                    val prompt = """
                        Bạn là gia sư Tiếng Anh và Tiếng Trung cho người Việt.
                        Người dùng nhập từ/cụm từ: "$trimmed" (có thể là tiếng Việt, tiếng Anh hoặc tiếng Trung).
                        Trả về DUY NHẤT một JSON object hợp lệ (không bọc markdown ```json) với đúng các key sau:
                        {
                          "detectedLabel": "Phân tích từ: $trimmed",
                          "wordEn": "Từ tiếng Anh tương ứng",
                          "ipa": "Phiên âm IPA",
                          "wordZh": "Từ tiếng Trung giản thể tương ứng",
                          "pinyin": "Pinyin có dấu thanh điệu",
                          "hanViet": "Âm Hán Việt",
                          "meaningVi": "Nghĩa tiếng Việt",
                          "exampleEn": "1 câu ví dụ tiếng Anh",
                          "exampleZh": "1 câu ví dụ tiếng Trung giản thể",
                          "exampleVi": "Nghĩa tiếng Việt của câu ví dụ",
                          "memoryTipVi": "1 mẹo nhớ nhanh cho người Việt"
                        }
                    """.trimIndent()
                    val raw = callGemini(apiKey, prompt, null)
                    val parsed = parseSnapJson(raw, poweredByGemini = true)
                    if (parsed != null) return@withContext parsed
                } catch (_: Exception) {
                    // Fallback below
                }
            }
            offlineTextFallback(trimmed)
        }

    suspend fun explainVocab(context: Context, vocab: VocabEntity): AiExplanationResult =
        withContext(Dispatchers.IO) {
            val apiKey = AiPreferences.getApiKey(context)
            if (apiKey.isNotBlank()) {
                try {
                    val isZh = vocab.language == LearningSeedData.LANG_ZH
                    val prompt = if (isZh) {
                        """
                        Bạn là gia sư Tiếng Trung cho người Việt. Hãy giải thích ngắn gọn, dễ hiểu bằng tiếng Việt cho từ "${vocab.word}" (${vocab.phonetic}, Hán Việt: ${vocab.hanViet}, nghĩa: ${vocab.meaningVi}):
                        1) 🔎 Chiết tự & Âm Hán Việt: giải thích từng chữ Hán và mẹo nhớ nhanh.
                        2) 💬 Cách dùng tự nhiên & ngữ pháp cần lưu ý.
                        3) ⚠️ Lỗi phát âm / thanh điệu người Việt hay mắc.
                        4) 🔗 2 cụm từ ghép mở rộng kèm Pinyin & nghĩa Việt.
                        Viết súc tích dưới 180 từ, trình bày rõ ràng bằng gạch đầu dòng.
                        """.trimIndent()
                    } else {
                        """
                        Bạn là gia sư Tiếng Anh cho người Việt. Hãy giải thích ngắn gọn, dễ hiểu bằng tiếng Việt cho từ "${vocab.word}" (${vocab.phonetic}, nghĩa: ${vocab.meaningVi}):
                        1) 🧠 Mẹo nhớ nhanh & sắc thái nghĩa.
                        2) 💬 Cấu trúc ngữ pháp / Collocations thông dụng.
                        3) ⚠️ Lỗi phát âm hoặc dùng sai ngữ cảnh người Việt hay gặp.
                        4) 🔗 2 từ đồng nghĩa hoặc cụm từ liên quan kèm nghĩa Việt.
                        Viết súc tích dưới 180 từ, trình bày rõ ràng bằng gạch đầu dòng.
                        """.trimIndent()
                    }
                    val text = callGemini(apiKey, prompt, null)
                    if (text.isNotBlank()) {
                        return@withContext AiExplanationResult(
                            title = "✨ Gia sư Gemini AI",
                            breakdownVi = text.trim(),
                            poweredByGemini = true
                        )
                    }
                } catch (_: Exception) {
                    // Fallback to rich offline tutor
                }
            }
            offlineExplainFallback(vocab)
        }

    private fun callGemini(apiKey: String, prompt: String, base64Jpeg: String?): String {
        val url = URL("https://generativelanguage.googleapis.com/v1beta/models/$MODEL_NAME:generateContent?key=$apiKey")
        val conn = (url.openConnection() as HttpURLConnection).apply {
            requestMethod = "POST"
            connectTimeout = 15000
            readTimeout = 25000
            doOutput = true
            setRequestProperty("Content-Type", "application/json; charset=UTF-8")
        }

        val parts = JsonArray()
        parts.add(JsonObject().apply { addProperty("text", prompt) })
        if (!base64Jpeg.isNullOrBlank()) {
            val inlineData = JsonObject().apply {
                addProperty("mime_type", "image/jpeg")
                addProperty("data", base64Jpeg)
            }
            parts.add(JsonObject().apply { add("inline_data", inlineData) })
        }

        val contentObj = JsonObject().apply { add("parts", parts) }
        val contents = JsonArray().apply { add(contentObj) }
        val body = JsonObject().apply { add("contents", contents) }

        conn.outputStream.use { os ->
            os.write(gson.toJson(body).toByteArray(Charsets.UTF_8))
        }

        val code = conn.responseCode
        val stream = if (code in 200..299) conn.inputStream else conn.errorStream
        val responseStr = stream?.bufferedReader()?.use { it.readText() }.orEmpty()
        conn.disconnect()

        if (code !in 200..299) {
            throw IllegalStateException("Gemini HTTP $code")
        }

        val root = JsonParser.parseString(responseStr).asJsonObject
        val candidates = root.getAsJsonArray("candidates") ?: return ""
        if (candidates.size() == 0) return ""
        val content = candidates[0].asJsonObject.getAsJsonObject("content") ?: return ""
        val outParts = content.getAsJsonArray("parts") ?: return ""
        if (outParts.size() == 0) return ""
        return outParts[0].asJsonObject.get("text")?.asString.orEmpty()
    }

    private fun parseSnapJson(raw: String, poweredByGemini: Boolean): SnapLearnResult? {
        val cleaned = raw.trim()
            .removePrefix("```json")
            .removePrefix("```")
            .removeSuffix("```")
            .trim()
        val start = cleaned.indexOf('{')
        val end = cleaned.lastIndexOf('}')
        if (start < 0 || end <= start) return null
        val jsonStr = cleaned.substring(start, end + 1)
        val obj = JsonParser.parseString(jsonStr).asJsonObject
        return SnapLearnResult(
            detectedLabel = obj.get("detectedLabel")?.asString.orEmpty(),
            wordEn = obj.get("wordEn")?.asString.orEmpty(),
            ipa = obj.get("ipa")?.asString.orEmpty(),
            wordZh = obj.get("wordZh")?.asString.orEmpty(),
            pinyin = obj.get("pinyin")?.asString.orEmpty(),
            hanViet = obj.get("hanViet")?.asString.orEmpty(),
            meaningVi = obj.get("meaningVi")?.asString.orEmpty(),
            exampleEn = obj.get("exampleEn")?.asString.orEmpty(),
            exampleZh = obj.get("exampleZh")?.asString.orEmpty(),
            exampleVi = obj.get("exampleVi")?.asString.orEmpty(),
            memoryTipVi = obj.get("memoryTipVi")?.asString.orEmpty(),
            poweredByGemini = poweredByGemini
        )
    }

    private fun bitmapToBase64(bitmap: Bitmap): String {
        val maxDim = 768
        val scaled = if (bitmap.width > maxDim || bitmap.height > maxDim) {
            val ratio = minOf(maxDim.toFloat() / bitmap.width, maxDim.toFloat() / bitmap.height)
            Bitmap.createScaledBitmap(
                bitmap,
                (bitmap.width * ratio).toInt().coerceAtLeast(1),
                (bitmap.height * ratio).toInt().coerceAtLeast(1),
                true
            )
        } else {
            bitmap
        }
        val out = ByteArrayOutputStream()
        scaled.compress(Bitmap.CompressFormat.JPEG, 82, out)
        return Base64.encodeToString(out.toByteArray(), Base64.NO_WRAP)
    }

    private val offlineObjects = listOf(
        SnapLearnResult(
            detectedLabel = "Cà phê / Đồ uống (Chế độ Offline mẫu)",
            wordEn = "Coffee",
            ipa = "/ˈkɔː.fi/",
            wordZh = "咖啡",
            pinyin = "kāfēi",
            hanViet = "Ca phê",
            meaningVi = "Cà phê",
            exampleEn = "I drink a cup of iced milk coffee every morning.",
            exampleZh = "我每天早上喝一杯冰牛奶咖啡。",
            exampleVi = "Mỗi sáng tôi uống một ly cà phê sữa đá.",
            memoryTipVi = "Cả Tiếng Anh (coffee) và Tiếng Trung (咖啡 kāfēi) đều là từ phiên âm giống hệt 'cà phê' trong tiếng Việt! (Gắn Gemini API Key để AI nhận diện chính xác mọi vật thể trong ảnh của bạn)",
            poweredByGemini = false
        ),
        SnapLearnResult(
            detectedLabel = "Máy tính / Laptop (Chế độ Offline mẫu)",
            wordEn = "Computer",
            ipa = "/kəmˈpjuː.tər/",
            wordZh = "电脑",
            pinyin = "diànnǎo",
            hanViet = "Điện não",
            meaningVi = "Máy tính",
            exampleEn = "I use my computer to learn English and Chinese.",
            exampleZh = "我用电脑学习英语和汉语。",
            exampleVi = "Tôi dùng máy tính để học tiếng Anh và tiếng Trung.",
            memoryTipVi = "电脑 = Điện (电) + Não (脑) → 'Bộ não chạy bằng điện' = Máy tính!",
            poweredByGemini = false
        ),
        SnapLearnResult(
            detectedLabel = "Điện thoại (Chế độ Offline mẫu)",
            wordEn = "Smartphone",
            ipa = "/ˈsmɑːrt.foʊn/",
            wordZh = "手机",
            pinyin = "shǒujī",
            hanViet = "Thủ cơ",
            meaningVi = "Điện thoại di động",
            exampleEn = "My smartphone helps me practice flashcards anywhere.",
            exampleZh = "我的手机帮我随时随地复习生词。",
            exampleVi = "Điện thoại giúp tôi ôn từ vựng mọi lúc mọi nơi.",
            memoryTipVi = "手机 = Thủ (手 - tay) + Cơ (机 - máy) → 'Chiếc máy cầm trên tay'!",
            poweredByGemini = false
        )
    )

    private fun offlineImageFallback(bitmap: Bitmap): SnapLearnResult {
        val idx = (bitmap.width + bitmap.height) % offlineObjects.size
        return offlineObjects[idx]
    }

    private fun offlineTextFallback(query: String): SnapLearnResult {
        val lower = query.lowercase()
        val matched = LearningSeedData.vocabularies().firstOrNull { v ->
            v.word.lowercase().contains(lower) ||
                v.meaningVi.lowercase().contains(lower) ||
                v.phonetic.lowercase().contains(lower)
        }
        if (matched != null) {
            val isZh = matched.language == LearningSeedData.LANG_ZH
            return SnapLearnResult(
                detectedLabel = "Tra cứu nhanh Offline: $query",
                wordEn = if (isZh) matched.meaningVi else matched.word,
                ipa = if (isZh) "(Bật Gemini AI để dịch song ngữ tự động)" else matched.phonetic,
                wordZh = if (isZh) matched.word else matched.meaningVi,
                pinyin = if (isZh) matched.phonetic else "(Bật Gemini AI để dịch song ngữ tự động)",
                hanViet = matched.hanViet,
                meaningVi = matched.meaningVi,
                exampleEn = if (isZh) "" else matched.exampleTarget,
                exampleZh = if (isZh) matched.exampleTarget else "",
                exampleVi = matched.exampleVi,
                memoryTipVi = "Nhập Gemini API Key miễn phí trong mục Cài đặt để AI dịch & giải thích bất kỳ từ vựng hoặc hình ảnh nào!",
                poweredByGemini = false
            )
        }
        return offlineObjects[0].copy(
            detectedLabel = "Chế độ Offline (Chưa có Gemini API Key)",
            memoryTipVi = "Bạn đang dùng chế độ Offline. Hãy vào ⚙️ Cài đặt Gemini API Key (miễn phí tại Google AI Studio) để AI phân tích bất kỳ từ/câu/hình ảnh nào!"
        )
    }

    private fun offlineExplainFallback(vocab: VocabEntity): AiExplanationResult {
        val isZh = vocab.language == LearningSeedData.LANG_ZH
        val text = if (isZh) {
            val charsBreakdown = vocab.word.toCharArray().joinToString(" + ") { "「$it」" }
            """
            • 🔎 Cấu trúc chữ Hán: $charsBreakdown
            • 🇻🇳 Âm Hán Việt: ${vocab.hanViet.ifBlank { "Đang cập nhật" }} → Hãy liên kết âm Hán Việt với nghĩa "${vocab.meaningVi}" để nhớ cực nhanh!
            • 🎵 Thanh điệu Pinyin: ${vocab.phonetic} — chú ý đọc rõ thanh điệu và nối âm tự nhiên.
            • 💬 Ngữ cảnh mẫu: "${vocab.exampleTarget}" (${vocab.exampleVi}).
            • ✨ Mẹo: Nhập Gemini API Key (miễn phí) để nhận phân tích chiết tự bộ thủ & so sánh từ đồng nghĩa chuyên sâu từ AI!
            """.trimIndent()
        } else {
            """
            • 🔊 Phiên âm chuẩn: ${vocab.phonetic} — nhớ bật rõ âm cuối (ending sound) và nhấn đúng trọng âm.
            • 🇻🇳 Nghĩa cốt lõi: "${vocab.meaningVi}".
            • 💬 Dùng trong câu: "${vocab.exampleTarget}" (${vocab.exampleVi}).
            • 🧠 Cách nhớ lâu: Đọc to câu ví dụ 3 lần kèm tốc độ chậm 🐢, sau đó ôn lại bằng Flashcard SRS theo lịch thông minh.
            • ✨ Mẹo: Nhập Gemini API Key (miễn phí) để nhận phân tích ngữ pháp, collocations & từ đồng nghĩa chuyên sâu từ AI!
            """.trimIndent()
        }
        return AiExplanationResult(
            title = "🧠 Trợ lý giải thích (Offline)",
            breakdownVi = text,
            poweredByGemini = false
        )
    }
}
