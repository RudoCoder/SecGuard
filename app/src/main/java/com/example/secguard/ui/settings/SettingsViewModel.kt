package com.example.secguard.ui.settings

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

data class SettingItem(
    val title: String,
    val description: String
)

class SettingsViewModel : ViewModel() {

    private val _settings = MutableLiveData<List<SettingItem>>()
    val settings: LiveData<List<SettingItem>> = _settings

    init {
        // Dummy settings data
        _settings.value = listOf(
            SettingItem("Enable Notifications", "Turn on or off app notifications"),
            SettingItem("Scan Frequency", "Set how often SecGuard scans the network"),
            SettingItem("Auto-Update", "Enable automatic updates for SecGuard"),
            SettingItem("Privacy Mode", "Limit data sharing with external services"),
            SettingItem("Theme", "Choose Light or Dark mode")
        )
    }
}
