package com.kaveh.app.domain.usecase

import com.kaveh.app.core.util.AppError
import com.kaveh.app.core.util.AppResult
import com.kaveh.app.domain.model.WorkOrderLineModel
import com.kaveh.app.domain.model.WorkOrderModel
import com.kaveh.app.domain.repository.WorkOrderRepository
import javax.inject.Inject

class CreateWorkOrderUseCase @Inject constructor(
    private val workOrderRepository: WorkOrderRepository
) {
    suspend operator fun invoke(
        order: WorkOrderModel,
        lines: List<WorkOrderLineModel>
    ): AppResult<Long> {
        if (lines.isEmpty()) {
            return AppResult.Error(AppError.InvalidCalculation("Work order must contain at least one line item."))
        }
        return workOrderRepository.createOrder(order, lines)
    }
}
