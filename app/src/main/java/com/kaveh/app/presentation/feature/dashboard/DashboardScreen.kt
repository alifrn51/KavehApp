package com.kaveh.app.presentation.feature.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ReceiptLong
import androidx.compose.material.icons.outlined.AccountBalance
import androidx.compose.material.icons.outlined.AddAlert
import androidx.compose.material.icons.outlined.Inventory
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.kaveh.app.R
import com.kaveh.app.domain.model.InventoryStage
import com.kaveh.app.presentation.designsystem.components.KavehButton
import com.kaveh.app.presentation.designsystem.components.KavehCard
import com.kaveh.app.presentation.designsystem.components.KavehInventoryBucketCard
import com.kaveh.app.presentation.designsystem.components.KavehKpiCard
import com.kaveh.app.presentation.designsystem.components.KavehStateContainer
import com.kaveh.app.presentation.designsystem.components.KavehTonalButton
import com.kaveh.app.presentation.designsystem.components.KavehUiState
import com.kaveh.app.presentation.designsystem.theme.LocalKavehColors

/**
 * Pure Stateless Dashboard Screen composable for Kaveh Workshop.
 * Renders backup status, quick order entry, financial KPIs, and 3-stage customer inventory summary.
 */
@Composable
fun DashboardScreen(
    uiState: DashboardUiState,
    modifier: Modifier = Modifier,
    onUrgentOrderClick: () -> Unit = {},
    onStockOrderClick: () -> Unit = {},
    onBackupClick: () -> Unit = {},
    onRetry: () -> Unit = {}
) {
    val kavehUiState = when {
        uiState.isLoading -> KavehUiState.Loading
        uiState.errorMessage != null -> KavehUiState.Error(
            message = uiState.errorMessage,
            onRetry = onRetry
        )
        else -> KavehUiState.Content(uiState)
    }

    KavehStateContainer(
        state = kavehUiState,
        modifier = modifier
    ) { stateData ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Backup Status Banner
            DashboardBackupBanner(
                lastBackupEpochDay = stateData.lastBackupEpochDay,
                lastBackupType = stateData.lastBackupType,
                onBackupClick = onBackupClick
            )

            // Quick Order Entry Card
            KavehCard {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = stringResource(id = R.string.nav_dashboard),
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        KavehButton(
                            text = stringResource(id = R.string.quick_order_urgent),
                            onClick = onUrgentOrderClick,
                            modifier = Modifier.weight(1f),
                            leadingIcon = Icons.Outlined.AddAlert
                        )

                        KavehTonalButton(
                            text = stringResource(id = R.string.quick_order_stock),
                            onClick = onStockOrderClick,
                            modifier = Modifier.weight(1f),
                            leadingIcon = Icons.Outlined.Inventory
                        )
                    }
                }
            }

            // Financial & Operational KPI Section
            Text(
                text = stringResource(id = R.string.placeholder_dashboard_desc),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            KavehKpiCard(
                label = stringResource(id = R.string.nav_orders),
                value = stateData.totalOrdersCount,
                icon = Icons.AutoMirrored.Outlined.ReceiptLong
            )

            KavehKpiCard(
                label = stringResource(id = R.string.nav_finance),
                value = stateData.totalRevenueAmount,
                icon = Icons.Outlined.AccountBalance,
                accentColor = LocalKavehColors.current.cashPositive
            )

            // Customer Inventory 3-Stage Summary
            Text(
                text = stringResource(id = R.string.nav_inventory),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            KavehInventoryBucketCard(
                stage = InventoryStage.RAW_SHEET,
                stageTitle = stringResource(id = R.string.placeholder_inventory_desc),
                quantity = stateData.rawSheetStockKg,
                weightKg = stateData.rawSheetStockKg,
                unitLabel = "kg"
            )

            KavehInventoryBucketCard(
                stage = InventoryStage.FINISHED_GOOD,
                stageTitle = stringResource(id = R.string.placeholder_inventory_desc),
                quantity = stateData.finishedGoodStockKg,
                weightKg = stateData.finishedGoodStockKg,
                unitLabel = "kg"
            )

            KavehInventoryBucketCard(
                stage = InventoryStage.REUSABLE_SCRAP,
                stageTitle = stringResource(id = R.string.placeholder_inventory_desc),
                quantity = stateData.scrapStockKg,
                weightKg = stateData.scrapStockKg,
                unitLabel = "kg"
            )

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
