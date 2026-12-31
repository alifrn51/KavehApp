package com.kaveh.app.presentation.feature.orders

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.kaveh.app.R
import com.kaveh.app.domain.model.DeliveryVoucherModel
import com.kaveh.app.domain.model.InvoiceModel
import com.kaveh.app.domain.model.WorkOrderModel
import com.kaveh.app.presentation.designsystem.components.KavehCard
import com.kaveh.app.presentation.designsystem.components.KavehInvoiceStatusChip
import com.kaveh.app.presentation.designsystem.components.KavehKpiCard
import com.kaveh.app.presentation.designsystem.components.KavehOrderStatusChip
import com.kaveh.app.presentation.designsystem.components.KavehTonalButton
import com.kaveh.app.presentation.designsystem.theme.LocalKavehColors
import com.kaveh.app.presentation.designsystem.theme.withTnum

/**
 * Preview BottomSheet demonstrating the strict separation between DeliveryVoucher (zero prices)
 * and Invoice (snapshotted financial rates).
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VoucherVsInvoiceSheet(
    order: WorkOrderModel,
    voucher: DeliveryVoucherModel?,
    invoice: InvoiceModel?,
    onDismissRequest: () -> Unit,
    onConfirmOrder: (Long) -> Unit,
    onCancelOrder: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    ModalBottomSheet(
        onDismissRequest = onDismissRequest,
        sheetState = sheetState,
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.surfaceContainer
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header & Order Status Chip
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = order.orderNumber,
                    style = MaterialTheme.typography.titleLarge.withTnum(),
                    color = MaterialTheme.colorScheme.onSurface
                )
                KavehOrderStatusChip(
                    status = order.status,
                    statusTitle = order.status.name
                )
            }

            // Operational Section: Delivery Voucher (Strictly ZERO Prices / Wages)
            KavehCard {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = stringResource(id = R.string.placeholder_orders_desc),
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = voucher?.voucherNumber ?: "-",
                        style = MaterialTheme.typography.bodyLarge.withTnum(),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    if (voucher?.driverName != null) {
                        Text(
                            text = voucher.driverName!!,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // Financial Section: Invoice (Holding Snapshotted Line Rates & Balances)
            if (invoice != null) {
                KavehCard {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = invoice.invoiceNumber,
                                style = MaterialTheme.typography.titleMedium.withTnum(),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            KavehInvoiceStatusChip(
                                status = invoice.status,
                                statusTitle = invoice.status.name
                            )
                        }

                        KavehKpiCard(
                            label = stringResource(id = R.string.nav_finance),
                            value = invoice.finalAmount,
                            accentColor = LocalKavehColors.current.cashPositive
                        )

                        KavehKpiCard(
                            label = stringResource(id = R.string.nav_finance),
                            value = invoice.remainingBalance,
                            accentColor = LocalKavehColors.current.debtWarning
                        )
                    }
                }
            }

            // Action Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                KavehTonalButton(
                    text = stringResource(id = R.string.btn_retry),
                    onClick = {
                        onCancelOrder(order.id)
                        onDismissRequest()
                    },
                    modifier = Modifier.weight(1f)
                )

                KavehTonalButton(
                    text = stringResource(id = R.string.quick_order_urgent),
                    onClick = {
                        onConfirmOrder(order.id)
                        onDismissRequest()
                    },
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
