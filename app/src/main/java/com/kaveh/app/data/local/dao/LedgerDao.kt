package com.kaveh.app.data.local.dao
import androidx.room.*
import com.kaveh.app.data.local.entity.*
import kotlinx.coroutines.flow.Flow
@Dao
interface LedgerDao {
    @Query("SELECT * FROM ledger_entry WHERE customerId = :customerId ORDER BY createdAt DESC")
    fun getCustomerLedger(customerId: Long): Flow<List<LedgerEntryEntity>>

    @Query("SELECT * FROM ledger_entry WHERE employeeId = :employeeId ORDER BY createdAt DESC")
    fun getEmployeeLedger(employeeId: Long): Flow<List<LedgerEntryEntity>>

    @Query("SELECT * FROM ledger_entry WHERE thirdPartyId = :thirdPartyId ORDER BY createdAt DESC")
    fun getThirdPartyLedger(thirdPartyId: Long): Flow<List<LedgerEntryEntity>>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertLedgerEntry(entry: LedgerEntryEntity): Long
}