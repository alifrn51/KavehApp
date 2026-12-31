package com.kaveh.app.data.local.dao
import androidx.room.*
import com.kaveh.app.data.local.entity.*
import kotlinx.coroutines.flow.Flow
@Dao
interface WorkOrderDao {
    @Query("SELECT * FROM work_order ORDER BY createdAt DESC")
    fun getAllOrders(): Flow<List<WorkOrderEntity>>

    @Query("SELECT * FROM work_order_line WHERE workOrderId = :workOrderId")
    fun getOrderLines(workOrderId: Long): Flow<List<WorkOrderLineEntity>>

    @Query("SELECT * FROM work_order WHERE id = :id")
    suspend fun getOrderById(id: Long): WorkOrderEntity?

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertOrder(order: WorkOrderEntity): Long

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertOrderLines(lines: List<WorkOrderLineEntity>)

    @Query("UPDATE work_order SET status = :status WHERE id = :orderId")
    suspend fun updateOrderStatus(orderId: Long, status: String)
}