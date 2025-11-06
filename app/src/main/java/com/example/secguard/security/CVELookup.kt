package com.example.secguard.security

import android.util.Log

data class CVEEntry(val cveId: String, val description: String, val severity: String)

object CVELookup {

    private val cveDatabase = listOf(
        CVEEntry("CVE-2025-0001", "OS kernel privilege escalation", "High"),
        CVEEntry("CVE-2025-0002", "App component vulnerability", "Medium")
    )

    /** Actively used in VmdrEngine */
    fun lookup(cveId: String): CVEEntry? {
        val result = cveDatabase.find { it.cveId == cveId }
        Log.d("CVELookup", "CVE Lookup: $cveId -> $result")
        return result
    }

    fun getAllHighSeverityCVEs(): List<CVEEntry> {
        return cveDatabase.filter { it.severity == "High" }
    }
}

