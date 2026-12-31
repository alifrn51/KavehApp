package com.kaveh.app.data.repository
import com.kaveh.app.data.local.dao.MasterDataDao
import com.kaveh.app.di.IoDispatcher
import com.kaveh.app.domain.model.MaterialSpecModel
import com.kaveh.app.domain.model.UnitDefinitionModel
import com.kaveh.app.domain.repository.MasterDataRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject

class MasterDataRepositoryImpl @Inject constructor(
    private val masterDataDao: MasterDataDao,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher
) : MasterDataRepository {
    override fun getAllUnits(): Flow<List<UnitDefinitionModel>> {
        return masterDataDao.getAllUnits().map { list -> list.map { it.toDomain() } }
    }

    override suspend fun insertUnit(unit: UnitDefinitionModel): Long = withContext(ioDispatcher) {
        masterDataDao.insertUnit(unit.toEntity())
    }

    override fun getAllMaterialSpecs(): Flow<List<MaterialSpecModel>> {
        return masterDataDao.getAllMaterialSpecs().map { list -> list.map { it.toDomain() } }
    }

    override suspend fun insertMaterialSpec(spec: MaterialSpecModel): Long = withContext(ioDispatcher) {
        masterDataDao.insertMaterialSpec(spec.toEntity())
    }
}