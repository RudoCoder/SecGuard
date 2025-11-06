package com.example.secguard.data.source.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "incidents")
data class IncidentEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val incidentType: String,
    val description: String,
    val status: String,
    val detectedAt: Long,
    val resolvedAt: Long? = null
)
