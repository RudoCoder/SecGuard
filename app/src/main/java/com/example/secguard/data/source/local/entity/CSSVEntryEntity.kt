package com.example.secguard.data.source.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cssv_entries")
data class CSSVEntryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val cveId: String,
    val description: String,
    val severity: String,
    val publishedDate: Long,
    val modifiedDate: Long?
)
