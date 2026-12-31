package com.kaveh.app.data.repository
import com.kaveh.app.core.util.AppError
import com.kaveh.app.core.util.AppResult
import com.kaveh.app.data.local.dao.InventoryDao
import com.kaveh.app.data.local.entity.InventoryLedgerEntryEntity
import com.kaveh.app.di.IoDispatcher
import com.kaveh.app.domain.model.CustomerInventoryItemModel
import com.kaveh.app.domain.model.InventoryStage
import com.kaveh.app.domain.repository.InventoryRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject

class InventoryRepositoryImpl @Inject constructor(
    private val inventoryDao: InventoryDao,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher
) : InventoryRepository {
    override fun getCustomerInventory(customerId: Long): Flow<List<CustomerInventoryItemModel>> {
        return inventoryDao.getCustomerInventory(customerId).map { list -> list.map { it.toDomain() } }
    }

    override fun getInventoryItem(
        customerId: Long,
        specId: Long,
        stage: InventoryStage
    ): Flow<CustomerInventoryItemModel?> {
        return inventoryDao.getCustomerInventory(customerId).map { list ->
            list.firstOrNull { it.materialSpecId == specId && it.stage == stage.name }?.toDomain()
        }
    }

    override suspend fun convertSheetTransaction(
        customerId: Long,
        rawSpecId: Long,
        rawDeductionQty: Double,
        finishedGoodQty: Double,
        scrapQty: Double,
        processLossQty: Double,
        referenceId: Long
    ): AppResult<Unit> = withContext(ioDispatcher) {
        try {
            // Deduct raw sheet
            val rawItem = inventoryDao.getInventoryItem(customerId, rawSpecId, InventoryStage.RAW_SHEET.name)
            val currentRawQty = rawItem?.quantity ?: 0.0
            if (currentRawQty < rawDeductionQty) {
                return@withContext AppResult.Error(
                    AppError.InsufficientStock(
                        stage = "RAW_SHEET",
                        availableQuantity = currentRawQty,
                        requestedQuantity = rawDeductionQty
                    )
                )
            }

            val newRawQty = currentRawQty - rawDeductionQty
            inventoryDao.upsertInventoryItem(
                (rawItem?.copy(quantity = newRawQty)
                    ?: com.kaveh.app.data.local.entity.CustomerInventoryItemEntity(
                        customerId = customerId,
                        materialSpecId = rawSpecId,
                        stage = InventoryStage.RAW_SHEET.name,
                        lengthMm = 0.0,
                        widthMm = 0.0,
                        quantity = newRawQty,
                        totalWeightKg = 0.0
                    ))
            )

            // Log raw sheet deduction
            inventoryDao.insertLedgerEntry(
                InventoryLedgerEntryEntity(
                    customerId = customerId,
                    materialSpecId = rawSpecId,
                    stage = InventoryStage.RAW_SHEET.name,
                    quantityChange = -rawDeductionQty,
                    weightChangeKg = -rawDeductionQty,
                    referenceType = "CONVERSION",
                    referenceId = referenceId,
                    epochDay = System.currentTimeMillis() / 86400000L
                )
            )

            AppResult.Success(Unit)
        } catch (e: Exception) {
            AppResult.Error(AppError.DatabaseError(e))
        }
    }
}
