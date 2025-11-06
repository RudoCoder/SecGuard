package com.example.secguard.data.repository

import android.content.Context
import com.example.secguard.data.source.local.dao.ThreatIntelDao
import com.example.secguard.data.source.local.entity.ThreatIntelEntity
import com.example.secguard.data.source.remote.threatintel.ThreatIntelClient
import com.example.secguard.storage.LogWriter
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class ThreatIntelRepository(
    private val dao: ThreatIntelDao,
    private val client: ThreatIntelClient,
    context: Context
) {

    private val logWriter = LogWriter(context)

    fun getAllThreats(): Flow<List<ThreatIntelEntity>> = dao.getAllThreats()

    suspend fun refreshThreats() {
        try {
            val threats = client.fetchMaliciousIPsOrDomains() // returns List<Pair<String, String>> (ip/domain, type)
                .map { (ipOrDomain, threatType) ->
                    ThreatIntelEntity(ipOrDomain = ipOrDomain, threatType = threatType)
                }

            // Insert into Room
            dao.insertAll(threats)

            // Log each threat to file
            threats.forEach { threat ->
                logWriter.writeLog(
                    tag = "ThreatIntel",
                    message = "Detected ${threat.threatType} -> ${threat.ipOrDomain}"
                )
            }

        } catch (e: Exception) {
            logWriter.writeLog("ThreatIntel", "Failed to refresh threats: ${e.localizedMessage}")
        }
    }
}
