package com.kaveh.app.data.repository
import com.kaveh.app.data.local.dao.EmployeeDao
import com.kaveh.app.di.IoDispatcher
import com.kaveh.app.domain.model.EmployeeModel
import com.kaveh.app.domain.repository.EmployeeRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject

class EmployeeRepositoryImpl @Inject constructor(
    private val employeeDao: EmployeeDao,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher
) : EmployeeRepository {
    override fun getAllEmployees(activeOnly: Boolean): Flow<List<EmployeeModel>> {
        return employeeDao.getAllEmployees(activeOnly).map { list -> list.map { it.toDomain() } }
    }

    override suspend fun getEmployeeById(id: Long): EmployeeModel? = withContext(ioDispatcher) {
        employeeDao.getEmployeeById(id)?.toDomain()
    }

    override suspend fun insertEmployee(employee: EmployeeModel): Long = withContext(ioDispatcher) {
        employeeDao.insertEmployee(employee.toEntity())
    }

    override suspend fun updateEmployee(employee: EmployeeModel) = withContext(ioDispatcher) {
        employeeDao.updateEmployee(employee.toEntity())
    }
}