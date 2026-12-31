package com.kaveh.app.data.repository
import com.kaveh.app.data.local.dao.AssetDao
import com.kaveh.app.di.IoDispatcher
import com.kaveh.app.domain.model.DepreciationEntryModel
import com.kaveh.app.domain.model.EquipmentAssetModel
import com.kaveh.app.domain.repository.AssetRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject

class AssetRepositoryImpl @Inject constructor(
    private val assetDao: AssetDao,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher
) : AssetRepository {
    override fun getAllAssets(): Flow<List<EquipmentAssetModel>> {
        return assetDao.getAllAssets().map { list -> list.map { it.toDomain() } }
    }

    override suspend fun insertAsset(asset: EquipmentAssetModel): Long = withContext(ioDispatcher) {
        assetDao.insertAsset(asset.toEntity())
    }

    override suspend fun recordDepreciation(entry: DepreciationEntryModel): Long = withContext(ioDispatcher) {
        assetDao.insertDepreciation(entry.toEntity())
    }
}
