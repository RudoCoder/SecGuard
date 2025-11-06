package com.example.secguard.ui.assets

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.secguard.R

class AssetsFragment : Fragment() {

    private val assetsViewModel: AssetsViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val root = inflater.inflate(R.layout.fragment_assets, container, false)
        val recyclerView: RecyclerView = root.findViewById(R.id.assets_recycler)

        val adapter = AssetsAdapter { asset ->
            val action = AssetsFragmentDirections
                .actionAssetsFragmentToAssetDetailFragment(
                    assetName = asset.name,
                    assetDescription = asset.description
                )
            findNavController().navigate(action)
        }

        recyclerView.layoutManager = LinearLayoutManager(context)
        recyclerView.adapter = adapter

        assetsViewModel.assets.observe(viewLifecycleOwner) {
            adapter.submitList(it)
        }

        return root
    }
}
