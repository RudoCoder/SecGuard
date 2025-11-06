package com.example.secguard.data.source.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "threat_intel")
data class ThreatIntelEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val ipOrDomain: String,
    val threatType: String,
    val detectedAt: Long = System.currentTimeMillis()
)
