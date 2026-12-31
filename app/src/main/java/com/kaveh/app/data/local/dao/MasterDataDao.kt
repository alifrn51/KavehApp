package com.kaveh.app.data.local.dao
import androidx.room.*
import com.kaveh.app.data.local.entity.*
import kotlinx.coroutines.flow.Flow
@Dao
interface MasterDataDao {
    @Query("SELECT * FROM unit_definition ORDER BY id ASC")
    fun getAllUnits(): Flow<List<UnitDefinitionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUnit(unit: UnitDefinitionEntity): Long

    @Query("SELECT * FROM material_spec ORDER BY materialType ASC, thicknessMm ASC")
    fun getAllMaterialSpecs(): Flow<List<MaterialSpecEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMaterialSpec(spec: MaterialSpecEntity): Long
}