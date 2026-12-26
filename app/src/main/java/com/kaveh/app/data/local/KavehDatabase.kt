package com.kaveh.app.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.kaveh.app.data.local.dao.*
import com.kaveh.app.data.local.entity.*

@Database(
    entities = [
        CustomerEntity::class,
        ThirdPartyEntity::class,
        UnitDefinitionEntity::class,
        MaterialSpecEntity::class,
        CustomerInventoryItemEntity::class,
        InventoryLedgerEntryEntity::class,
        WorkOrderEntity::class,
        WorkOrderLineEntity::class,
        ConversionMappingEntity::class,
        DeliveryVoucherEntity::class,
        InvoiceEntity::class,
        PaymentEntity::class,
        AttachmentReceiptEntity::class,
        LedgerEntryEntity::class,
        EmployeeEntity::class,
        AttendanceRecordEntity::class,
        PayrollPeriodEntity::class,
        PayrollSettlementEntity::class,
        ExpenseEntity::class,
        EquipmentAssetEntity::class,
        DepreciationEntryEntity::class,
        BackupLogEntity::class
    ],
    version = 1,
    exportSchema = true
)
@TypeConverters(com.kaveh.app.data.local.TypeConverters::class)
abstract class KavehDatabase : RoomDatabase() {
    abstract fun customerDao(): CustomerDao
    abstract fun thirdPartyDao(): ThirdPartyDao
    abstract fun masterDataDao(): MasterDataDao
    abstract fun inventoryDao(): InventoryDao
    abstract fun workOrderDao(): WorkOrderDao
    abstract fun voucherDao(): VoucherDao
    abstract fun invoiceDao(): InvoiceDao
    abstract fun paymentDao(): PaymentDao
    abstract fun ledgerDao(): LedgerDao
    abstract fun employeeDao(): EmployeeDao
    abstract fun attendanceDao(): AttendanceDao
    abstract fun payrollDao(): PayrollDao
    abstract fun expenseDao(): ExpenseDao
    abstract fun assetDao(): AssetDao
    abstract fun backupLogDao(): BackupLogDao
}
