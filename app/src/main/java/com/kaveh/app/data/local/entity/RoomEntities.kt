package com.kaveh.app.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "customer",
    indices = [
        Index(value = ["name"], name = "idx_customer_name"),
        Index(value = ["phoneNumber"], name = "idx_customer_phone")
    ]
)
data class CustomerEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val phoneNumber: String? = null,
    val customerType: String = "REGULAR",
    val notes: String? = null,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(
    tableName = "third_party",
    indices = [Index(value = ["name"], name = "idx_third_party_name")]
)
data class ThirdPartyEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val category: String,
    val phoneNumber: String? = null,
    val notes: String? = null
)

@Entity(tableName = "unit_definition")
data class UnitDefinitionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val isSystemDefault: Boolean = false
)

@Entity(
    tableName = "material_spec",
    indices = [Index(value = ["materialType", "thicknessMm"], unique = true, name = "idx_material_type_thickness")]
)
data class MaterialSpecEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val materialType: String,
    val thicknessMm: Double,
    val densityGcm3: Double = 7.85
)

@Entity(
    tableName = "customer_inventory_item",
    foreignKeys = [
        ForeignKey(
            entity = CustomerEntity::class,
            parentColumns = ["id"],
            childColumns = ["customerId"],
            onDelete = ForeignKey.RESTRICT
        ),
        ForeignKey(
            entity = MaterialSpecEntity::class,
            parentColumns = ["id"],
            childColumns = ["materialSpecId"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [Index(value = ["customerId", "materialSpecId", "stage"], name = "idx_cust_inv_cust_spec_stage")]
)
data class CustomerInventoryItemEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val customerId: Long,
    val materialSpecId: Long,
    val stage: String,
    val lengthMm: Double,
    val widthMm: Double,
    val quantity: Double,
    val totalWeightKg: Double,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(
    tableName = "inventory_ledger_entry",
    foreignKeys = [
        ForeignKey(
            entity = CustomerEntity::class,
            parentColumns = ["id"],
            childColumns = ["customerId"],
            onDelete = ForeignKey.RESTRICT
        ),
        ForeignKey(
            entity = MaterialSpecEntity::class,
            parentColumns = ["id"],
            childColumns = ["materialSpecId"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [
        Index(value = ["customerId"], name = "idx_inv_ledger_cust"),
        Index(value = ["referenceType", "referenceId"], name = "idx_inv_ledger_ref")
    ]
)
data class InventoryLedgerEntryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val customerId: Long,
    val materialSpecId: Long,
    val stage: String,
    val quantityChange: Double,
    val weightChangeKg: Double,
    val referenceType: String,
    val referenceId: Long,
    val epochDay: Long,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(
    tableName = "work_order",
    foreignKeys = [
        ForeignKey(
            entity = CustomerEntity::class,
            parentColumns = ["id"],
            childColumns = ["customerId"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [
        Index(value = ["orderNumber"], unique = true, name = "idx_order_number"),
        Index(value = ["customerId", "status"], name = "idx_order_customer_status")
    ]
)
data class WorkOrderEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val orderNumber: String,
    val customerId: Long,
    val orderType: String,
    val status: String = "DRAFT",
    val notes: String? = null,
    val epochDay: Long,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(
    tableName = "work_order_line",
    foreignKeys = [
        ForeignKey(
            entity = WorkOrderEntity::class,
            parentColumns = ["id"],
            childColumns = ["workOrderId"],
            onDelete = ForeignKey.RESTRICT // User Adjustment #2: RESTRICT instead of CASCADE
        ),
        ForeignKey(
            entity = MaterialSpecEntity::class,
            parentColumns = ["id"],
            childColumns = ["materialSpecId"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [Index(value = ["workOrderId"], name = "idx_order_line_order_id")]
)
data class WorkOrderLineEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val workOrderId: Long,
    val operationType: String,
    val materialSpecId: Long,
    val lengthMm: Double,
    val widthMm: Double,
    val quantity: Int,
    val unitNameSnapshot: String,
    val manualWageSnapshot: Long, // Monetary -> Long
    val lineTotalWage: Long // Monetary -> Long
)

@Entity(
    tableName = "conversion_mapping",
    foreignKeys = [
        ForeignKey(
            entity = WorkOrderEntity::class,
            parentColumns = ["id"],
            childColumns = ["workOrderId"],
            onDelete = ForeignKey.RESTRICT
        ),
        ForeignKey(
            entity = CustomerInventoryItemEntity::class,
            parentColumns = ["id"],
            childColumns = ["rawSheetInventoryId"],
            onDelete = ForeignKey.RESTRICT
        )
    ]
)
data class ConversionMappingEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val workOrderId: Long,
    val rawSheetInventoryId: Long,
    val finishedGoodQuantity: Int,
    val scrapQuantity: Int,
    val scrapLengthMm: Double,
    val scrapWidthMm: Double,
    val processLossWeightKg: Double
)

/**
 * DeliveryVoucher Entity (Operational document - strictly ZERO prices or monetary fields).
 */
@Entity(
    tableName = "delivery_voucher",
    foreignKeys = [
        ForeignKey(
            entity = WorkOrderEntity::class,
            parentColumns = ["id"],
            childColumns = ["workOrderId"],
            onDelete = ForeignKey.RESTRICT
        ),
        ForeignKey(
            entity = CustomerEntity::class,
            parentColumns = ["id"],
            childColumns = ["customerId"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [
        Index(value = ["voucherNumber"], unique = true, name = "idx_voucher_number"),
        Index(value = ["workOrderId"], name = "idx_voucher_order")
    ]
)
data class DeliveryVoucherEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val voucherNumber: String,
    val workOrderId: Long,
    val customerId: Long,
    val driverName: String? = null,
    val plateNumber: String? = null,
    val epochDay: Long,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(
    tableName = "invoice",
    foreignKeys = [
        ForeignKey(
            entity = WorkOrderEntity::class,
            parentColumns = ["id"],
            childColumns = ["workOrderId"],
            onDelete = ForeignKey.RESTRICT
        ),
        ForeignKey(
            entity = CustomerEntity::class,
            parentColumns = ["id"],
            childColumns = ["customerId"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [
        Index(value = ["invoiceNumber"], unique = true, name = "idx_invoice_number"),
        Index(value = ["customerId"], name = "idx_invoice_customer")
    ]
)
data class InvoiceEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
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
    val status: String = "ISSUED",
    val epochDay: Long,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(
    tableName = "payment",
    foreignKeys = [
        ForeignKey(
            entity = CustomerEntity::class,
            parentColumns = ["id"],
            childColumns = ["customerId"],
            onDelete = ForeignKey.RESTRICT
        ),
        ForeignKey(
            entity = InvoiceEntity::class,
            parentColumns = ["id"],
            childColumns = ["invoiceId"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [
        Index(value = ["customerId"], name = "idx_payment_customer"),
        Index(value = ["paymentDestination"], name = "idx_payment_dest")
    ]
)
data class PaymentEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val customerId: Long,
    val invoiceId: Long? = null,
    val amount: Long, // Monetary -> Long
    val paymentDestination: String, // WORKSHOP_CASH, WORKSHOP_BANK, EMPLOYEE, THIRD_PARTY
    val payeeEmployeeId: Long? = null,
    val payeeThirdPartyId: Long? = null,
    val paymentType: String = "DIRECT", // DIRECT, OFFSET_3WAY
    val status: String = "COMPLETED", // User Adjustment #3: COMPLETED / REVERSED
    val trackingNumber: String? = null,
    val notes: String? = null,
    val epochDay: Long,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(
    tableName = "attachment_receipt",
    foreignKeys = [
        ForeignKey(
            entity = PaymentEntity::class,
            parentColumns = ["id"],
            childColumns = ["paymentId"],
            onDelete = ForeignKey.RESTRICT // User Adjustment #2: RESTRICT instead of CASCADE
        )
    ]
)
data class AttachmentReceiptEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val paymentId: Long,
    val filePath: String,
    val fileType: String,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(
    tableName = "ledger_entry",
    foreignKeys = [
        ForeignKey(
            entity = CustomerEntity::class,
            parentColumns = ["id"],
            childColumns = ["customerId"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [
        Index(value = ["customerId"], name = "idx_ledger_customer"),
        Index(value = ["employeeId"], name = "idx_ledger_employee"),
        Index(value = ["epochDay"], name = "idx_ledger_epoch")
    ]
)
data class LedgerEntryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val customerId: Long? = null,
    val employeeId: Long? = null,
    val thirdPartyId: Long? = null,
    val entryType: String, // DEBIT, CREDIT
    val amount: Long, // Monetary -> Long
    val description: String,
    val referenceType: String,
    val referenceId: Long,
    val isReversal: Boolean = false,
    val epochDay: Long,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(
    tableName = "employee",
    indices = [Index(value = ["isActive"], name = "idx_employee_active")]
)
data class EmployeeEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val fullName: String,
    val phoneNumber: String? = null,
    val wageType: String, // DAILY, MONTHLY
    val baseRate: Long, // Monetary -> Long
    val isActive: Boolean = true,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(
    tableName = "attendance_record",
    foreignKeys = [
        ForeignKey(
            entity = EmployeeEntity::class,
            parentColumns = ["id"],
            childColumns = ["employeeId"],
            onDelete = ForeignKey.RESTRICT // User Adjustment #2: RESTRICT instead of CASCADE
        )
    ],
    indices = [Index(value = ["employeeId", "epochDay"], unique = true, name = "idx_attendance_emp_day")]
)
data class AttendanceRecordEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val employeeId: Long,
    val epochDay: Long, // Anchored at local noon 12:00:00
    val status: String = "PRESENT",
    val isManualOverride: Boolean = false,
    val notes: String? = null
)

@Entity(
    tableName = "payroll_period",
    indices = [Index(value = ["yearJalali", "monthJalali"], unique = true, name = "idx_payroll_period_year_month")]
)
data class PayrollPeriodEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val yearJalali: Int,
    val monthJalali: Int,
    val startEpochDay: Long,
    val endEpochDay: Long,
    val isSettled: Boolean = false
)

@Entity(
    tableName = "payroll_settlement",
    foreignKeys = [
        ForeignKey(
            entity = PayrollPeriodEntity::class,
            parentColumns = ["id"],
            childColumns = ["payrollPeriodId"],
            onDelete = ForeignKey.RESTRICT
        ),
        ForeignKey(
            entity = EmployeeEntity::class,
            parentColumns = ["id"],
            childColumns = ["employeeId"],
            onDelete = ForeignKey.RESTRICT
        )
    ]
)
data class PayrollSettlementEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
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

@Entity(tableName = "expense")
data class ExpenseEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val category: String,
    val amount: Long, // Monetary -> Long
    val paymentSource: String,
    val description: String,
    val epochDay: Long,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "equipment_asset")
data class EquipmentAssetEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val purchasePrice: Long, // Monetary -> Long
    val usefulLifeYears: Int,
    val purchaseEpochDay: Long
)

@Entity(
    tableName = "depreciation_entry",
    foreignKeys = [
        ForeignKey(
            entity = EquipmentAssetEntity::class,
            parentColumns = ["id"],
            childColumns = ["assetId"],
            onDelete = ForeignKey.RESTRICT
        )
    ]
)
data class DepreciationEntryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val assetId: Long,
    val amount: Long, // Monetary -> Long
    val yearJalali: Int,
    val epochDay: Long
)

@Entity(tableName = "backup_log")
data class BackupLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val backupType: String,
    val filePath: String,
    val fileSizeBytes: Long,
    val status: String,
    val timestamp: Long = System.currentTimeMillis()
)
