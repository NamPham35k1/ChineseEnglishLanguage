package com.screenguard.privacy.screenfilter.learning.ui.home

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.screenguard.privacy.screenfilter.databinding.ItemTopicCardBinding
import com.screenguard.privacy.screenfilter.learning.data.entity.TopicWithProgress

class TopicAdapter(
    private val onTopicClick: (TopicWithProgress) -> Unit
) : ListAdapter<TopicWithProgress, TopicAdapter.TopicViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TopicViewHolder {
        val binding = ItemTopicCardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return TopicViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TopicViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class TopicViewHolder(
        private val binding: ItemTopicCardBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: TopicWithProgress) {
            val topic = item.topic
            binding.tvEmoji.text = topic.emoji
            binding.tvTopicTitle.text = topic.titleVi
            binding.tvTopicSubtitle.text = topic.subtitle
            binding.tvLevelBadge.text = topic.level
            binding.tvTopicProgress.text = "${item.learnedWords}/${item.totalWords} từ"
            binding.progressTopic.progress = item.progressPercent

            try {
                val accentColor = Color.parseColor(topic.colorHex)
                val softColor = Color.argb(32, Color.red(accentColor), Color.green(accentColor), Color.blue(accentColor))
                binding.cardEmoji.setCardBackgroundColor(softColor)
                binding.progressTopic.setIndicatorColor(accentColor)
                binding.tvLevelBadge.setTextColor(accentColor)
            } catch (_: Exception) {
            }

            binding.cardTopic.setOnClickListener { onTopicClick(item) }
        }
    }

    private object DiffCallback : DiffUtil.ItemCallback<TopicWithProgress>() {
        override fun areItemsTheSame(oldItem: TopicWithProgress, newItem: TopicWithProgress): Boolean {
            return oldItem.topic.id == newItem.topic.id
        }

        override fun areContentsTheSame(oldItem: TopicWithProgress, newItem: TopicWithProgress): Boolean {
            return oldItem == newItem
        }
    }
}
