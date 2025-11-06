package com.example.secguard.data.source.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "xdr_events")
data class XdrEventEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val eventId: String,
    val category: String,
    val description: String,
    val source: String,
    val timestamp: Long
)
