package com.kaveh.app.domain.usecase

import com.kaveh.app.core.util.AppResult
import com.kaveh.app.domain.model.InvoiceModel
import com.kaveh.app.domain.repository.InvoiceRepository
import javax.inject.Inject

class IssueInvoiceUseCase @Inject constructor(
    private val invoiceRepository: InvoiceRepository
) {
    suspend operator fun invoke(invoice: InvoiceModel): AppResult<Long> {
        return invoiceRepository.issueInvoice(invoice)
    }
}
