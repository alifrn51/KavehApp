package com.kaveh.app.presentation.feature.orders

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

/**
 * Route boundary composable for Orders destination.
 * Collects ViewModel UI state, handles Split FAB options, and manages sheet triggers.
 */
@Composable
fun OrdersRoute(
    modifier: Modifier = Modifier,
    viewModel: OrdersViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    OrdersScreen(
        uiState = uiState,
        modifier = modifier,
        onFilterStatus = viewModel::filterByStatus,
        onOrderClick = viewModel::openVoucherInvoiceSheet,
        onConfirmOrder = viewModel::confirmOrder,
        onCancelOrder = viewModel::cancelOrder,
        onCloseWarehouseSheet = viewModel::closeWarehouseSheet,
        onCloseInstantSheet = viewModel::closeInstantSheet,
        onCloseVoucherInvoiceSheet = viewModel::closeVoucherInvoiceSheet
    )
}
