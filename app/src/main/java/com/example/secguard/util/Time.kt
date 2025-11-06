package com.example.secguard.util

import java.text.SimpleDateFormat
import java.util.*

/**
 * Utility functions for time formatting
 */
object Time {

    private const val DEFAULT_PATTERN = "yyyy-MM-dd HH:mm:ss"

    fun now(pattern: String = DEFAULT_PATTERN, locale: Locale = Locale.getDefault()): String {
        val sdf = SimpleDateFormat(pattern, locale)
        return sdf.format(Date())
    }

    fun format(date: Date, pattern: String = DEFAULT_PATTERN, locale: Locale = Locale.getDefault()): String {
        val sdf = SimpleDateFormat(pattern, locale)
        return sdf.format(date)
    }

    fun parse(timeString: String, pattern: String = DEFAULT_PATTERN, locale: Locale = Locale.getDefault()): Date? {
        return try {
            val sdf = SimpleDateFormat(pattern, locale)
            sdf.parse(timeString)
        } catch (e: Exception) {
            null
        }
    }
}
