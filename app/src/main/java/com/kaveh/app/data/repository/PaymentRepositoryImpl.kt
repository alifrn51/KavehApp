package com.kaveh.app.data.repository
import com.kaveh.app.core.util.AppError
import com.kaveh.app.core.util.AppResult
import com.kaveh.app.data.local.dao.LedgerDao
import com.kaveh.app.data.local.dao.PaymentDao
import com.kaveh.app.data.local.entity.LedgerEntryEntity
import com.kaveh.app.di.IoDispatcher
import com.kaveh.app.domain.model.LedgerType
import com.kaveh.app.domain.model.PaymentModel
import com.kaveh.app.domain.model.PaymentStatus
import com.kaveh.app.domain.repository.PaymentRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject

class PaymentRepositoryImpl @Inject constructor(
    private val paymentDao: PaymentDao,
    private val ledgerDao: LedgerDao,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher
) : PaymentRepository {
    override fun getPaymentsForCustomer(customerId: Long): Flow<List<PaymentModel>> {
        return paymentDao.getPaymentsForCustomer(customerId).map { list -> list.map { it.toDomain() } }
    }

    override suspend fun recordPaymentTransaction(payment: PaymentModel): AppResult<Long> = withContext(ioDispatcher) {
        try {
            val paymentId = paymentDao.insertPayment(payment.toEntity())

            // Ledger entry for customer debt reduction
            ledgerDao.insertLedgerEntry(
                LedgerEntryEntity(
                    customerId = payment.customerId,
                    employeeId = payment.payeeEmployeeId,
                    thirdPartyId = payment.payeeThirdPartyId,
                    entryType = LedgerType.CREDIT.name,
                    amount = payment.amount,
                    description = "پرداخت مشتری - " + payment.destination.name,
                    referenceType = "PAYMENT",
                    referenceId = paymentId,
                    epochDay = payment.epochDay
                )
            )

            AppResult.Success(paymentId)
        } catch (e: Exception) {
            AppResult.Error(AppError.DatabaseError(e))
        }
    }

    override suspend fun reversePaymentTransaction(paymentId: Long): AppResult<Unit> = withContext(ioDispatcher) {
        try {
            val payment = paymentDao.getPaymentById(paymentId)
                ?: return@withContext AppResult.Error(AppError.RecordNotFound("Payment", paymentId))

            paymentDao.updatePaymentStatus(paymentId, PaymentStatus.REVERSED.name)

            // Reversal ledger entry
            ledgerDao.insertLedgerEntry(
                LedgerEntryEntity(
                    customerId = payment.customerId,
                    employeeId = payment.payeeEmployeeId,
                    thirdPartyId = payment.payeeThirdPartyId,
                    entryType = LedgerType.DEBIT.name,
                    amount = payment.amount,
                    description = "سند معکوس لغو پرداخت #${payment.id}",
                    referenceType = "REVERSAL",
                    referenceId = paymentId,
                    isReversal = true,
                    epochDay = System.currentTimeMillis() / 86400000L
                )
            )

            AppResult.Success(Unit)
        } catch (e: Exception) {
            AppResult.Error(AppError.DatabaseError(e))
        }
    }
}