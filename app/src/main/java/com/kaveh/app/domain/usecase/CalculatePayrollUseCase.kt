package com.kaveh.app.domain.usecase

import com.kaveh.app.core.util.AppResult
import com.kaveh.app.domain.model.PayrollSettlementModel
import com.kaveh.app.domain.repository.PayrollRepository
import javax.inject.Inject

class CalculatePayrollUseCase @Inject constructor(
    private val payrollRepository: PayrollRepository
) {
    suspend operator fun invoke(periodId: Long): AppResult<List<PayrollSettlementModel>> {
        return payrollRepository.calculatePeriodPayroll(periodId)
    }
}
