@Database(
    entities = [
        AlertEntity::class,
        AssetEntity::class,
        IncidentEntity::class,
        VulnerabilityEntity::class,
        ThreatIntelEntity::class,
        CSSVEntryEntity::class,
        XdrEventEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class SecGuardDb : RoomDatabase() {

    abstract fun alertDao(): AlertDao
    abstract fun assetDao(): AssetDao
    abstract fun incidentDao(): IncidentDao
    abstract fun vulnerabilityDao(): VulnerabilityDao
    abstract fun threatIntelDao(): ThreatIntelDao
    abstract fun cssvEntryDao(): CSSVEntryDao
    abstract fun xdrEventDao(): XdrEventDao

    companion object {
        @Volatile
        private var INSTANCE: SecGuardDb? = null

        fun getDatabase(context: Context): SecGuardDb {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    SecGuardDb::class.java,
                    "secguard_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
