package com.kaveh.app.domain.repository

import com.kaveh.app.core.util.AppResult
import com.kaveh.app.domain.model.*
import kotlinx.coroutines.flow.Flow

interface CustomerRepository {
    fun getAllCustomers(): Flow<List<CustomerModel>>
    suspend fun getCustomerById(id: Long): CustomerModel?
    suspend fun insertCustomer(customer: CustomerModel): Long
    suspend fun updateCustomer(customer: CustomerModel)
}

interface ThirdPartyRepository {
    fun getAllThirdParties(): Flow<List<ThirdPartyModel>>
    suspend fun getThirdPartyById(id: Long): ThirdPartyModel?
    suspend fun insertThirdParty(thirdParty: ThirdPartyModel): Long
}

interface MasterDataRepository {
    fun getAllUnits(): Flow<List<UnitDefinitionModel>>
    suspend fun insertUnit(unit: UnitDefinitionModel): Long
    fun getAllMaterialSpecs(): Flow<List<MaterialSpecModel>>
    suspend fun insertMaterialSpec(spec: MaterialSpecModel): Long
}

interface InventoryRepository {
    fun getCustomerInventory(customerId: Long): Flow<List<CustomerInventoryItemModel>>
    fun getInventoryItem(customerId: Long, specId: Long, stage: InventoryStage): Flow<CustomerInventoryItemModel?>
    suspend fun convertSheetTransaction(
        customerId: Long,
        rawSpecId: Long,
        rawDeductionQty: Double,
        finishedGoodQty: Double,
        scrapQty: Double,
        processLossQty: Double,
        referenceId: Long
    ): AppResult<Unit>
}

interface WorkOrderRepository {
    fun getAllOrders(): Flow<List<WorkOrderModel>>
    fun getOrderLines(orderId: Long): Flow<List<WorkOrderLineModel>>
    suspend fun getOrderById(id: Long): WorkOrderModel?
    suspend fun createOrder(order: WorkOrderModel, lines: List<WorkOrderLineModel>): AppResult<Long>
    suspend fun confirmOrder(orderId: Long): AppResult<Unit>
    suspend fun cancelOrder(orderId: Long): AppResult<Unit>
}

interface VoucherRepository {
    fun getVouchersForCustomer(customerId: Long): Flow<List<DeliveryVoucherModel>>
    suspend fun issueVoucher(voucher: DeliveryVoucherModel): AppResult<Long>
}

interface InvoiceRepository {
    fun getInvoicesForCustomer(customerId: Long): Flow<List<InvoiceModel>>
    suspend fun getInvoiceById(id: Long): InvoiceModel?
    suspend fun issueInvoice(invoice: InvoiceModel): AppResult<Long>
}

interface PaymentRepository {
    fun getPaymentsForCustomer(customerId: Long): Flow<List<PaymentModel>>
    suspend fun recordPaymentTransaction(payment: PaymentModel): AppResult<Long>
    suspend fun reversePaymentTransaction(paymentId: Long): AppResult<Unit>
}

interface LedgerRepository {
    fun getCustomerLedger(customerId: Long): Flow<List<LedgerEntryModel>>
    fun getEmployeeLedger(employeeId: Long): Flow<List<LedgerEntryModel>>
    fun getThirdPartyLedger(thirdPartyId: Long): Flow<List<LedgerEntryModel>>
    suspend fun insertLedgerEntry(entry: LedgerEntryModel): Long
}

interface EmployeeRepository {
    fun getAllEmployees(activeOnly: Boolean = true): Flow<List<EmployeeModel>>
    suspend fun getEmployeeById(id: Long): EmployeeModel?
    suspend fun insertEmployee(employee: EmployeeModel): Long
    suspend fun updateEmployee(employee: EmployeeModel)
}

interface AttendanceRepository {
    fun getAttendanceForDay(epochDay: Long): Flow<List<AttendanceRecordModel>>
    fun getAttendanceForEmployeePeriod(employeeId: Long, startEpochDay: Long, endEpochDay: Long): Flow<List<AttendanceRecordModel>>
    suspend fun recordAttendance(record: AttendanceRecordModel): Long
}

interface PayrollRepository {
    fun getPayrollPeriod(yearJalali: Int, monthJalali: Int): Flow<PayrollPeriodModel?>
    fun getSettlementsForPeriod(periodId: Long): Flow<List<PayrollSettlementModel>>
    suspend fun calculatePeriodPayroll(periodId: Long): AppResult<List<PayrollSettlementModel>>
    suspend fun settlePayrollPeriod(periodId: Long): AppResult<Unit>
}

interface ExpenseRepository {
    fun getExpensesForPeriod(startEpochDay: Long, endEpochDay: Long): Flow<List<ExpenseModel>>
    suspend fun recordExpense(expense: ExpenseModel): AppResult<Long>
}

interface AssetRepository {
    fun getAllAssets(): Flow<List<EquipmentAssetModel>>
    suspend fun insertAsset(asset: EquipmentAssetModel): Long
    suspend fun recordDepreciation(entry: DepreciationEntryModel): Long
}

interface BackupLogRepository {
    fun getBackupLogs(): Flow<List<BackupLogModel>>
    suspend fun logBackup(log: BackupLogModel): Long
}
