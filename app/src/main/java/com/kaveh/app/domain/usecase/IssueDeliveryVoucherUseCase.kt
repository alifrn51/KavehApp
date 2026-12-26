package com.kaveh.app.domain.usecase

import com.kaveh.app.core.util.AppResult
import com.kaveh.app.domain.model.DeliveryVoucherModel
import com.kaveh.app.domain.repository.VoucherRepository
import javax.inject.Inject

class IssueDeliveryVoucherUseCase @Inject constructor(
    private val voucherRepository: VoucherRepository
) {
    suspend operator fun invoke(voucher: DeliveryVoucherModel): AppResult<Long> {
        return voucherRepository.issueVoucher(voucher)
    }
}
