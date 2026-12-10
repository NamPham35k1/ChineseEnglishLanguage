package com.screenguard.privacy.screenfilter.learning.ui.lesson

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.screenguard.privacy.screenfilter.R
import com.screenguard.privacy.screenfilter.databinding.ItemVocabCardBinding
import com.screenguard.privacy.screenfilter.learning.data.entity.VocabEntity

class VocabAdapter(
    private val onSpeakWord: (VocabEntity) -> Unit,
    private val onSpeakExample: (VocabEntity) -> Unit,
    private val onToggleBookmark: (VocabEntity) -> Unit,
    private val onToggleLearned: (VocabEntity) -> Unit,
    private val onAskAi: ((VocabEntity) -> Unit)? = null
) : ListAdapter<VocabEntity, VocabAdapter.VocabViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VocabViewHolder {
        val binding = ItemVocabCardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VocabViewHolder(binding)
    }

    override fun onBindViewHolder(holder: VocabViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class VocabViewHolder(
        private val binding: ItemVocabCardBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: VocabEntity) {
            val ctx = binding.root.context
            binding.tvWord.text = item.word
            binding.tvPhonetic.text = item.phonetic
            binding.tvMeaning.text = item.meaningVi

            if (item.hanViet.isNotBlank()) {
                binding.tvHanViet.visibility = View.VISIBLE
                binding.tvHanViet.text = "Hán Việt: ${item.hanViet}"
            } else {
                binding.tvHanViet.visibility = View.GONE
            }

            binding.tvExampleTarget.text = item.exampleTarget
            binding.tvExampleVi.text = item.exampleVi
            if (item.examplePhonetic.isNotBlank()) {
                binding.tvExamplePhonetic.visibility = View.VISIBLE
                binding.tvExamplePhonetic.text = item.examplePhonetic
            } else {
                binding.tvExamplePhonetic.visibility = View.GONE
            }

            if (item.isBookmarked) {
                binding.btnBookmarkWord.setImageResource(R.drawable.ic_vl_bookmark_filled)
                binding.btnBookmarkWord.setColorFilter(ContextCompat.getColor(ctx, R.color.vl_orange))
            } else {
                binding.btnBookmarkWord.setImageResource(R.drawable.ic_vl_bookmark_outline)
                binding.btnBookmarkWord.setColorFilter(ContextCompat.getColor(ctx, R.color.vl_text_muted))
            }

            if (item.isLearned) {
                binding.btnToggleLearned.text = "✅ Đã thuộc"
                binding.btnToggleLearned.setBackgroundColor(ContextCompat.getColor(ctx, R.color.vl_green_soft))
                binding.btnToggleLearned.setTextColor(ContextCompat.getColor(ctx, R.color.vl_green_dark))
                binding.cardVocab.strokeColor = ContextCompat.getColor(ctx, R.color.vl_green)
            } else {
                binding.btnToggleLearned.text = "Đánh dấu đã thuộc"
                binding.btnToggleLearned.setBackgroundColor(ContextCompat.getColor(ctx, R.color.vl_surface_alt))
                binding.btnToggleLearned.setTextColor(ContextCompat.getColor(ctx, R.color.vl_text_secondary))
                binding.cardVocab.strokeColor = ContextCompat.getColor(ctx, R.color.vl_border)
            }

            binding.btnSpeakWord.setOnClickListener { onSpeakWord(item) }
            binding.layoutExample.setOnClickListener { onSpeakExample(item) }
            binding.btnBookmarkWord.setOnClickListener { onToggleBookmark(item) }
            binding.btnToggleLearned.setOnClickListener { onToggleLearned(item) }
            binding.btnAskAiVocab.visibility = if (onAskAi != null) View.VISIBLE else View.GONE
            binding.btnAskAiVocab.setOnClickListener { onAskAi?.invoke(item) }
        }
    }

    private object DiffCallback : DiffUtil.ItemCallback<VocabEntity>() {
        override fun areItemsTheSame(oldItem: VocabEntity, newItem: VocabEntity): Boolean =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: VocabEntity, newItem: VocabEntity): Boolean =
            oldItem == newItem
    }
}
