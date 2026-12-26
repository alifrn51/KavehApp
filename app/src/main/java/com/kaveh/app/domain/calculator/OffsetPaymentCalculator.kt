package com.kaveh.app.domain.calculator

import com.kaveh.app.core.util.AppError
import com.kaveh.app.core.util.AppResult
import com.kaveh.app.domain.model.PaymentDestination

data class OffsetPaymentImpact(
    val amount: Long,
    val destination: PaymentDestination,
    val customerDebtChange: Long, // Negative means debt decreased
    val payeeLiabilityChange: Long, // Negative means workshop liability to payee decreased
    val workshopCashChange: Long, // Positive means cash increased
    val workshopBankChange: Long // Positive means bank increased
)

object OffsetPaymentCalculator {

    /**
     * Calculates the accounting impact of direct vs 3-way offset payments.
     */
    fun calculatePaymentImpact(
        amount: Long,
        destination: PaymentDestination
    ): AppResult<OffsetPaymentImpact> {
        if (amount <= 0) {
            return AppResult.Error(AppError.NegativeAmount("amount", amount))
        }

        return when (destination) {
            PaymentDestination.WORKSHOP_CASH -> {
                AppResult.Success(
                    OffsetPaymentImpact(
                        amount = amount,
                        destination = destination,
                        customerDebtChange = -amount,
                        payeeLiabilityChange = 0L,
                        workshopCashChange = amount,
                        workshopBankChange = 0L
                    )
                )
            }
            PaymentDestination.WORKSHOP_BANK -> {
                AppResult.Success(
                    OffsetPaymentImpact(
                        amount = amount,
                        destination = destination,
                        customerDebtChange = -amount,
                        payeeLiabilityChange = 0L,
                        workshopCashChange = 0L,
                        workshopBankChange = amount
                    )
                )
            }
            PaymentDestination.EMPLOYEE, PaymentDestination.THIRD_PARTY -> {
                // 3-Way Offset Payment Rule:
                // Direct customer payment to employee/third-party simultaneously reduces customer debt
                // AND workshop liability to that payee — WITHOUT inflating WORKSHOP_CASH or WORKSHOP_BANK liquidity.
                AppResult.Success(
                    OffsetPaymentImpact(
                        amount = amount,
                        destination = destination,
                        customerDebtChange = -amount,
                        payeeLiabilityChange = -amount,
                        workshopCashChange = 0L,
                        workshopBankChange = 0L
                    )
                )
            }
        }
    }
}
