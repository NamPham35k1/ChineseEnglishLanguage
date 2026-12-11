package com.screenguard.privacy.screenfilter.learning.ui.alphabet

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.screenguard.privacy.screenfilter.R
import com.screenguard.privacy.screenfilter.databinding.ItemAlphabetTileBinding

class AlphabetAdapter(
    private val onItemClick: (AlphabetItem, Int) -> Unit
) : RecyclerView.Adapter<AlphabetAdapter.TileViewHolder>() {

    private var items: List<AlphabetItem> = emptyList()
    private var selectedPos = 0

    fun submitList(newItems: List<AlphabetItem>, initialSelected: Int = 0) {
        items = newItems
        selectedPos = initialSelected
        notifyDataSetChanged()
    }

    fun setSelectedPosition(position: Int) {
        val old = selectedPos
        selectedPos = position
        if (old in items.indices) notifyItemChanged(old)
        if (selectedPos in items.indices) notifyItemChanged(selectedPos)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TileViewHolder {
        val binding = ItemAlphabetTileBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return TileViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TileViewHolder, position: Int) {
        holder.bind(items[position], position == selectedPos)
    }

    override fun getItemCount(): Int = items.size

    inner class TileViewHolder(
        private val binding: ItemAlphabetTileBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: AlphabetItem, isSelected: Boolean) {
            val ctx = binding.root.context
            binding.tvTileSymbol.text = item.symbol
            binding.tvTilePhonetic.text = item.phonetic

            if (isSelected) {
                binding.cardTile.setCardBackgroundColor(ContextCompat.getColor(ctx, R.color.vl_green_soft))
                binding.cardTile.strokeColor = ContextCompat.getColor(ctx, R.color.vl_green)
            } else {
                binding.cardTile.setCardBackgroundColor(ContextCompat.getColor(ctx, R.color.vl_surface))
                binding.cardTile.strokeColor = ContextCompat.getColor(ctx, R.color.vl_border)
            }

            binding.cardTile.setOnClickListener {
                val pos = bindingAdapterPosition
                if (pos != RecyclerView.NO_POSITION) {
                    setSelectedPosition(pos)
                    onItemClick(item, pos)
                }
            }
        }
    }
}
