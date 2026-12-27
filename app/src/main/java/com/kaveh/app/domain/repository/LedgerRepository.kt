package com.kaveh.app.domain.repository

import com.kaveh.app.domain.model.LedgerEntryModel
import kotlinx.coroutines.flow.Flow

interface LedgerRepository {
    fun getCustomerLedger(customerId: Long): Flow<List<LedgerEntryModel>>
    fun getEmployeeLedger(employeeId: Long): Flow<List<LedgerEntryModel>>
    fun getThirdPartyLedger(thirdPartyId: Long): Flow<List<LedgerEntryModel>>
    suspend fun insertLedgerEntry(entry: LedgerEntryModel): Long
}
