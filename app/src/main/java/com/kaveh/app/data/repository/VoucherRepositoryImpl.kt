package com.kaveh.app.data.repository
import com.kaveh.app.core.util.AppError
import com.kaveh.app.core.util.AppResult
import com.kaveh.app.data.local.dao.VoucherDao
import com.kaveh.app.di.IoDispatcher
import com.kaveh.app.domain.model.DeliveryVoucherModel
import com.kaveh.app.domain.repository.VoucherRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject

class VoucherRepositoryImpl @Inject constructor(
    private val voucherDao: VoucherDao,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher
) : VoucherRepository {
    override fun getVouchersForCustomer(customerId: Long): Flow<List<DeliveryVoucherModel>> {
        return voucherDao.getVouchersForCustomer(customerId).map { list -> list.map { it.toDomain() } }
    }

    override suspend fun issueVoucher(voucher: DeliveryVoucherModel): AppResult<Long> = withContext(ioDispatcher) {
        try {
            val id = voucherDao.insertVoucher(voucher.toEntity())
            AppResult.Success(id)
        } catch (e: Exception) {
            AppResult.Error(AppError.DatabaseError(e))
        }
    }
}