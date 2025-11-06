// Project-level build.gradle.kts
plugins {
    id("com.android.application") version "8.12.1" apply false
    id("com.android.library") version "8.12.1" apply false
    kotlin("android") version "1.9.0" apply false
    kotlin("kapt") version "1.9.0" apply false
    id("androidx.navigation.safeargs.kotlin") version "2.7.3" apply false
}

tasks.register("clean", Delete::class) {
    delete(rootProject.buildDir)
}

