package com.screenguard.privacy.screenfilter.learning.ui.phrases

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.screenguard.privacy.screenfilter.R
import com.screenguard.privacy.screenfilter.databinding.ItemPhraseCardBinding
import com.screenguard.privacy.screenfilter.learning.data.entity.PhraseEntity

class PhraseAdapter(
    private val onSpeak: (PhraseEntity, Boolean) -> Unit,
    private val onToggleBookmark: (PhraseEntity) -> Unit
) : ListAdapter<PhraseEntity, PhraseAdapter.PhraseViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PhraseViewHolder {
        val binding = ItemPhraseCardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PhraseViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PhraseViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class PhraseViewHolder(
        private val binding: ItemPhraseCardBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: PhraseEntity) {
            binding.tvCategoryBadge.text = item.category
            binding.tvPhraseTarget.text = item.textTarget
            binding.tvPhrasePhonetic.text = item.phonetic
            binding.tvPhraseMeaning.text = item.meaningVi

            if (item.hanViet.isNotBlank()) {
                binding.tvPhraseHanViet.visibility = View.VISIBLE
                binding.tvPhraseHanViet.text = "Hán Việt: ${item.hanViet}"
            } else {
                binding.tvPhraseHanViet.visibility = View.GONE
            }

            if (item.contextNote.isNotBlank()) {
                binding.tvPhraseNote.visibility = View.VISIBLE
                binding.tvPhraseNote.text = "💡 ${item.contextNote}"
            } else {
                binding.tvPhraseNote.visibility = View.GONE
            }

            val ctx = binding.root.context
            if (item.isBookmarked) {
                binding.btnBookmarkPhrase.setImageResource(R.drawable.ic_vl_bookmark_filled)
                binding.btnBookmarkPhrase.setColorFilter(ContextCompat.getColor(ctx, R.color.vl_orange))
            } else {
                binding.btnBookmarkPhrase.setImageResource(R.drawable.ic_vl_bookmark_outline)
                binding.btnBookmarkPhrase.setColorFilter(ContextCompat.getColor(ctx, R.color.vl_text_muted))
            }

            binding.btnSpeakNormal.setOnClickListener { onSpeak(item, false) }
            binding.btnSpeakSlow.setOnClickListener { onSpeak(item, true) }
            binding.btnBookmarkPhrase.setOnClickListener { onToggleBookmark(item) }
        }
    }

    private object DiffCallback : DiffUtil.ItemCallback<PhraseEntity>() {
        override fun areItemsTheSame(oldItem: PhraseEntity, newItem: PhraseEntity): Boolean =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: PhraseEntity, newItem: PhraseEntity): Boolean =
            oldItem == newItem
    }
}
