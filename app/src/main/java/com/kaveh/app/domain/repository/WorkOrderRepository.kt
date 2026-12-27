package com.kaveh.app.domain.repository

import com.kaveh.app.core.util.AppResult
import com.kaveh.app.domain.model.WorkOrderLineModel
import com.kaveh.app.domain.model.WorkOrderModel
import kotlinx.coroutines.flow.Flow

interface WorkOrderRepository {
    fun getAllOrders(): Flow<List<WorkOrderModel>>
    fun getOrderLines(orderId: Long): Flow<List<WorkOrderLineModel>>
    suspend fun getOrderById(id: Long): WorkOrderModel?
    suspend fun createOrder(order: WorkOrderModel, lines: List<WorkOrderLineModel>): AppResult<Long>
    suspend fun confirmOrder(orderId: Long): AppResult<Unit>
    suspend fun cancelOrder(orderId: Long): AppResult<Unit>
}
