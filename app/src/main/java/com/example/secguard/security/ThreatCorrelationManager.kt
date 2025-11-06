package com.example.secguard.security

import android.util.Log

object ThreatCorrelationManager {

    fun correlateAndPrioritizeEvents(events: List<XdrEvent>): List<XdrEvent> {
        val highSeverity = events.filter { it.severity == "High" }
        Log.d("ThreatCorrelation", "Correlated High Severity Events: $highSeverity")
        return highSeverity
    }
}
