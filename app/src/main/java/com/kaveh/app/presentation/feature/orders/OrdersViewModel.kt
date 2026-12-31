package com.kaveh.app.presentation.feature.orders

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kaveh.app.core.util.AppResult
import com.kaveh.app.domain.calculator.InventoryCalculator
import com.kaveh.app.domain.model.OrderStatus
import com.kaveh.app.domain.model.WorkOrderLineModel
import com.kaveh.app.domain.model.WorkOrderModel
import com.kaveh.app.domain.repository.CustomerRepository
import com.kaveh.app.domain.repository.InventoryRepository
import com.kaveh.app.domain.repository.InvoiceRepository
import com.kaveh.app.domain.repository.MasterDataRepository
import com.kaveh.app.domain.repository.VoucherRepository
import com.kaveh.app.domain.repository.WorkOrderRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OrdersViewModel @Inject constructor(
    private val workOrderRepository: WorkOrderRepository,
    private val voucherRepository: VoucherRepository,
    private val invoiceRepository: InvoiceRepository,
    private val inventoryRepository: InventoryRepository,
    private val customerRepository: CustomerRepository,
    private val masterDataRepository: MasterDataRepository
) : ViewModel() {

    private val _statusFilter = MutableStateFlow<OrderStatus?>(null)
    private val _isWarehouseSheetOpen = MutableStateFlow(false)
    private val _isInstantSheetOpen = MutableStateFlow(false)
    private val _selectedOrder = MutableStateFlow<WorkOrderModel?>(null)

    val uiState: StateFlow<OrdersUiState> = combine(
        workOrderRepository.getAllOrders(),
        _statusFilter,
        _isWarehouseSheetOpen,
        _isInstantSheetOpen,
        _selectedOrder
    ) { allOrders, filter, isWarehouseOpen, isInstantOpen, selectedOrder ->
        val filteredOrders = if (filter != null) {
            allOrders.filter { it.status == filter }
        } else {
            allOrders
        }

        OrdersUiState(
            orders = filteredOrders,
            selectedStatusFilter = filter,
            selectedOrder = selectedOrder,
            isWarehouseSheetOpen = isWarehouseOpen,
            isInstantSheetOpen = isInstantOpen,
            isVoucherInvoiceSheetOpen = selectedOrder != null,
            isLoading = false,
            errorMessage = null
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000L),
        initialValue = OrdersUiState(isLoading = true)
    )

    fun filterByStatus(status: OrderStatus?) {
        _statusFilter.value = status
    }

    fun openWarehouseSheet() {
        _isWarehouseSheetOpen.value = true
    }

    fun closeWarehouseSheet() {
        _isWarehouseSheetOpen.value = false
    }

    fun openInstantSheet() {
        _isInstantSheetOpen.value = true
    }

    fun closeInstantSheet() {
        _isInstantSheetOpen.value = false
    }

    fun openVoucherInvoiceSheet(order: WorkOrderModel) {
        _selectedOrder.value = order
    }

    fun closeVoucherInvoiceSheet() {
        _selectedOrder.value = null
    }

    fun confirmOrder(orderId: Long) {
        viewModelScope.launch {
            workOrderRepository.confirmOrder(orderId)
        }
    }

    fun cancelOrder(orderId: Long) {
        viewModelScope.launch {
            workOrderRepository.cancelOrder(orderId)
        }
    }

    fun verifyMaterialBalance(
        rawWeightKg: Double,
        finishedWeightKg: Double,
        scrapWeightKg: Double,
        processLossWeightKg: Double
    ): AppResult<Unit> {
        return InventoryCalculator.verifyConversionBalance(
            rawWeightKg = rawWeightKg,
            finishedWeightKg = finishedWeightKg,
            scrapWeightKg = scrapWeightKg,
            processLossWeightKg = processLossWeightKg
        )
    }

    fun createOrder(order: WorkOrderModel, lines: List<WorkOrderLineModel>) {
        viewModelScope.launch {
            workOrderRepository.createOrder(order, lines)
            closeWarehouseSheet()
            closeInstantSheet()
        }
    }
}
