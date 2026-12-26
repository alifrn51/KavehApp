package com.kaveh.app.domain.calculator

import com.kaveh.app.core.util.AppError
import com.kaveh.app.core.util.AppResult
import kotlin.math.abs

object InventoryCalculator {

    private const val WEIGHT_EPSILON = 0.0001

    /**
     * Enforces conservation of material: RAW_SHEET = FINISHED_GOOD + REUSABLE_SCRAP + PROCESS_LOSS
     */
    fun verifyConversionBalance(
        rawWeightKg: Double,
        finishedWeightKg: Double,
        scrapWeightKg: Double,
        processLossWeightKg: Double
    ): AppResult<Unit> {
        if (rawWeightKg <= 0.0) {
            return AppResult.Error(AppError.InvalidCalculation("Raw sheet weight must be greater than zero."))
        }
        if (finishedWeightKg < 0.0 || scrapWeightKg < 0.0 || processLossWeightKg < 0.0) {
            return AppResult.Error(AppError.InvalidCalculation("Output weights cannot be negative."))
        }

        val outputSum = finishedWeightKg + scrapWeightKg + processLossWeightKg
        val diff = abs(rawWeightKg - outputSum)

        return if (diff <= WEIGHT_EPSILON) {
            AppResult.Success(Unit)
        } else {
            AppResult.Error(
                AppError.InvalidCalculation(
                    "Material balance mismatch: Raw weight ($rawWeightKg kg) != Outputs sum ($outputSum kg)."
                )
            )
        }
    }

    /**
     * Rejects stock deduction if requested quantity exceeds available stock, avoiding negative stock balances.
     */
    fun validateStockDeduction(
        stageName: String,
        currentStock: Double,
        requestedDeduction: Double
    ): AppResult<Double> {
        if (requestedDeduction <= 0.0) {
            return AppResult.Error(AppError.InvalidCalculation("Deduction quantity must be positive."))
        }
        if (currentStock < requestedDeduction) {
            return AppResult.Error(
                AppError.InsufficientStock(
                    stage = stageName,
                    availableQuantity = currentStock,
                    requestedQuantity = requestedDeduction
                )
            )
        }
        return AppResult.Success(currentStock - requestedDeduction)
    }
}
