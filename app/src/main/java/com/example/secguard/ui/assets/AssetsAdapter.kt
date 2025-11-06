package com.example.secguard.ui.assets

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.secguard.R

class AssetsAdapter(
    private val onItemClick: (AssetItem) -> Unit
) : ListAdapter<AssetItem, AssetsAdapter.AssetViewHolder>(AssetDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AssetViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_asset, parent, false)
        return AssetViewHolder(view, onItemClick)
    }

    override fun onBindViewHolder(holder: AssetViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class AssetViewHolder(
        itemView: View,
        private val onItemClick: (AssetItem) -> Unit
    ) : RecyclerView.ViewHolder(itemView) {
        private val name: TextView = itemView.findViewById(R.id.asset_name)
        private val description: TextView = itemView.findViewById(R.id.asset_description)

        fun bind(asset: AssetItem) {
            name.text = asset.name
            description.text = asset.description
            itemView.setOnClickListener { onItemClick(asset) }
        }
    }

    class AssetDiffCallback : DiffUtil.ItemCallback<AssetItem>() {
        override fun areItemsTheSame(oldItem: AssetItem, newItem: AssetItem): Boolean =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: AssetItem, newItem: AssetItem): Boolean =
            oldItem == newItem
    }
}
