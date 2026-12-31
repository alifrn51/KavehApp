package com.kaveh.app.presentation.feature.orders

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.kaveh.app.R
import com.kaveh.app.core.util.JalaliDateHelper
import com.kaveh.app.domain.model.OrderStatus
import com.kaveh.app.domain.model.OrderType
import com.kaveh.app.domain.model.WorkOrderModel
import com.kaveh.app.presentation.designsystem.components.KavehCard
import com.kaveh.app.presentation.designsystem.components.KavehOrderStatusChip
import com.kaveh.app.presentation.designsystem.components.KavehStateContainer
import com.kaveh.app.presentation.designsystem.components.KavehUiState
import com.kaveh.app.presentation.designsystem.theme.withTnum

/**
 * Pure Stateless Orders Screen composable for Kaveh Workshop.
 * Renders status filter chips, order list cards, and manages bottom sheet visibility.
 */
@Composable
fun OrdersScreen(
    uiState: OrdersUiState,
    modifier: Modifier = Modifier,
    onFilterStatus: (OrderStatus?) -> Unit = {},
    onOrderClick: (WorkOrderModel) -> Unit = {},
    onConfirmOrder: (Long) -> Unit = {},
    onCancelOrder: (Long) -> Unit = {},
    onCloseWarehouseSheet: () -> Unit = {},
    onCloseInstantSheet: () -> Unit = {},
    onCloseVoucherInvoiceSheet: () -> Unit = {},
    onRetry: () -> Unit = {}
) {
    val kavehUiState = when {
        uiState.isLoading -> KavehUiState.Loading
        uiState.errorMessage != null -> KavehUiState.Error(
            message = uiState.errorMessage,
            onRetry = onRetry
        )
        uiState.orders.isEmpty() -> KavehUiState.Empty(
            messageRes = R.string.state_empty_desc
        )
        else -> KavehUiState.Content(uiState.orders)
    }

    KavehStateContainer(
        state = kavehUiState,
        modifier = modifier
    ) { ordersList ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Filter Bar
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                item {
                    Text(
                        text = stringResource(id = R.string.nav_orders),
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier
                            .clickable { onFilterStatus(null) }
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
                items(
                    items = OrderStatus.entries.toTypedArray(),
                    key = { it.name }
                ) { status ->
                    KavehOrderStatusChip(
                        status = status,
                        statusTitle = status.name,
                        modifier = Modifier.clickable { onFilterStatus(status) }
                    )
                }
            }

            // Orders LazyList
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(
                    items = ordersList,
                    key = { it.id },
                    contentType = { "WorkOrderModel" }
                ) { order ->
                    KavehCard(
                        onClick = { onOrderClick(order) }
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = order.orderNumber,
                                    style = MaterialTheme.typography.titleMedium.withTnum(),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = JalaliDateHelper.formatEpochDayToJalali(order.epochDay),
                                    style = MaterialTheme.typography.bodyMedium.withTnum(),
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                KavehOrderStatusChip(
                                    status = order.status,
                                    statusTitle = order.status.name
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = if (order.orderType == OrderType.INVENTORY) {
                                        stringResource(id = R.string.quick_order_stock)
                                    } else {
                                        stringResource(id = R.string.quick_order_urgent)
                                    },
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    // Modal BottomSheets
    if (uiState.isWarehouseSheetOpen) {
        WarehouseOrderSheet(
            onDismissRequest = onCloseWarehouseSheet,
            onSubmitOrder = { _, _, _, _, _ ->
                onCloseWarehouseSheet()
            }
        )
    }

    if (uiState.isInstantSheetOpen) {
        InstantOrderSheet(
            onDismissRequest = onCloseInstantSheet,
            onSubmitOrder = { _, _, _, _, _, _, _ ->
                onCloseInstantSheet()
            }
        )
    }

    if (uiState.isVoucherInvoiceSheetOpen && uiState.selectedOrder != null) {
        VoucherVsInvoiceSheet(
            order = uiState.selectedOrder,
            voucher = uiState.selectedVoucher,
            invoice = uiState.selectedInvoice,
            onDismissRequest = onCloseVoucherInvoiceSheet,
            onConfirmOrder = onConfirmOrder,
            onCancelOrder = onCancelOrder
        )
    }
}
