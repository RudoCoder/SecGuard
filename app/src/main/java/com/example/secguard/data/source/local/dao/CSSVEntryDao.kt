package com.example.secguard.data.source.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.secguard.data.CSSVEntry
import kotlinx.coroutines.flow.Flow

@Dao
interface CSSVEntryDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entry: CSSVEntry)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(entries: List<CSSVEntry>)

    @Query("SELECT * FROM cssventry ORDER BY timestamp DESC")
    fun getAllEntries(): Flow<List<CSSVEntry>>

    @Query("SELECT * FROM cssventry WHERE id = :id LIMIT 1")
    fun getEntryById(id: Int): Flow<CSSVEntry?>

    @Query("DELETE FROM cssventry")
    suspend fun clearAll()
}
