package com.kaveh.app.domain.usecase

import com.kaveh.app.domain.model.CustomerInventoryItemModel
import com.kaveh.app.domain.repository.InventoryRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCustomerInventoryStockUseCase @Inject constructor(
    private val inventoryRepository: InventoryRepository
) {
    operator fun invoke(customerId: Long): Flow<List<CustomerInventoryItemModel>> {
        return inventoryRepository.getCustomerInventory(customerId)
    }
}
