package com.kaveh.app.domain.model

data class PayrollSettlementModel(
    val id: Long = 0,
    val payrollPeriodId: Long,
    val employeeId: Long,
    val attendedDays: Int,
    val paidLeaveDays: Int,
    val unpaidLeaveDays: Int,
    val grossSalary: Long,
    val directPaymentsDeduction: Long,
    val netPayable: Long,
    val isPaid: Boolean = false,
    val paidAt: Long? = null
)
