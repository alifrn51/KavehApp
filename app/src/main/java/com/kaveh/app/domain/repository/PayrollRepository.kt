package com.kaveh.app.domain.repository

import com.kaveh.app.core.util.AppResult
import com.kaveh.app.domain.model.PayrollPeriodModel
import com.kaveh.app.domain.model.PayrollSettlementModel
import kotlinx.coroutines.flow.Flow

interface PayrollRepository {
    fun getPayrollPeriod(yearJalali: Int, monthJalali: Int): Flow<PayrollPeriodModel?>
    fun getSettlementsForPeriod(periodId: Long): Flow<List<PayrollSettlementModel>>
    suspend fun calculatePeriodPayroll(periodId: Long): AppResult<List<PayrollSettlementModel>>
    suspend fun settlePayrollPeriod(periodId: Long): AppResult<Unit>
}
