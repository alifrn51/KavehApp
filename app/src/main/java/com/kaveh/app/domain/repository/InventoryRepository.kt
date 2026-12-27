package com.kaveh.app.domain.repository

import com.kaveh.app.core.util.AppResult
import com.kaveh.app.domain.model.CustomerInventoryItemModel
import com.kaveh.app.domain.model.InventoryStage
import kotlinx.coroutines.flow.Flow

interface InventoryRepository {
    fun getCustomerInventory(customerId: Long): Flow<List<CustomerInventoryItemModel>>
    fun getInventoryItem(customerId: Long, specId: Long, stage: InventoryStage): Flow<CustomerInventoryItemModel?>
    suspend fun convertSheetTransaction(
        customerId: Long,
        rawSpecId: Long,
        rawDeductionQty: Double,
        finishedGoodQty: Double,
        scrapQty: Double,
        processLossQty: Double,
        referenceId: Long
    ): AppResult<Unit>
}
