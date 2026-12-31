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
import com.kaveh.app.domain.calculator.InventoryCalculator
import com.kaveh.app.domain.model.InventoryStage
import com.kaveh.app.presentation.designsystem.components.KavehButton
import com.kaveh.app.presentation.designsystem.components.KavehInventoryBucketCard
import com.kaveh.app.presentation.designsystem.components.KavehTextField
import com.kaveh.app.presentation.designsystem.components.KavehTonalButton

/**
 * BottomSheet form for creating Stock/Inventory orders (INVENTORY).
 * Validates 3-stage customer inventory conservation rule (RAW = FINISHED + SCRAP + LOSS).
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WarehouseOrderSheet(
    onDismissRequest: () -> Unit,
    onSubmitOrder: (rawWeightKg: Double, finishedWeightKg: Double, scrapWeightKg: Double, processLossWeightKg: Double, manualWage: Long) -> Unit,
    modifier: Modifier = Modifier
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    var rawWeightText by remember { mutableStateOf("") }
    var finishedWeightText by remember { mutableStateOf("") }
    var scrapWeightText by remember { mutableStateOf("") }
    var processLossText by remember { mutableStateOf("") }
    var manualWageText by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    val rawWeight = rawWeightText.toDoubleOrNull() ?: 0.0
    val finishedWeight = finishedWeightText.toDoubleOrNull() ?: 0.0
    val scrapWeight = scrapWeightText.toDoubleOrNull() ?: 0.0
    val processLossWeight = processLossText.toDoubleOrNull() ?: 0.0
    val manualWage = manualWageText.toLongOrNull() ?: 0L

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
                text = stringResource(id = R.string.quick_order_stock),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            // 3-Stage Bucket Indicators
            KavehInventoryBucketCard(
                stage = InventoryStage.RAW_SHEET,
                stageTitle = stringResource(id = R.string.placeholder_inventory_desc),
                quantity = rawWeight,
                weightKg = rawWeight,
                unitLabel = "kg"
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                KavehTextField(
                    value = rawWeightText,
                    onValueChange = {
                        rawWeightText = it
                        errorMessage = null
                    },
                    label = stringResource(id = R.string.nav_inventory),
                    isAmountInput = true,
                    modifier = Modifier.weight(1f)
                )

                KavehTextField(
                    value = finishedWeightText,
                    onValueChange = {
                        finishedWeightText = it
                        errorMessage = null
                    },
                    label = stringResource(id = R.string.nav_orders),
                    isAmountInput = true,
                    modifier = Modifier.weight(1f)
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                KavehTextField(
                    value = scrapWeightText,
                    onValueChange = {
                        scrapWeightText = it
                        errorMessage = null
                    },
                    label = stringResource(id = R.string.nav_inventory),
                    isAmountInput = true,
                    modifier = Modifier.weight(1f)
                )

                KavehTextField(
                    value = processLossText,
                    onValueChange = {
                        processLossText = it
                        errorMessage = null
                    },
                    label = stringResource(id = R.string.nav_orders),
                    isAmountInput = true,
                    modifier = Modifier.weight(1f)
                )
            }

            KavehTextField(
                value = manualWageText,
                onValueChange = {
                    manualWageText = it
                    errorMessage = null
                },
                label = stringResource(id = R.string.nav_finance),
                isAmountInput = true,
                modifier = Modifier.fillMaxWidth()
            )

            if (errorMessage != null) {
                Text(
                    text = errorMessage!!,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.error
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
                    text = stringResource(id = R.string.quick_order_stock),
                    onClick = {
                        val validation = InventoryCalculator.verifyConversionBalance(
                            rawWeightKg = rawWeight,
                            finishedWeightKg = finishedWeight,
                            scrapWeightKg = scrapWeight,
                            processLossWeightKg = processLossWeight
                        )
                        if (validation is com.kaveh.app.core.util.AppResult.Success) {
                            onSubmitOrder(rawWeight, finishedWeight, scrapWeight, processLossWeight, manualWage)
                        } else if (validation is com.kaveh.app.core.util.AppResult.Error) {
                            errorMessage = (validation.error as com.kaveh.app.core.util.AppError.InvalidCalculation).message
                        }
                    },
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
