package com.kaveh.app.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "employee",
    indices = [Index(value = ["isActive"], name = "idx_employee_active")]
)
data class EmployeeEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val fullName: String,
    val phoneNumber: String? = null,
    val wageType: String,
    val baseRate: Long,
    val isActive: Boolean = true,
    val createdAt: Long = System.currentTimeMillis()
)
