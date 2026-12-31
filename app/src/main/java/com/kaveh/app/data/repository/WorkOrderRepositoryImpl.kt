package com.kaveh.app.data.repository
import com.kaveh.app.core.util.AppError
import com.kaveh.app.core.util.AppResult
import com.kaveh.app.data.local.dao.WorkOrderDao
import com.kaveh.app.di.IoDispatcher
import com.kaveh.app.domain.model.OrderStatus
import com.kaveh.app.domain.model.WorkOrderLineModel
import com.kaveh.app.domain.model.WorkOrderModel
import com.kaveh.app.domain.repository.WorkOrderRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject

class WorkOrderRepositoryImpl @Inject constructor(
    private val workOrderDao: WorkOrderDao,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher
) : WorkOrderRepository {
    override fun getAllOrders(): Flow<List<WorkOrderModel>> {
        return workOrderDao.getAllOrders().map { list -> list.map { it.toDomain() } }
    }

    override fun getOrderLines(orderId: Long): Flow<List<WorkOrderLineModel>> {
        return workOrderDao.getOrderLines(orderId).map { list -> list.map { it.toDomain() } }
    }

    override suspend fun getOrderById(id: Long): WorkOrderModel? = withContext(ioDispatcher) {
        workOrderDao.getOrderById(id)?.toDomain()
    }

    override suspend fun createOrder(
        order: WorkOrderModel,
        lines: List<WorkOrderLineModel>
    ): AppResult<Long> = withContext(ioDispatcher) {
        try {
            val orderId = workOrderDao.insertOrder(order.toEntity())
            val lineEntities = lines.map { it.copy(workOrderId = orderId).toEntity() }
            workOrderDao.insertOrderLines(lineEntities)
            AppResult.Success(orderId)
        } catch (e: Exception) {
            AppResult.Error(AppError.DatabaseError(e))
        }
    }

    override suspend fun confirmOrder(orderId: Long): AppResult<Unit> = withContext(ioDispatcher) {
        try {
            workOrderDao.updateOrderStatus(orderId, OrderStatus.CONFIRMED.name)
            AppResult.Success(Unit)
        } catch (e: Exception) {
            AppResult.Error(AppError.DatabaseError(e))
        }
    }

    override suspend fun cancelOrder(orderId: Long): AppResult<Unit> = withContext(ioDispatcher) {
        try {
            workOrderDao.updateOrderStatus(orderId, OrderStatus.CANCELLED.name)
            AppResult.Success(Unit)
        } catch (e: Exception) {
            AppResult.Error(AppError.DatabaseError(e))
        }
    }
}
