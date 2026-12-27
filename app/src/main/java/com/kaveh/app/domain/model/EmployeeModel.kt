package com.kaveh.app.domain.model

data class EmployeeModel(
    val id: Long = 0,
    val fullName: String,
    val phoneNumber: String? = null,
    val wageType: WageType,
    val baseRate: Long,
    val isActive: Boolean = true,
    val createdAt: Long = System.currentTimeMillis()
)
