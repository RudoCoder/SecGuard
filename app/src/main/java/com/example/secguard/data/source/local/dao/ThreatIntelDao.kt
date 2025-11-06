package com.example.secguard.data.source.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.secguard.data.source.local.entity.ThreatIntelEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ThreatIntelDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertThreat(threat: ThreatIntelEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(threats: List<ThreatIntelEntity>)

    @Query("SELECT * FROM threat_intel ORDER BY detectedAt DESC")
    fun getAllThreats(): Flow<List<ThreatIntelEntity>>

    @Query("DELETE FROM threat_intel")
    suspend fun clearAll()
}
