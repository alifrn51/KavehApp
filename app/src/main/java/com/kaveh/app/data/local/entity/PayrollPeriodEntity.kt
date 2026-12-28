package com.kaveh.app.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "payroll_period",
    indices = [Index(value = ["yearJalali", "monthJalali"], unique = true, name = "idx_payroll_period_year_month")]
)
data class PayrollPeriodEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val yearJalali: Int,
    val monthJalali: Int,
    val startEpochDay: Long,
    val endEpochDay: Long,
    val isSettled: Boolean = false
)
