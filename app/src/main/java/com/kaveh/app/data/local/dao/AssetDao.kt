package com.kaveh.app.data.local.dao
import androidx.room.*
import com.kaveh.app.data.local.entity.*
import kotlinx.coroutines.flow.Flow
@Dao
interface AssetDao {
    @Query("SELECT * FROM equipment_asset ORDER BY name ASC")
    fun getAllAssets(): Flow<List<EquipmentAssetEntity>>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertAsset(asset: EquipmentAssetEntity): Long

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertDepreciation(entry: DepreciationEntryEntity): Long
}