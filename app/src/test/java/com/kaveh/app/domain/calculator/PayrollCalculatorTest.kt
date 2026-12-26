package com.kaveh.app.domain.calculator

import com.kaveh.app.core.util.AppResult
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PayrollCalculatorTest {

    @Test
    fun `calculateDailyWorkerSalary computes gross and net salary with direct offset deductions`() {
        val result = PayrollCalculator.calculateDailyWorkerSalary(
            dailyRate = 500_000L,
            attendedDays = 20,
            paidLeaveDays = 2,
            unpaidLeaveDays = 1,
            directPaymentsDeduction = 1_000_000L
        )
        assertTrue(result is AppResult.Success)
        val res = (result as AppResult.Success).data
        assertEquals(11_000_000L, res.grossSalary) // 22 days * 500k
        assertEquals(10_000_000L, res.netPayable) // 11M - 1M offset deduction
    }

    @Test
    fun `calculateMonthlyWorkerSalary deducts unpaid leave days proportionally`() {
        val result = PayrollCalculator.calculateMonthlyWorkerSalary(
            baseMonthlySalary = 30_000_000L,
            totalDaysInMonth = 30,
            attendedDays = 28,
            paidLeaveDays = 0,
            unpaidLeaveDays = 2,
            directPaymentsDeduction = 5_000_000L
        )
        assertTrue(result is AppResult.Success)
        val res = (result as AppResult.Success).data
        assertEquals(28_000_000L, res.grossSalary) // 30M - (2 * 1M deduction per day)
        assertEquals(23_000_000L, res.netPayable) // 28M - 5M offset deduction
    }
}
