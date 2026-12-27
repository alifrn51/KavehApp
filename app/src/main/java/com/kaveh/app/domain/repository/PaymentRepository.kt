package com.kaveh.app.domain.repository

import com.kaveh.app.core.util.AppResult
import com.kaveh.app.domain.model.PaymentModel
import kotlinx.coroutines.flow.Flow

interface PaymentRepository {
    fun getPaymentsForCustomer(customerId: Long): Flow<List<PaymentModel>>
    suspend fun recordPaymentTransaction(payment: PaymentModel): AppResult<Long>
    suspend fun reversePaymentTransaction(paymentId: Long): AppResult<Unit>
}
