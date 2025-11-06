package com.example.secguard.storage

import android.content.Context
import android.util.Log
import java.io.File
import java.io.FileWriter
import java.io.IOException
import java.text.SimpleDateFormat
import java.util.*

class LogWriter(private val context: Context) {

    private val logDir = File(context.filesDir, "logs").apply {
        if (!exists()) mkdirs()
    }

    private val dateFormatter = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())

    fun writeLog(tag: String, message: String) {
        val timestamp = dateFormatter.format(Date())
        val logMessage = "$timestamp [$tag]: $message\n"

        // Write to log file
        try {
            val logFile = File(logDir, "secguard.log")
            FileWriter(logFile, true).use { it.append(logMessage) }
        } catch (e: IOException) {
            Log.e("LogWriter", "Failed to write log", e)
        }

        // Also print to Logcat
        Log.d(tag, message)
    }

    fun clearLogs() {
        logDir.listFiles()?.forEach { it.delete() }
    }

    fun getLogs(): List<String> {
        val logFile = File(logDir, "secguard.log")
        return if (logFile.exists()) logFile.readLines() else emptyList()
    }
}
