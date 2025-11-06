package com.example.secguard.ui.scans

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.secguard.R

class ScansFragment : Fragment() {

    private val scansViewModel: ScansViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val root = inflater.inflate(R.layout.fragment_scans, container, false)
        val recyclerView = root.findViewById<RecyclerView>(R.id.scans_recycler)
        recyclerView.layoutManager = LinearLayoutManager(context)

        scansViewModel.scans.observe(viewLifecycleOwner) { scanList ->
            recyclerView.adapter = ScansAdapter(scanList) { scan ->
                // Handle item click (e.g., show detail page or dialog)
                // You can implement Navigation to ScanDetailFragment here
            }
        }

        return root
    }
}
