package com.example.secguard.ui.assets

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.navArgs
import com.example.secguard.R

class AssetDetailFragment : Fragment() {

    private val args: AssetDetailFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_asset_detail, container, false)

        val nameText: TextView = view.findViewById(R.id.asset_detail_name)
        val descText: TextView = view.findViewById(R.id.asset_detail_description)

        nameText.text = args.assetName
        descText.text = args.assetDescription

        return view
    }
}
