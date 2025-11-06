package com.example.secguard.ui.settings

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.secguard.databinding.FragmentSettingsBinding

class SettingsFragment : Fragment() {

    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!
    private val viewModel: SettingsViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.settings_recycler.layoutManager = LinearLayoutManager(requireContext())

        viewModel.settings.observe(viewLifecycleOwner) { settingsList ->
            val adapter = SettingsAdapter(settingsList) { clickedItem ->
                // Handle click: open detail page or toggle option
                // Example: show a toast
                // Toast.makeText(requireContext(), clickedItem.title, Toast.LENGTH_SHORT).show()
            }
            binding.settings_recycler.adapter = adapter
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
