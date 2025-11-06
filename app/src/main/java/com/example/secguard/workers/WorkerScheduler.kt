package com.example.secguard.workers

import android.content.Context
import androidx.work.*
import java.util.concurrent.TimeUnit

object WorkerScheduler {

    private const val CONTINUOUS_SCAN_WORK_NAME = "ContinuousScanWorker"
    private const val EASM_DISCOVERY_WORK_NAME = "EasmDiscoveryWorker"
    private const val LOG_AUDIT_WORK_NAME = "LogAuditWorker"

    fun scheduleWorkers(context: Context) {
        val workManager = WorkManager.getInstance(context)

        // Constraints: network required for scanning & discovery
        val networkConstraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .build()

        // 1️⃣ Continuous Scan Worker - repeat every 15 minutes
        val continuousScanRequest = PeriodicWorkRequestBuilder<ContinuousScanWorker>(
            15, TimeUnit.MINUTES
        )
            .setConstraints(networkConstraints)
            .build()

        workManager.enqueueUniquePeriodicWork(
            CONTINUOUS_SCAN_WORK_NAME,
            ExistingPeriodicWorkPolicy.KEEP,
            continuousScanRequest
        )

        // 2️⃣ EASM Discovery Worker - repeat every 1 hour
        val easmDiscoveryRequest = PeriodicWorkRequestBuilder<EasmDiscoveryWorker>(
            1, TimeUnit.HOURS
        )
            .setConstraints(networkConstraints)
            .build()

        workManager.enqueueUniquePeriodicWork(
            EASM_DISCOVERY_WORK_NAME,
            ExistingPeriodicWorkPolicy.KEEP,
            easmDiscoveryRequest
        )

        // 3️⃣ Log Audit Worker - repeat every 6 hours
        val logAuditRequest = PeriodicWorkRequestBuilder<LogAuditWorker>(
            6, TimeUnit.HOURS
        )
            .setConstraints(networkConstraints)
            .build()

        workManager.enqueueUniquePeriodicWork(
            LOG_AUDIT_WORK_NAME,
            ExistingPeriodicWorkPolicy.KEEP,
            logAuditRequest
        )
    }
}
