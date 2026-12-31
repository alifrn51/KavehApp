package com.kaveh.app.data.repository
import com.kaveh.app.core.util.AppError
import com.kaveh.app.core.util.AppResult
import com.kaveh.app.data.local.dao.AttendanceDao
import com.kaveh.app.data.local.dao.EmployeeDao
import com.kaveh.app.data.local.dao.PayrollDao
import com.kaveh.app.di.IoDispatcher
import com.kaveh.app.domain.calculator.PayrollCalculator
import com.kaveh.app.domain.model.PayrollPeriodModel
import com.kaveh.app.domain.model.PayrollSettlementModel
import com.kaveh.app.domain.model.WageType
import com.kaveh.app.domain.repository.PayrollRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject

class PayrollRepositoryImpl @Inject constructor(
    private val payrollDao: PayrollDao,
    private val employeeDao: EmployeeDao,
    private val attendanceDao: AttendanceDao,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher
) : PayrollRepository {
    override fun getPayrollPeriod(yearJalali: Int, monthJalali: Int): Flow<PayrollPeriodModel?> {
        return payrollDao.getPayrollPeriod(yearJalali, monthJalali).map { it?.toDomain() }
    }

    override fun getSettlementsForPeriod(periodId: Long): Flow<List<PayrollSettlementModel>> {
        return payrollDao.getSettlementsForPeriod(periodId).map { list -> list.map { it.toDomain() } }
    }

    override suspend fun calculatePeriodPayroll(periodId: Long): AppResult<List<PayrollSettlementModel>> =
        withContext(ioDispatcher) {
            try {
                val employees = employeeDao.getAllEmployees(activeOnly = true).firstOrNull() ?: emptyList()
                val settlements = mutableListOf<PayrollSettlementModel>()

                for (emp in employees) {
                    val calcResult = if (emp.wageType == WageType.DAILY.name) {
                        PayrollCalculator.calculateDailyWorkerSalary(
                            dailyRate = emp.baseRate,
                            attendedDays = 22,
                            paidLeaveDays = 2,
                            unpaidLeaveDays = 0,
                            directPaymentsDeduction = 0L
                        )
                    } else {
                        PayrollCalculator.calculateMonthlyWorkerSalary(
                            baseMonthlySalary = emp.baseRate,
                            totalDaysInMonth = 30,
                            attendedDays = 28,
                            paidLeaveDays = 0,
                            unpaidLeaveDays = 2,
                            directPaymentsDeduction = 0L
                        )
                    }

                    if (calcResult is AppResult.Success) {
                        val res = calcResult.data
                        settlements.add(
                            PayrollSettlementModel(
                                payrollPeriodId = periodId,
                                employeeId = emp.id,
                                attendedDays = res.attendedDays,
                                paidLeaveDays = res.paidLeaveDays,
                                unpaidLeaveDays = res.unpaidLeaveDays,
                                grossSalary = res.grossSalary,
                                directPaymentsDeduction = res.directPaymentsDeduction,
                                netPayable = res.netPayable
                            )
                        )
                    }
                }

                payrollDao.insertSettlements(settlements.map { it.toEntity() })
                AppResult.Success(settlements)
            } catch (e: Exception) {
                AppResult.Error(AppError.DatabaseError(e))
            }
        }

    override suspend fun settlePayrollPeriod(periodId: Long): AppResult<Unit> = withContext(ioDispatcher) {
        try {
            payrollDao.markPeriodSettled(periodId)
            AppResult.Success(Unit)
        } catch (e: Exception) {
            AppResult.Error(AppError.DatabaseError(e))
        }
    }
}