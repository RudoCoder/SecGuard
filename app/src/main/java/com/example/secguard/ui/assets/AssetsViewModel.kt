package com.example.secguard.ui.assets

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

data class Asset(
    val id: String,
    val name: String,
    val type: String,
    val status: String
)

class AssetsViewModel : ViewModel() {

    private val _assets = MutableLiveData<List<Asset>>().apply {
        value = listOf(
            Asset("1", "Device A", "Workstation", "Secure"),
            Asset("2", "Device B", "Server", "At Risk"),
            Asset("3", "App X", "Application", "Needs Update"),
            Asset("4", "Device C", "Mobile", "Secure")
        )
    }
    val assets: LiveData<List<Asset>> = _assets
}
