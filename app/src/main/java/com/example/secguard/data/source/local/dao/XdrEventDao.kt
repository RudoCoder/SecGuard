package com.example.secguard.data.source.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.secguard.data.XdrEvent
import kotlinx.coroutines.flow.Flow

@Dao
interface XdrEventDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(event: XdrEvent)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(events: List<XdrEvent>)

    @Query("SELECT * FROM xdrev ent ORDER BY detectedAt DESC")
    fun getAllEvents(): Flow<List<XdrEvent>>

    @Query("SELECT * FROM xdrev ent WHERE id = :id LIMIT 1")
    fun getEventById(id: Int): Flow<XdrEvent?>

    @Query("DELETE FROM xdrev ent")
    suspend fun clearAll()
}
