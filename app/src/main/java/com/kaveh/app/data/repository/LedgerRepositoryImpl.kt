package com.kaveh.app.data.repository
import com.kaveh.app.data.local.dao.LedgerDao
import com.kaveh.app.di.IoDispatcher
import com.kaveh.app.domain.model.LedgerEntryModel
import com.kaveh.app.domain.repository.LedgerRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject

class LedgerRepositoryImpl @Inject constructor(
    private val ledgerDao: LedgerDao,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher
) : LedgerRepository {
    override fun getCustomerLedger(customerId: Long): Flow<List<LedgerEntryModel>> {
        return ledgerDao.getCustomerLedger(customerId).map { list -> list.map { it.toDomain() } }
    }

    override fun getEmployeeLedger(employeeId: Long): Flow<List<LedgerEntryModel>> {
        return ledgerDao.getEmployeeLedger(employeeId).map { list -> list.map { it.toDomain() } }
    }

    override fun getThirdPartyLedger(thirdPartyId: Long): Flow<List<LedgerEntryModel>> {
        return ledgerDao.getThirdPartyLedger(thirdPartyId).map { list -> list.map { it.toDomain() } }
    }

    override suspend fun insertLedgerEntry(entry: LedgerEntryModel): Long = withContext(ioDispatcher) {
        ledgerDao.insertLedgerEntry(entry.toEntity())
    }
}