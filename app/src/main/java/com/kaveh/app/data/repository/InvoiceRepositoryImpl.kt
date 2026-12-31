package com.kaveh.app.data.repository
import com.kaveh.app.core.util.AppError
import com.kaveh.app.core.util.AppResult
import com.kaveh.app.data.local.dao.InvoiceDao
import com.kaveh.app.di.IoDispatcher
import com.kaveh.app.domain.model.InvoiceModel
import com.kaveh.app.domain.repository.InvoiceRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject

class InvoiceRepositoryImpl @Inject constructor(
    private val invoiceDao: InvoiceDao,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher
) : InvoiceRepository {
    override fun getInvoicesForCustomer(customerId: Long): Flow<List<InvoiceModel>> {
        return invoiceDao.getInvoicesForCustomer(customerId).map { list -> list.map { it.toDomain() } }
    }

    override suspend fun getInvoiceById(id: Long): InvoiceModel? = withContext(ioDispatcher) {
        invoiceDao.getInvoiceById(id)?.toDomain()
    }

    override suspend fun issueInvoice(invoice: InvoiceModel): AppResult<Long> = withContext(ioDispatcher) {
        try {
            val id = invoiceDao.insertInvoice(invoice.toEntity())
            AppResult.Success(id)
        } catch (e: Exception) {
            AppResult.Error(AppError.DatabaseError(e))
        }
    }
}