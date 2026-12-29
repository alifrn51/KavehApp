package com.kaveh.app.presentation.feature.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kaveh.app.domain.model.BackupLogModel
import com.kaveh.app.domain.model.CustomerInventoryItemModel
import com.kaveh.app.domain.model.InventoryStage
import com.kaveh.app.domain.model.InvoiceModel
import com.kaveh.app.domain.model.WorkOrderModel
import com.kaveh.app.domain.repository.BackupLogRepository
import com.kaveh.app.domain.repository.CustomerRepository
import com.kaveh.app.domain.repository.InventoryRepository
import com.kaveh.app.domain.repository.InvoiceRepository
import com.kaveh.app.domain.repository.WorkOrderRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    workOrderRepository: WorkOrderRepository,
    inventoryRepository: InventoryRepository,
    invoiceRepository: InvoiceRepository,
    customerRepository: CustomerRepository,
    backupLogRepository: BackupLogRepository
) : ViewModel() {

    val uiState: StateFlow<DashboardUiState> = combine(
        workOrderRepository.getAllOrders(),
        customerRepository.getAllCustomers(),
        backupLogRepository.getBackupLogs()
    ) { orders: List<WorkOrderModel>, customers, backupLogs: List<BackupLogModel> ->
        val latestBackup = backupLogs.firstOrNull()
        val totalOrders = orders.size.toLong()

        DashboardUiState(
            totalOrdersCount = totalOrders,
            totalRevenueAmount = 0L,
            totalPendingDebtAmount = 0L,
            rawSheetStockKg = 0.0,
            finishedGoodStockKg = 0.0,
            scrapStockKg = 0.0,
            lastBackupEpochDay = latestBackup?.timestamp?.let { it / 86_400_000L },
            lastBackupType = latestBackup?.backupType,
            isLoading = false,
            errorMessage = null
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000L),
        initialValue = DashboardUiState(isLoading = true)
    )
}
