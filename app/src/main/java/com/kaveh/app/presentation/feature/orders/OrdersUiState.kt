package com.kaveh.app.presentation.feature.orders

import androidx.compose.runtime.Immutable
import com.kaveh.app.domain.model.DeliveryVoucherModel
import com.kaveh.app.domain.model.InvoiceModel
import com.kaveh.app.domain.model.OrderStatus
import com.kaveh.app.domain.model.WorkOrderLineModel
import com.kaveh.app.domain.model.WorkOrderModel

/**
 * UI State representation for Kaveh Workshop Orders screen.
 * Holds orders list, filters, selected order details, sheet visibility flags, and status.
 */
@Immutable
data class OrdersUiState(
    val orders: List<WorkOrderModel> = emptyList(),
    val selectedStatusFilter: OrderStatus? = null,
    val selectedOrder: WorkOrderModel? = null,
    val selectedOrderLines: List<WorkOrderLineModel> = emptyList(),
    val selectedVoucher: DeliveryVoucherModel? = null,
    val selectedInvoice: InvoiceModel? = null,
    val isWarehouseSheetOpen: Boolean = false,
    val isInstantSheetOpen: Boolean = false,
    val isVoucherInvoiceSheetOpen: Boolean = false,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
