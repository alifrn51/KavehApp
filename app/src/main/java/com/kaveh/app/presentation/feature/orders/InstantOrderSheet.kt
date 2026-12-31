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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.kaveh.app.R
import com.kaveh.app.domain.model.PaymentDestination
import com.kaveh.app.presentation.designsystem.components.KavehButton
import com.kaveh.app.presentation.designsystem.components.KavehTextField
import com.kaveh.app.presentation.designsystem.components.KavehTonalButton

/**
 * BottomSheet form for Walk-in Instant orders (WALK_IN_INSTANT).
 * Friction-free single-page order creation with manual wage Long and payment method.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InstantOrderSheet(
    onDismissRequest: () -> Unit,
    onSubmitOrder: (customerName: String, operationType: String, lengthMm: Double, widthMm: Double, quantity: Int, wagePerUnit: Long, destination: PaymentDestination) -> Unit,
    modifier: Modifier = Modifier
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    var customerNameText by remember { mutableStateOf("") }
    var operationTypeText by remember { mutableStateOf("") }
    var lengthMmText by remember { mutableStateOf("") }
    var widthMmText by remember { mutableStateOf("") }
    var quantityText by remember { mutableStateOf("") }
    var wagePerUnitText by remember { mutableStateOf("") }
    var selectedDestination by remember { mutableStateOf(PaymentDestination.WORKSHOP_CASH) }

    val lengthMm = lengthMmText.toDoubleOrNull() ?: 0.0
    val widthMm = widthMmText.toDoubleOrNull() ?: 0.0
    val quantity = quantityText.toIntOrNull() ?: 1
    val wagePerUnit = wagePerUnitText.toLongOrNull() ?: 0L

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
            Text(
                text = stringResource(id = R.string.quick_order_urgent),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            KavehTextField(
                value = customerNameText,
                onValueChange = { customerNameText = it },
                label = stringResource(id = R.string.nav_inventory),
                modifier = Modifier.fillMaxWidth()
            )

            KavehTextField(
                value = operationTypeText,
                onValueChange = { operationTypeText = it },
                label = stringResource(id = R.string.placeholder_orders_desc),
                modifier = Modifier.fillMaxWidth()
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                KavehTextField(
                    value = lengthMmText,
                    onValueChange = { lengthMmText = it },
                    label = stringResource(id = R.string.nav_inventory),
                    isAmountInput = true,
                    modifier = Modifier.weight(1f)
                )

                KavehTextField(
                    value = widthMmText,
                    onValueChange = { widthMmText = it },
                    label = stringResource(id = R.string.nav_inventory),
                    isAmountInput = true,
                    modifier = Modifier.weight(1f)
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                KavehTextField(
                    value = quantityText,
                    onValueChange = { quantityText = it },
                    label = stringResource(id = R.string.nav_orders),
                    isAmountInput = true,
                    modifier = Modifier.weight(1f)
                )

                KavehTextField(
                    value = wagePerUnitText,
                    onValueChange = { wagePerUnitText = it },
                    label = stringResource(id = R.string.nav_finance),
                    isAmountInput = true,
                    modifier = Modifier.weight(1f)
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                KavehTonalButton(
                    text = stringResource(id = R.string.state_empty_title),
                    onClick = onDismissRequest,
                    modifier = Modifier.weight(1f)
                )

                KavehButton(
                    text = stringResource(id = R.string.quick_order_urgent),
                    onClick = {
                        onSubmitOrder(
                            customerNameText,
                            operationTypeText,
                            lengthMm,
                            widthMm,
                            quantity,
                            wagePerUnit,
                            selectedDestination
                        )
                    },
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
