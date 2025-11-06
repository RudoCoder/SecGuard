package com.example.secguard.security

import android.util.Log

data class CSSVEntry(val id: String, val software: String, val description: String, val severity: String)

object CSSVLookup {

    private val cssvDatabase = listOf(
        CSSVEntry("CSSV-2025-001", "ExampleApp", "Buffer overflow in ExampleApp", "High"),
        CSSVEntry("CSSV-2025-002", "AnotherApp", "Improper input validation", "Medium")
    )

    fun lookup(id: String): CSSVEntry? {
        val result = cssvDatabase.find { it.id == id }
        Log.d("CSSVLookup", "CSSV Lookup: $id -> $result")
        return result
    }

    fun getAllHighSeverityCSSVs(): List<CSSVEntry> {
        return cssvDatabase.filter { it.severity == "High" }
    }
}
