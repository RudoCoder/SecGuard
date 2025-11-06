package com.example.secguard.security

import java.util.*

data class XdrEvent(
    val id: String = UUID.randomUUID().toString(),
    val timestamp: Long = System.currentTimeMillis(),
    val type: String,
    val source: String,
    val details: String,
    val severity: String
)

object XdrEventModels {

    private val events = mutableListOf<XdrEvent>()

    fun logEvent(event: XdrEvent) {
        events.add(event)
    }

    fun getAllEvents(): List<XdrEvent> = events
}
