package com.kaveh.app.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "payroll_settlement",
    foreignKeys = [
        ForeignKey(
            entity = PayrollPeriodEntity::class,
            parentColumns = ["id"],
            childColumns = ["payrollPeriodId"],
            onDelete = ForeignKey.RESTRICT
        ),
        ForeignKey(
            entity = EmployeeEntity::class,
            parentColumns = ["id"],
            childColumns = ["employeeId"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [
        Index(value = ["payrollPeriodId"], name = "idx_payroll_period_id"),
        Index(value = ["employeeId"], name = "idx_payroll_employee_id")
    ]
)
data class PayrollSettlementEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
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
