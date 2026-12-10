package com.screenguard.privacy.screenfilter.learning.ai

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import androidx.lifecycle.LifecycleCoroutineScope
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.screenguard.privacy.screenfilter.databinding.DialogAiExplainBinding
import com.screenguard.privacy.screenfilter.learning.data.entity.VocabEntity
import kotlinx.coroutines.launch

object AiExplainBottomSheet {

    fun show(context: Context, scope: LifecycleCoroutineScope, vocab: VocabEntity) {
        val dialog = BottomSheetDialog(context)
        val binding = DialogAiExplainBinding.inflate(LayoutInflater.from(context))
        dialog.setContentView(binding.root)

        val hv = if (vocab.hanViet.isNotBlank()) " • ${vocab.hanViet}" else ""
        binding.tvAiExplainWord.text = "${vocab.word} (${vocab.phonetic}$hv) — ${vocab.meaningVi}"

        fun loadExplanation() {
            binding.progressAiExplain.visibility = View.VISIBLE
            binding.tvAiExplainBody.visibility = View.GONE
            scope.launch {
                val res = GeminiAiService.explainVocab(context, vocab)
                binding.progressAiExplain.visibility = View.GONE
                binding.tvAiExplainBody.visibility = View.VISIBLE
                binding.tvAiExplainHeader.text = res.title
                binding.tvAiExplainBody.text = res.breakdownVi
            }
        }

        binding.btnAiKeyConfig.setOnClickListener {
            AiApiKeyDialog.show(context) { loadExplanation() }
        }
        binding.btnCloseAiExplain.setOnClickListener { dialog.dismiss() }

        dialog.show()
        loadExplanation()
    }
}
