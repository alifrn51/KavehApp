package com.kaveh.app.domain.repository

import com.kaveh.app.domain.model.MaterialSpecModel
import com.kaveh.app.domain.model.UnitDefinitionModel
import kotlinx.coroutines.flow.Flow

interface MasterDataRepository {
    fun getAllUnits(): Flow<List<UnitDefinitionModel>>
    suspend fun insertUnit(unit: UnitDefinitionModel): Long
    fun getAllMaterialSpecs(): Flow<List<MaterialSpecModel>>
    suspend fun insertMaterialSpec(spec: MaterialSpecModel): Long
}
