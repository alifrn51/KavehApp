package com.kaveh.app.domain.usecase

import com.kaveh.app.domain.model.LedgerEntryModel
import com.kaveh.app.domain.repository.LedgerRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCustomerLedgerUseCase @Inject constructor(
    private val ledgerRepository: LedgerRepository
) {
    operator fun invoke(customerId: Long): Flow<List<LedgerEntryModel>> {
        return ledgerRepository.getCustomerLedger(customerId)
    }
}
