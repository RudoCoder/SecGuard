package com.example.secguard.ui.threats

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.secguard.databinding.FragmentThreatsBinding
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class ThreatsFragment : Fragment() {

    private var _binding: FragmentThreatsBinding? = null
    private val binding get() = _binding!!

    private val viewModel: ThreatsViewModel by viewModels()
    private lateinit var adapter: ThreatsAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentThreatsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = ThreatsAdapter()
        binding.recyclerViewThreats.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerViewThreats.adapter = adapter

        // Collect live Flow from ViewModel
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.allThreats.collectLatest { threats ->
                adapter.submitList(threats)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
