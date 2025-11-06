package com.example.secguard.ui.scans

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class ScansViewModel : ViewModel() {

    private val _scans = MutableLiveData<List<ScanItem>>(
        listOf(
            ScanItem("Full System Scan", "Last scan: Today 10:00 AM, no threats detected."),
            ScanItem("Quick Scan", "Last scan: Yesterday 8:30 PM, 2 suspicious files found."),
            ScanItem("Network Scan", "Last scan: Today 9:45 AM, no issues detected."),
            ScanItem("Email Scan", "Last scan: Yesterday 11:20 AM, phishing email blocked."),
            ScanItem("App Scan", "Last scan: Today 8:00 AM, 1 vulnerable app detected.")
        )
    )

    val scans: LiveData<List<ScanItem>> = _scans
}
