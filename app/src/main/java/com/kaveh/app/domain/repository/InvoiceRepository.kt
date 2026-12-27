package com.kaveh.app.domain.repository

import com.kaveh.app.core.util.AppResult
import com.kaveh.app.domain.model.InvoiceModel
import kotlinx.coroutines.flow.Flow

interface InvoiceRepository {
    fun getInvoicesForCustomer(customerId: Long): Flow<List<InvoiceModel>>
    suspend fun getInvoiceById(id: Long): InvoiceModel?
    suspend fun issueInvoice(invoice: InvoiceModel): AppResult<Long>
}
