package com.example.secguard.ui.alerts

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

data class SecurityAlert(
    val id: String,
    val title: String,
    val description: String,
    val timestamp: String,
    val severity: String
)

class AlertsViewModel : ViewModel() {

    private val _alerts = MutableLiveData<List<SecurityAlert>>().apply {
        value = listOf(
            SecurityAlert("1", "Suspicious Login", "Failed login attempt from unknown IP", "2025-08-20 03:45", "High"),
            SecurityAlert("2", "Malware Detected", "Malware found in email attachment", "2025-08-19 16:20", "Critical"),
            SecurityAlert("3", "Unusual Traffic", "Outbound traffic spike detected", "2025-08-19 09:15", "Medium")
        )
    }
    val alerts: LiveData<List<SecurityAlert>> = _alerts
}
