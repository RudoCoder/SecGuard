package com.example.secguard.ui.scans

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.secguard.R

data class ScanItem(
    val title: String,
    val description: String
)

class ScansAdapter(
    private val scans: List<ScanItem>,
    private val onClick: (ScanItem) -> Unit
) : RecyclerView.Adapter<ScansAdapter.ScanViewHolder>() {

    inner class ScanViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val scanTitle: TextView = itemView.findViewById(R.id.scan_title)
        val scanDescription: TextView = itemView.findViewById(R.id.scan_description)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ScanViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_scan, parent, false)
        return ScanViewHolder(view)
    }

    override fun onBindViewHolder(holder: ScanViewHolder, position: Int) {
        val scan = scans[position]
        holder.scanTitle.text = scan.title
        holder.scanDescription.text = scan.description
        holder.itemView.setOnClickListener { onClick(scan) }
    }

    override fun getItemCount(): Int = scans.size
}
