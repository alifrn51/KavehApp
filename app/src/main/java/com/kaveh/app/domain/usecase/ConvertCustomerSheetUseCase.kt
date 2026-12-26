package com.kaveh.app.domain.usecase

import com.kaveh.app.core.util.AppResult
import com.kaveh.app.domain.calculator.InventoryCalculator
import com.kaveh.app.domain.repository.InventoryRepository
import javax.inject.Inject

class ConvertCustomerSheetUseCase @Inject constructor(
    private val inventoryRepository: InventoryRepository
) {
    suspend operator fun invoke(
        customerId: Long,
        rawSpecId: Long,
        rawWeightKg: Double,
        finishedGoodQty: Double,
        finishedWeightKg: Double,
        scrapQty: Double,
        scrapWeightKg: Double,
        processLossQty: Double,
        referenceId: Long
    ): AppResult<Unit> {
        val balanceResult = InventoryCalculator.verifyConversionBalance(
            rawWeightKg = rawWeightKg,
            finishedWeightKg = finishedWeightKg,
            scrapWeightKg = scrapWeightKg,
            processLossWeightKg = processLossQty
        )
        if (balanceResult is AppResult.Error) {
            return balanceResult
        }

        return inventoryRepository.convertSheetTransaction(
            customerId = customerId,
            rawSpecId = rawSpecId,
            rawDeductionQty = rawWeightKg,
            finishedGoodQty = finishedGoodQty,
            scrapQty = scrapQty,
            processLossQty = processLossQty,
            referenceId = referenceId
        )
    }
}
