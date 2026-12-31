package com.kaveh.app.data.local.dao
import androidx.room.*
import com.kaveh.app.data.local.entity.*
import kotlinx.coroutines.flow.Flow
@Dao
interface InventoryDao {
    @Query("SELECT * FROM customer_inventory_item WHERE customerId = :customerId")
    fun getCustomerInventory(customerId: Long): Flow<List<CustomerInventoryItemEntity>>

    @Query("SELECT * FROM customer_inventory_item WHERE customerId = :customerId AND materialSpecId = :materialSpecId AND stage = :stage LIMIT 1")
    suspend fun getInventoryItem(customerId: Long, materialSpecId: Long, stage: String): CustomerInventoryItemEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertInventoryItem(item: CustomerInventoryItemEntity): Long

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertLedgerEntry(entry: InventoryLedgerEntryEntity): Long
}