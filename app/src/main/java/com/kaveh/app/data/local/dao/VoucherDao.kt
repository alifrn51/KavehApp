package com.kaveh.app.data.local.dao
import androidx.room.*
import com.kaveh.app.data.local.entity.*
import kotlinx.coroutines.flow.Flow
@Dao
interface VoucherDao {
    @Query("SELECT * FROM delivery_voucher WHERE customerId = :customerId ORDER BY createdAt DESC")
    fun getVouchersForCustomer(customerId: Long): Flow<List<DeliveryVoucherEntity>>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertVoucher(voucher: DeliveryVoucherEntity): Long
}