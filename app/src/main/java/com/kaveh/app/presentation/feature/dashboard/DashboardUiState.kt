package com.kaveh.app.presentation.feature.dashboard

import androidx.compose.runtime.Immutable

/**
 * UI State representation for Kaveh Workshop Dashboard screen.
 * Holds monetary amounts in Long, stock weights in Double, backup metadata, and recent activity items.
 */
@Immutable
data class DashboardUiState(
    val totalOrdersCount: Long = 0L,
    val totalRevenueAmount: Long = 0L,
    val totalPendingDebtAmount: Long = 0L,
    val cashAndBankAmount: Long = 0L,
    val pendingDemandAmount: Long = 0L,
    val activeOrdersCount: Long = 0L,
    val backupSizeText: String? = null,
    val rawSheetStockKg: Double = 0.0,
    val finishedGoodStockKg: Double = 0.0,
    val scrapStockKg: Double = 0.0,
    val lastBackupEpochDay: Long? = null,
    val lastBackupType: String? = null,
    val recentActivities: List<WorkshopActivityItem> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
