package com.kaveh.app.presentation.feature.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AddAlert
import androidx.compose.material.icons.outlined.Inventory
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.kaveh.app.R
import com.kaveh.app.presentation.designsystem.components.KavehButton
import com.kaveh.app.presentation.designsystem.components.KavehCard
import com.kaveh.app.presentation.designsystem.components.KavehStateContainer
import com.kaveh.app.presentation.designsystem.components.KavehTonalButton
import com.kaveh.app.presentation.designsystem.components.KavehUiState
import com.kaveh.app.presentation.designsystem.theme.LocalKavehColors
import com.kaveh.app.presentation.designsystem.theme.withTnum

/**
 * Pure Stateless Dashboard Screen composable for Kaveh Workshop.
 * Renders backup status, quick order entry, 3 colored KPI cards, and recent workshop activities.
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

    val extendedColors = LocalKavehColors.current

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
            // 1. Backup Status Banner with Size
            DashboardBackupBanner(
                lastBackupEpochDay = stateData.lastBackupEpochDay,
                lastBackupType = stateData.lastBackupType,
                backupSizeText = stateData.backupSizeText,
                onBackupClick = onBackupClick
            )

            // 2. Three Colored KPI Cards Row (صندوق و بانک، مطالبات، سفارش فعال)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // صندوق و بانک (Cash & Bank - Green/Positive tint)
                Box(modifier = Modifier.weight(1f)) {
                    KavehCard(contentPadding = PaddingValues(12.dp)) {
                        Column {
                            Text(
                                text = "صندوق و بانک",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "۶۸.۴ م",
                                style = MaterialTheme.typography.titleMedium.withTnum(),
                                color = extendedColors.cashPositive
                            )
                        }
                    }
                }

                // مطالبات (Debt/Demands - Amber/Warning tint)
                Box(modifier = Modifier.weight(1f)) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = MaterialTheme.shapes.medium,
                        colors = CardDefaults.cardColors(
                            containerColor = extendedColors.debtWarning.copy(alpha = 0.15f),
                            contentColor = MaterialTheme.colorScheme.onSurface
                        ),
                        elevation = CardDefaults.cardElevation(0.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = "مطالبات",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "۴۵.۲ م",
                                style = MaterialTheme.typography.titleMedium.withTnum(),
                                color = extendedColors.debtWarning
                            )
                        }
                    }
                }

                // سفارش فعال (Active Orders - Neutral surface high)
                Box(modifier = Modifier.weight(1f)) {
                    KavehCard(contentPadding = PaddingValues(12.dp)) {
                        Column {
                            Text(
                                text = "سفارش فعال",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "${stateData.activeOrdersCount} مورد",
                                style = MaterialTheme.typography.titleMedium.withTnum(),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }

            // 3. Quick Order Entry Buttons ("سفارش انباری" and "سفارش فوری / نقدی")
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                KavehTonalButton(
                    text = stringResource(id = R.string.quick_order_stock),
                    onClick = onStockOrderClick,
                    modifier = Modifier.weight(1f),
                    leadingIcon = Icons.Outlined.Inventory
                )

                KavehButton(
                    text = stringResource(id = R.string.quick_order_urgent),
                    onClick = onUrgentOrderClick,
                    modifier = Modifier.weight(1f),
                    leadingIcon = Icons.Outlined.AddAlert
                )
            }

            // 4. Recent Workshop Activities Card ("فعالیت‌های اخیر کارگاه")
            KavehCard {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "فعالیت‌های اخیر کارگاه",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "امروز",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))

                    stateData.recentActivities.forEachIndexed { index, activity ->
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = activity.title,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )

                                if (activity.statusText != null) {
                                    Surface(
                                        shape = RoundedCornerShape(16.dp),
                                        color = extendedColors.cashPositive.copy(alpha = 0.15f)
                                    ) {
                                        Text(
                                            text = activity.statusText,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                            style = MaterialTheme.typography.labelSmall,
                                            color = extendedColors.cashPositive
                                        )
                                    }
                                } else if (activity.amountText != null) {
                                    Surface(
                                        shape = RoundedCornerShape(16.dp),
                                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f)
                                    ) {
                                        Text(
                                            text = activity.amountText,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                            style = MaterialTheme.typography.labelSmall.withTnum(),
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                }
                            }

                            Text(
                                text = activity.subtitle,
                                style = MaterialTheme.typography.bodySmall.withTnum(),
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        if (index < stateData.recentActivities.size - 1) {
                            Spacer(modifier = Modifier.height(4.dp))
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.2f))
                            Spacer(modifier = Modifier.height(4.dp))
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
