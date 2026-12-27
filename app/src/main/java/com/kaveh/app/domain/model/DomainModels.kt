package com.kaveh.app.domain.model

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
