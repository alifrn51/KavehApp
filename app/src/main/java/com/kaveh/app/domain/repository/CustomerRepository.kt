package com.kaveh.app.domain.repository

import com.kaveh.app.domain.model.CustomerModel
import kotlinx.coroutines.flow.Flow

interface CustomerRepository {
    fun getAllCustomers(): Flow<List<CustomerModel>>
    suspend fun getCustomerById(id: Long): CustomerModel?
    suspend fun insertCustomer(customer: CustomerModel): Long
    suspend fun updateCustomer(customer: CustomerModel)
}
