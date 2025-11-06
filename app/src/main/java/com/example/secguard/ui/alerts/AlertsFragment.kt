package com.example.secguard.ui.alerts

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.secguard.R

class AlertsFragment : Fragment() {

    private val alertsViewModel: AlertsViewModel by viewModels()
    private lateinit var recyclerView: RecyclerView
    private lateinit var alertsAdapter: AlertsAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate layout
        val root = inflater.inflate(R.layout.fragment_alerts, container, false)

        // Setup RecyclerView
        recyclerView = root.findViewById(R.id.alerts_recycler)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        alertsAdapter = AlertsAdapter()
        recyclerView.adapter = alertsAdapter

        // Observe data from ViewModel
        alertsViewModel.alerts.observe(viewLifecycleOwner) { alertsList ->
            alertsAdapter.submitList(alertsList)
        }

        return root
    }
}
