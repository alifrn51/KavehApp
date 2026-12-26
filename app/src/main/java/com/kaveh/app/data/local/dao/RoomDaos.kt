package com.kaveh.app.data.local.dao

import androidx.room.*
import com.kaveh.app.data.local.entity.*
import kotlinx.coroutines.flow.Flow

@Dao
interface CustomerDao {
    @Query("SELECT * FROM customer ORDER BY name ASC")
    fun getAllCustomers(): Flow<List<CustomerEntity>>

    @Query("SELECT * FROM customer WHERE id = :id")
    suspend fun getCustomerById(id: Long): CustomerEntity?

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertCustomer(customer: CustomerEntity): Long

    @Update
    suspend fun updateCustomer(customer: CustomerEntity)
}

@Dao
interface ThirdPartyDao {
    @Query("SELECT * FROM third_party ORDER BY name ASC")
    fun getAllThirdParties(): Flow<List<ThirdPartyEntity>>

    @Query("SELECT * FROM third_party WHERE id = :id")
    suspend fun getThirdPartyById(id: Long): ThirdPartyEntity?

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertThirdParty(thirdParty: ThirdPartyEntity): Long
}

@Dao
interface MasterDataDao {
    @Query("SELECT * FROM unit_definition ORDER BY id ASC")
    fun getAllUnits(): Flow<List<UnitDefinitionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUnit(unit: UnitDefinitionEntity): Long

    @Query("SELECT * FROM material_spec ORDER BY materialType ASC, thicknessMm ASC")
    fun getAllMaterialSpecs(): Flow<List<MaterialSpecEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMaterialSpec(spec: MaterialSpecEntity): Long
}

@Dao
interface InventoryDao {
    @Query("SELECT * FROM customer_inventory_item WHERE customerId = :customerId")
    fun getCustomerInventory(customerId: Long): Flow<List<CustomerInventoryItemEntity>>

    @Query("SELECT * FROM customer_inventory_item WHERE customerId = :customerId AND materialSpecId = :materialSpecId AND stage = :stage LIMIT 1")
    suspend fun getInventoryItem(customerId: Long, materialSpecId: Long, stage: String): CustomerInventoryItemEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertInventoryItem(item: CustomerInventoryItemEntity): Long

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertLedgerEntry(entry: InventoryLedgerEntryEntity): Long
}

@Dao
interface WorkOrderDao {
    @Query("SELECT * FROM work_order ORDER BY createdAt DESC")
    fun getAllOrders(): Flow<List<WorkOrderEntity>>

    @Query("SELECT * FROM work_order_line WHERE workOrderId = :workOrderId")
    fun getOrderLines(workOrderId: Long): Flow<List<WorkOrderLineEntity>>

    @Query("SELECT * FROM work_order WHERE id = :id")
    suspend fun getOrderById(id: Long): WorkOrderEntity?

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertOrder(order: WorkOrderEntity): Long

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertOrderLines(lines: List<WorkOrderLineEntity>)

    @Query("UPDATE work_order SET status = :status WHERE id = :orderId")
    suspend fun updateOrderStatus(orderId: Long, status: String)
}

@Dao
interface VoucherDao {
    @Query("SELECT * FROM delivery_voucher WHERE customerId = :customerId ORDER BY createdAt DESC")
    fun getVouchersForCustomer(customerId: Long): Flow<List<DeliveryVoucherEntity>>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertVoucher(voucher: DeliveryVoucherEntity): Long
}

@Dao
interface InvoiceDao {
    @Query("SELECT * FROM invoice WHERE customerId = :customerId ORDER BY createdAt DESC")
    fun getInvoicesForCustomer(customerId: Long): Flow<List<InvoiceEntity>>

    @Query("SELECT * FROM invoice WHERE id = :id")
    suspend fun getInvoiceById(id: Long): InvoiceEntity?

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertInvoice(invoice: InvoiceEntity): Long
}

