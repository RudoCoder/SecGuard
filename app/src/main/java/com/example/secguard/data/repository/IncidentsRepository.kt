package com.example.secguard.data.repository

import com.example.secguard.data.source.local.dao.IncidentDao
import com.example.secguard.data.source.local.entity.IncidentEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class IncidentsRepository @Inject constructor(
    private val incidentDao: IncidentDao
) {
    val allIncidents: Flow<List<IncidentEntity>> = incidentDao.getAllIncidents()

    suspend fun insertIncident(incident: IncidentEntity) {
        incidentDao.insert(incident)
    }

    suspend fun deleteIncident(incident: IncidentEntity) {
        incidentDao.delete(incident)
    }

    suspend fun clearAllIncidents() {
        incidentDao.clearAll()
    }
}
