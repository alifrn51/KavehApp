package com.kaveh.app.domain.usecase

import com.kaveh.app.core.util.AppResult
import com.kaveh.app.domain.calculator.OffsetPaymentCalculator
import com.kaveh.app.domain.model.PaymentModel
import com.kaveh.app.domain.repository.PaymentRepository
import javax.inject.Inject

class RecordPaymentUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    suspend operator fun invoke(payment: PaymentModel): AppResult<Long> {
        val impactResult = OffsetPaymentCalculator.calculatePaymentImpact(
            amount = payment.amount,
            destination = payment.destination
        )
        if (impactResult is AppResult.Error) {
            return impactResult
        }
        return paymentRepository.recordPaymentTransaction(payment)
    }
}
