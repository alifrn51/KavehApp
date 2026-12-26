package com.kaveh.app.domain.calculator

import com.kaveh.app.core.util.AppError
import com.kaveh.app.core.util.AppResult

data class InvoiceTotals(
    val totalWageAmount: Long,
    val totalMaterialAmount: Long,
    val discountAmount: Long,
    val taxAmount: Long,
    val finalAmount: Long,
    val remainingBalance: Long
)

object InvoiceCalculator {

    fun calculateLineWage(quantity: Int, manualWagePerUnit: Long): AppResult<Long> {
        if (quantity <= 0) {
            return AppResult.Error(AppError.InvalidCalculation("Quantity must be greater than zero."))
        }
        if (manualWagePerUnit < 0) {
            return AppResult.Error(AppError.NegativeAmount("manualWagePerUnit", manualWagePerUnit))
        }
        return AppResult.Success(quantity.toLong() * manualWagePerUnit)
    }

    fun calculateInvoiceTotals(
        linesWageSum: Long,
        materialAmount: Long,
        discountAmount: Long,
        taxRatePercent: Double,
        alreadyPaidAmount: Long = 0L
    ): AppResult<InvoiceTotals> {
        if (linesWageSum < 0 || materialAmount < 0 || discountAmount < 0 || alreadyPaidAmount < 0) {
            return AppResult.Error(AppError.InvalidCalculation("Invoice monetary inputs cannot be negative."))
        }

        val grossAmount = linesWageSum + materialAmount
        val taxableBase = (grossAmount - discountAmount).coerceAtLeast(0L)
        val taxAmount = (taxableBase * (taxRatePercent / 100.0)).toLong()
        val finalAmount = taxableBase + taxAmount
        val remainingBalance = (finalAmount - alreadyPaidAmount).coerceAtLeast(0L)

        return AppResult.Success(
            InvoiceTotals(
                totalWageAmount = linesWageSum,
                totalMaterialAmount = materialAmount,
                discountAmount = discountAmount,
                taxAmount = taxAmount,
                finalAmount = finalAmount,
                remainingBalance = remainingBalance
            )
        )
    }
}
