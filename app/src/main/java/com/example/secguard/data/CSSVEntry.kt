package com.example.secguard.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * Entity representing a Critical Security System Vulnerability (CSSV) entry.
 * This is persisted in the local Room database and also fetched via Retrofit from backend APIs.
 */
@JsonClass(generateAdapter = true)
@Entity(tableName = "cssv_entries")
data class CSSVEntry(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,

    @Json(name = "title")
    val title: String,

    @Json(name = "description")
    val description: String,

    @Json(name = "severity")
    val severity: String, // LOW, MEDIUM, HIGH, CRITICAL

    @Json(name = "detected_at")
    val detectedAt: Long, // timestamp in millis

    @Json(name = "remediation")
    val remediation: String? = null
)
