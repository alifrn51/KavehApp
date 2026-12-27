package com.kaveh.app.domain.repository

import com.kaveh.app.domain.model.DepreciationEntryModel
import com.kaveh.app.domain.model.EquipmentAssetModel
import kotlinx.coroutines.flow.Flow

interface AssetRepository {
    fun getAllAssets(): Flow<List<EquipmentAssetModel>>
    suspend fun insertAsset(asset: EquipmentAssetModel): Long
    suspend fun recordDepreciation(entry: DepreciationEntryModel): Long
}
