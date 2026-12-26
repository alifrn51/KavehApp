package com.kaveh.app.domain.usecase

import com.kaveh.app.core.util.AppResult
import com.kaveh.app.domain.repository.WorkOrderRepository
import javax.inject.Inject

class CancelWorkOrderUseCase @Inject constructor(
    private val workOrderRepository: WorkOrderRepository
) {
    suspend operator fun invoke(orderId: Long): AppResult<Unit> {
        return workOrderRepository.cancelOrder(orderId)
    }
}
