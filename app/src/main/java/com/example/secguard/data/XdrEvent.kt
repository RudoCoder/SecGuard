package com.example.secguard.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * Entity representing an XDR (Extended Detection and Response) security event.
 * Stored locally in Room and retrievable via Retrofit API.
 */
@JsonClass(generateAdapter = true)
@Entity(tableName = "xdr_events")
data class XdrEvent(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,

    @Json(name = "event_type")
    val eventType: String, // e.g., "NETWORK_THREAT", "PHISHING", "MALWARE"

    @Json(name = "source_ip")
    val sourceIp: String,

    @Json(name = "destination_ip")
    val destinationIp: String,

    @Json(name = "timestamp")
    val timestamp: Long, // event time in millis

    @Json(name = "status")
    val status: String, // e.g., "DETECTED", "BLOCKED", "RESOLVED"

    @Json(name = "details")
    val details: String? = null
)
