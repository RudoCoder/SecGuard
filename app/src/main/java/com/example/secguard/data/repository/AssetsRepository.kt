package com.example.secguard.data.repository

import com.example.secguard.data.source.local.dao.AssetDao
import com.example.secguard.data.source.local.entity.AssetEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AssetsRepository @Inject constructor(
    private val assetDao: AssetDao
) {
    val allAssets: Flow<List<AssetEntity>> = assetDao.getAllAssets()

    suspend fun insertAsset(asset: AssetEntity) {
        assetDao.insert(asset)
    }

    suspend fun deleteAsset(asset: AssetEntity) {
        assetDao.delete(asset)
    }

    suspend fun clearAllAssets() {
        assetDao.clearAll()
    }
}
