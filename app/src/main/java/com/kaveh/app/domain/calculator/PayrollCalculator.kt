package com.kaveh.app.domain.calculator

import com.kaveh.app.core.util.AppError
import com.kaveh.app.core.util.AppResult

data class PayrollCalculationResult(
    val attendedDays: Int,
    val paidLeaveDays: Int,
    val unpaidLeaveDays: Int,
    val grossSalary: Long,
    val directPaymentsDeduction: Long,
    val netPayable: Long
)

object PayrollCalculator {

    fun calculateDailyWorkerSalary(
        dailyRate: Long,
        attendedDays: Int,
        paidLeaveDays: Int,
        unpaidLeaveDays: Int,
        directPaymentsDeduction: Long
    ): AppResult<PayrollCalculationResult> {
        if (dailyRate < 0 || directPaymentsDeduction < 0) {
            return AppResult.Error(AppError.InvalidCalculation("Rates and deductions cannot be negative."))
        }
        if (attendedDays < 0 || paidLeaveDays < 0 || unpaidLeaveDays < 0) {
            return AppResult.Error(AppError.InvalidCalculation("Attendance days cannot be negative."))
        }

        val eligibleDays = attendedDays + paidLeaveDays
        val grossSalary = eligibleDays * dailyRate
        val netPayable = (grossSalary - directPaymentsDeduction).coerceAtLeast(0L)

        return AppResult.Success(
            PayrollCalculationResult(
                attendedDays = attendedDays,
                paidLeaveDays = paidLeaveDays,
                unpaidLeaveDays = unpaidLeaveDays,
                grossSalary = grossSalary,
                directPaymentsDeduction = directPaymentsDeduction,
                netPayable = netPayable
            )
        )
    }

    fun calculateMonthlyWorkerSalary(
        baseMonthlySalary: Long,
        totalDaysInMonth: Int,
        attendedDays: Int,
        paidLeaveDays: Int,
        unpaidLeaveDays: Int,
        directPaymentsDeduction: Long
    ): AppResult<PayrollCalculationResult> {
        if (baseMonthlySalary < 0 || directPaymentsDeduction < 0) {
            return AppResult.Error(AppError.InvalidCalculation("Salaries and deductions cannot be negative."))
        }
        if (totalDaysInMonth <= 0) {
            return AppResult.Error(AppError.InvalidCalculation("Total days in month must be greater than zero."))
        }

        val dailyDeductionRate = baseMonthlySalary / totalDaysInMonth
        val unpaidDeduction = unpaidLeaveDays * dailyDeductionRate
        val grossSalary = (baseMonthlySalary - unpaidDeduction).coerceAtLeast(0L)
        val netPayable = (grossSalary - directPaymentsDeduction).coerceAtLeast(0L)

        return AppResult.Success(
            PayrollCalculationResult(
                attendedDays = attendedDays,
                paidLeaveDays = paidLeaveDays,
                unpaidLeaveDays = unpaidLeaveDays,
                grossSalary = grossSalary,
                directPaymentsDeduction = directPaymentsDeduction,
                netPayable = netPayable
            )
        )
    }
}
