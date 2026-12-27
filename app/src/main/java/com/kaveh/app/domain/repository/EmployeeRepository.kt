package com.kaveh.app.domain.repository

import com.kaveh.app.domain.model.EmployeeModel
import kotlinx.coroutines.flow.Flow

interface EmployeeRepository {
    fun getAllEmployees(activeOnly: Boolean = true): Flow<List<EmployeeModel>>
    suspend fun getEmployeeById(id: Long): EmployeeModel?
    suspend fun insertEmployee(employee: EmployeeModel): Long
    suspend fun updateEmployee(employee: EmployeeModel)
}
