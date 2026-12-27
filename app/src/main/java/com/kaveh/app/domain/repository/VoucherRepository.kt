package com.kaveh.app.domain.repository

import com.kaveh.app.core.util.AppResult
import com.kaveh.app.domain.model.DeliveryVoucherModel
import kotlinx.coroutines.flow.Flow

interface VoucherRepository {
    fun getVouchersForCustomer(customerId: Long): Flow<List<DeliveryVoucherModel>>
    suspend fun issueVoucher(voucher: DeliveryVoucherModel): AppResult<Long>
}
