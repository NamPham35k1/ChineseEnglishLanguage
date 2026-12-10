package com.screenguard.privacy.screenfilter.learning.ai

import android.content.Context
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AlertDialog

object AiApiKeyDialog {

    fun show(context: Context, onSaved: (() -> Unit)? = null) {
        val currentKey = AiPreferences.getApiKey(context)
        val input = EditText(context).apply {
            hint = "Dán Gemini API Key (AIza...)"
            setText(currentKey)
            setSingleLine(true)
        }
        val container = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            val pad = (20 * context.resources.displayMetrics.density).toInt()
            setPadding(pad, pad / 2, pad, 0)
            addView(input)
        }

        AlertDialog.Builder(context)
            .setTitle("🤖 Cấu hình Gemini AI Key")
            .setMessage("Nhập Gemini API Key (miễn phí tại aistudio.google.com) để bật nhận diện ảnh Camera AI & giải thích ngữ pháp/chiết tự chuyên sâu. Để trống để dùng chế độ Offline.")
            .setView(container)
            .setPositiveButton("Lưu Key") { _, _ ->
                AiPreferences.setApiKey(context, input.text.toString())
                val hasKey = AiPreferences.hasApiKey(context)
                Toast.makeText(
                    context,
                    if (hasKey) "Đã bật Gemini AI!" else "Đã chuyển về chế độ Offline.",
                    Toast.LENGTH_SHORT
                ).show()
                onSaved?.invoke()
            }
            .setNegativeButton("Đóng", null)
            .show()
    }
}
