# Keep Kotlin metadata
-keepclassmembers class kotlin.Metadata { *; }

# Room
-keep class androidx.room.** { *; }
-keep class androidx.sqlite.db.SupportSQLiteOpenHelper { *; }

# Keep model classes used by Gson/Retrofit
-keep class com.secguard.data.source.remote.** { *; }
-keep class com.secguard.data.source.local.entity.** { *; }

# Keep coroutines
-keepclassmembers class kotlinx.coroutines.** { *; }

# Keep all Activities and Fragments
-keep class com.secguard.ui.** { *; }

# Optional: Keep log statements during debugging (remove in production)
-assumenosideeffects class android.util.Log {
    public static *** d(...);
    public static *** v(...);
}
