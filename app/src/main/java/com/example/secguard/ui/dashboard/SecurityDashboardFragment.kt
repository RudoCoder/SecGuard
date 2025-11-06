package com.example.secguard.ui.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.secguard.R

class SecurityDashboardFragment : Fragment() {

    private val viewModel: SecurityDashboardViewModel by viewModels()
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: XdrEventAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_security_dashboard, container, false)
        recyclerView = view.findViewById(R.id.dashboardRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(context)

        adapter = XdrEventAdapter(emptyList())
        recyclerView.adapter = adapter

        viewModel.events.observe(viewLifecycleOwner) { events ->
            adapter = XdrEventAdapter(events)
            recyclerView.adapter = adapter
        }

        return view
    }
}
