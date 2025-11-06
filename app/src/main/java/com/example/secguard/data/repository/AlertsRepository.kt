package com.example.secguard.data.repository

import com.example.secguard.data.source.local.dao.AlertDao
import com.example.secguard.data.source.local.entity.AlertEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AlertsRepository @Inject constructor(
    private val alertDao: AlertDao
) {
    val allAlerts: Flow<List<AlertEntity>> = alertDao.getAllAlerts()

    suspend fun insertAlert(alert: AlertEntity) {
        alertDao.insert(alert)
    }

    suspend fun deleteAlert(alert: AlertEntity) {
        alertDao.delete(alert)
    }

    suspend fun clearAllAlerts() {
        alertDao.clearAll()
    }
}
