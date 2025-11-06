package com.example.secguard.data.repository

import com.example.secguard.data.source.local.dao.VulnerabilityDao
import com.example.secguard.data.source.local.entity.VulnerabilityEntity
import com.example.secguard.data.source.remote.nvd.NvdApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class VulnerabilitiesRepository @Inject constructor(
    private val vulnerabilityDao: VulnerabilityDao,
    private val nvdApi: NvdApi
) {
    val allVulnerabilities: Flow<List<VulnerabilityEntity>> = vulnerabilityDao.getAllVulnerabilities()

    suspend fun insertVulnerability(vuln: VulnerabilityEntity) {
        vulnerabilityDao.insert(vuln)
    }

    suspend fun deleteVulnerability(vuln: VulnerabilityEntity) {
        vulnerabilityDao.delete(vuln)
    }

    suspend fun clearAllVulnerabilities() {
        vulnerabilityDao.clearAll()
    }

    // Fetch live vulnerabilities from NVD API and save to DB
    suspend fun refreshVulnerabilities(cveId: String? = null) = withContext(Dispatchers.IO) {
        val response = nvdApi.getCVEFeed(cveId ?: "")
        if (response.isSuccessful) {
            response.body()?.result?.CVE_Items?.forEach { item ->
                val entity = VulnerabilityEntity(
                    id = item.cve.CVE_data_meta.ID,
                    description = item.cve.description.description_data.firstOrNull()?.value ?: "No description",
                    publishedDate = item.publishedDate ?: "",
                    lastModifiedDate = item.lastModifiedDate ?: ""
                )
                insertVulnerability(entity)
            }
        }
    }
}
