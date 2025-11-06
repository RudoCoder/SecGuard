package com.example.secguard.data.source.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.secguard.data.source.local.dao.*
import com.example.secguard.data.source.local.entity.*

@Database(
    entities = [
        AlertEntity::class,
        AssetEntity::class,
        IncidentEntity::class,
        VulnerabilityEntity::class,
        CSSVEntryEntity::class,
        XdrEventEntity::class,
        ThreatIntelEntity::class  // <-- new entity
    ],
    version = 1,
    exportSchema = false
)
abstract class SecGuardDb : RoomDatabase() {

    abstract fun alertDao(): AlertDao
    abstract fun assetDao(): AssetDao
    abstract fun incidentDao(): IncidentDao
    abstract fun vulnerabilityDao(): VulnerabilityDao
    abstract fun cssvEntryDao(): CSSVEntryDao
    abstract fun xdrEventDao(): XdrEventDao
    abstract fun threatIntelDao(): ThreatIntelDao  // <-- new DAO

    companion object {
        @Volatile
        private var INSTANCE: SecGuardDb? = null

        fun getDatabase(context: Context): SecGuardDb {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    SecGuardDb::class.java,
                    "secguard.db"
                ).fallbackToDestructiveMigration() // Safe for development
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
