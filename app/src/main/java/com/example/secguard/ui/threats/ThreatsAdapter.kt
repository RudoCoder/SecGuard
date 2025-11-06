package com.example.secguard.ui.threats

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.secguard.data.source.local.entity.ThreatIntelEntity
import com.example.secguard.databinding.ItemThreatBinding
import java.text.SimpleDateFormat
import java.util.*

class ThreatsAdapter :
    ListAdapter<ThreatIntelEntity, ThreatsAdapter.ThreatViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ThreatViewHolder {
        val binding = ItemThreatBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ThreatViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ThreatViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class ThreatViewHolder(private val binding: ItemThreatBinding) :
        RecyclerView.ViewHolder(binding.root) {

        private val dateFormat = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())

        fun bind(threat: ThreatIntelEntity) {
            binding.tvIpDomain.text = threat.ipOrDomain
            binding.tvDescription.text = threat.details
            binding.tvDetectedAt.text = threat.detectedAt?.let { dateFormat.format(it) } ?: "N/A"
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<ThreatIntelEntity>() {
        override fun areItemsTheSame(oldItem: ThreatIntelEntity, newItem: ThreatIntelEntity) =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: ThreatIntelEntity, newItem: ThreatIntelEntity) =
            oldItem == newItem
    }
}
