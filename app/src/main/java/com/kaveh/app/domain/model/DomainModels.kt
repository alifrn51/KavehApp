package com.kaveh.app.domain.model

data class CustomerModel(
    val id: Long = 0,
    val name: String,
    val phoneNumber: String? = null,
    val customerType: CustomerType = CustomerType.REGULAR,
    val notes: String? = null,
    val createdAt: Long = System.currentTimeMillis()
)

data class ThirdPartyModel(
    val id: Long = 0,
    val name: String,
    val category: String,
    val phoneNumber: String? = null,
    val notes: String? = null
)

data class UnitDefinitionModel(
    val id: Long = 0,
    val name: String,
    val isSystemDefault: Boolean = false
)

data class MaterialSpecModel(
    val id: Long = 0,
    val materialType: String,
    val thicknessMm: Double,
    val densityGcm3: Double = 7.85 // Default steel density g/cm3
)

data class CustomerInventoryItemModel(
    val id: Long = 0,
    val customerId: Long,
    val materialSpecId: Long,
    val stage: InventoryStage,
    val lengthMm: Double,
    val widthMm: Double,
    val quantity: Double,
    val totalWeightKg: Double,
    val updatedAt: Long = System.currentTimeMillis()
)

data class InventoryLedgerEntryModel(
    val id: Long = 0,
    val customerId: Long,
    val materialSpecId: Long,
    val stage: InventoryStage,
    val quantityChange: Double,
    val weightChangeKg: Double,
    val referenceType: String,
    val referenceId: Long,
    val epochDay: Long,
    val createdAt: Long = System.currentTimeMillis()
)

data class WorkOrderModel(
    val id: Long = 0,
    val orderNumber: String,
    val customerId: Long,
    val orderType: OrderType,
    val status: OrderStatus = OrderStatus.DRAFT,
    val notes: String? = null,
    val epochDay: Long,
    val createdAt: Long = System.currentTimeMillis()
)

data class WorkOrderLineModel(
    val id: Long = 0,
    val workOrderId: Long,
    val operationType: String, // خم‌کاری, برش‌کاری, پانچ
    val materialSpecId: Long,
    val lengthMm: Double,
    val widthMm: Double,
    val quantity: Int,
    val unitNameSnapshot: String,
    val manualWageSnapshot: Long, // Monetary -> Long
    val lineTotalWage: Long // Monetary -> Long
)

data class ConversionMappingModel(
    val id: Long = 0,
    val workOrderId: Long,
    val rawSheetInventoryId: Long,
    val finishedGoodQuantity: Int,
    val scrapQuantity: Int,
    val scrapLengthMm: Double,
    val scrapWidthMm: Double,
    val processLossWeightKg: Double
)

/**
 * DeliveryVoucher holds operational data ONLY. Zero pricing or monetary fields.
 */
data class DeliveryVoucherModel(
    val id: Long = 0,
    val voucherNumber: String,
    val workOrderId: Long,
    val customerId: Long,
    val driverName: String? = null,
    val plateNumber: String? = null,
    val epochDay: Long,
    val createdAt: Long = System.currentTimeMillis()
)

data class InvoiceModel(
    val id: Long = 0,
    val invoiceNumber: String,
    val workOrderId: Long,
    val customerId: Long,
    val totalWageAmount: Long, // Monetary -> Long
    val totalMaterialAmount: Long, // Monetary -> Long
    val discountAmount: Long, // Monetary -> Long
    val taxAmount: Long, // Monetary -> Long
    val finalAmount: Long, // Monetary -> Long
    val paidAmount: Long, // Monetary -> Long
    val remainingBalance: Long, // Monetary -> Long
    val status: InvoiceStatus = InvoiceStatus.ISSUED,
    val epochDay: Long,
    val createdAt: Long = System.currentTimeMillis()
)

data class PaymentModel(
    val id: Long = 0,
    val customerId: Long,
    val invoiceId: Long? = null,
    val amount: Long, // Monetary -> Long
    val destination: PaymentDestination,
    val payeeEmployeeId: Long? = null,
    val payeeThirdPartyId: Long? = null,
    val paymentType: PaymentType = PaymentType.DIRECT,
    val status: PaymentStatus = PaymentStatus.COMPLETED, // COMPLETED / REVERSED
    val trackingNumber: String? = null,
    val notes: String? = null,
    val epochDay: Long,
    val createdAt: Long = System.currentTimeMillis()
)

data class AttachmentReceiptModel(
    val id: Long = 0,
    val paymentId: Long,
    val filePath: String,
    val fileType: String,
    val createdAt: Long = System.currentTimeMillis()
)

data class LedgerEntryModel(
    val id: Long = 0,
    val customerId: Long? = null,
    val employeeId: Long? = null,
    val thirdPartyId: Long? = null,
    val entryType: LedgerType,
    val amount: Long, // Monetary -> Long
    val description: String,
    val referenceType: String,
    val referenceId: Long,
    val isReversal: Boolean = false,
    val epochDay: Long,
    val createdAt: Long = System.currentTimeMillis()
)

data class EmployeeModel(
    val id: Long = 0,
    val fullName: String,
    val phoneNumber: String? = null,
    val wageType: WageType,
    val baseRate: Long, // Monetary -> Long
    val isActive: Boolean = true,
    val createdAt: Long = System.currentTimeMillis()
)

data class AttendanceRecordModel(
    val id: Long = 0,
    val employeeId: Long,
    val epochDay: Long,
    val status: AttendanceStatus = AttendanceStatus.PRESENT,
    val isManualOverride: Boolean = false,
    val notes: String? = null
)

data class PayrollPeriodModel(
    val id: Long = 0,
    val yearJalali: Int,
    val monthJalali: Int,
    val startEpochDay: Long,
    val endEpochDay: Long,
    val isSettled: Boolean = false
)

data class PayrollSettlementModel(
    val id: Long = 0,
    val payrollPeriodId: Long,
    val employeeId: Long,
    val attendedDays: Int,
    val paidLeaveDays: Int,
    val unpaidLeaveDays: Int,
    val grossSalary: Long, // Monetary -> Long
    val directPaymentsDeduction: Long, // Monetary -> Long
    val netPayable: Long, // Monetary -> Long
    val isPaid: Boolean = false,
    val paidAt: Long? = null
)

data class ExpenseModel(
    val id: Long = 0,
    val category: ExpenseCategory,
    val amount: Long, // Monetary -> Long
    val paymentSource: PaymentDestination,
    val description: String,
    val epochDay: Long,
    val createdAt: Long = System.currentTimeMillis()
)

data class EquipmentAssetModel(
    val id: Long = 0,
    val name: String,
    val purchasePrice: Long, // Monetary -> Long
    val usefulLifeYears: Int,
    val purchaseEpochDay: Long
)

data class DepreciationEntryModel(
    val id: Long = 0,
    val assetId: Long,
    val amount: Long, // Monetary -> Long
    val yearJalali: Int,
    val epochDay: Long
)

data class BackupLogModel(
    val id: Long = 0,
    val backupType: String,
    val filePath: String,
    val fileSizeBytes: Long,
    val status: String,
    val timestamp: Long = System.currentTimeMillis()
)