@Dao
interface PaymentDao {
    @Query("SELECT * FROM payment WHERE customerId = :customerId ORDER BY createdAt DESC")
    fun getPaymentsForCustomer(customerId: Long): Flow<List<PaymentEntity>>

    @Query("SELECT * FROM payment WHERE id = :id")
    suspend fun getPaymentById(id: Long): PaymentEntity?

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertPayment(payment: PaymentEntity): Long

    @Query("UPDATE payment SET status = :status WHERE id = :id")
    suspend fun updatePaymentStatus(id: Long, status: String)
}

@Dao
interface LedgerDao {
    @Query("SELECT * FROM ledger_entry WHERE customerId = :customerId ORDER BY createdAt DESC")
    fun getCustomerLedger(customerId: Long): Flow<List<LedgerEntryEntity>>

    @Query("SELECT * FROM ledger_entry WHERE employeeId = :employeeId ORDER BY createdAt DESC")
    fun getEmployeeLedger(employeeId: Long): Flow<List<LedgerEntryEntity>>

    @Query("SELECT * FROM ledger_entry WHERE thirdPartyId = :thirdPartyId ORDER BY createdAt DESC")
    fun getThirdPartyLedger(thirdPartyId: Long): Flow<List<LedgerEntryEntity>>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertLedgerEntry(entry: LedgerEntryEntity): Long
}

@Dao
interface EmployeeDao {
    @Query("SELECT * FROM employee WHERE (:activeOnly = 0 OR isActive = 1) ORDER BY fullName ASC")
    fun getAllEmployees(activeOnly: Boolean): Flow<List<EmployeeEntity>>

    @Query("SELECT * FROM employee WHERE id = :id")
    suspend fun getEmployeeById(id: Long): EmployeeEntity?

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertEmployee(employee: EmployeeEntity): Long

    @Update
    suspend fun updateEmployee(employee: EmployeeEntity)
}

@Dao
interface AttendanceDao {
    @Query("SELECT * FROM attendance_record WHERE epochDay = :epochDay")
    fun getAttendanceForDay(epochDay: Long): Flow<List<AttendanceRecordEntity>>

    @Query("SELECT * FROM attendance_record WHERE employeeId = :employeeId AND epochDay BETWEEN :startDay AND :endDay")
    fun getAttendanceForEmployeePeriod(employeeId: Long, startDay: Long, endDay: Long): Flow<List<AttendanceRecordEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdateAttendance(record: AttendanceRecordEntity): Long
}

@Dao
interface PayrollDao {
    @Query("SELECT * FROM payroll_period WHERE yearJalali = :year AND monthJalali = :month LIMIT 1")
    fun getPayrollPeriod(year: Int, month: Int): Flow<PayrollPeriodEntity?>

    @Query("SELECT * FROM payroll_settlement WHERE payrollPeriodId = :periodId")
    fun getSettlementsForPeriod(periodId: Long): Flow<List<PayrollSettlementEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPeriod(period: PayrollPeriodEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSettlements(settlements: List<PayrollSettlementEntity>)

    @Query("UPDATE payroll_period SET isSettled = 1 WHERE id = :periodId")
    suspend fun markPeriodSettled(periodId: Long)
}

@Dao
interface ExpenseDao {
    @Query("SELECT * FROM expense WHERE epochDay BETWEEN :startDay AND :endDay ORDER BY epochDay DESC")
    fun getExpensesForPeriod(startDay: Long, endDay: Long): Flow<List<ExpenseEntity>>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertExpense(expense: ExpenseEntity): Long
}

@Dao
interface AssetDao {
    @Query("SELECT * FROM equipment_asset ORDER BY name ASC")
    fun getAllAssets(): Flow<List<EquipmentAssetEntity>>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertAsset(asset: EquipmentAssetEntity): Long

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertDepreciation(entry: DepreciationEntryEntity): Long
}

@Dao
interface BackupLogDao {
    @Query("SELECT * FROM backup_log ORDER BY timestamp DESC")
    fun getBackupLogs(): Flow<List<BackupLogEntity>>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertLog(log: BackupLogEntity): Long
}
