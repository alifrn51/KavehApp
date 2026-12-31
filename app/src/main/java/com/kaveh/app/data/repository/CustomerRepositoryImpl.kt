package com.kaveh.app.data.repository
import com.kaveh.app.data.local.dao.CustomerDao
import com.kaveh.app.di.IoDispatcher
import com.kaveh.app.domain.model.CustomerModel
import com.kaveh.app.domain.repository.CustomerRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject

class CustomerRepositoryImpl @Inject constructor(
    private val customerDao: CustomerDao,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher
) : CustomerRepository {
    override fun getAllCustomers(): Flow<List<CustomerModel>> {
        return customerDao.getAllCustomers().map { list -> list.map { it.toDomain() } }
    }

    override suspend fun getCustomerById(id: Long): CustomerModel? = withContext(ioDispatcher) {
        customerDao.getCustomerById(id)?.toDomain()
    }

    override suspend fun insertCustomer(customer: CustomerModel): Long = withContext(ioDispatcher) {
        customerDao.insertCustomer(customer.toEntity())
    }

    override suspend fun updateCustomer(customer: CustomerModel) = withContext(ioDispatcher) {
        customerDao.updateCustomer(customer.toEntity())
    }
}