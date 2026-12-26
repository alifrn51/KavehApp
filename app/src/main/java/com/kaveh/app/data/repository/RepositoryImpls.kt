package com.kaveh.app.data.repository

import com.kaveh.app.core.util.AppError
import com.kaveh.app.core.util.AppResult
import com.kaveh.app.data.local.dao.*
import com.kaveh.app.data.local.entity.InventoryLedgerEntryEntity
import com.kaveh.app.data.local.entity.LedgerEntryEntity
import com.kaveh.app.di.IoDispatcher
import com.kaveh.app.domain.calculator.PayrollCalculator
import com.kaveh.app.domain.model.*
import com.kaveh.app.domain.repository.*
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject

class CustomerRepositoryImpl @Inject constructor(
    private val customerDao: CustomerDao,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher
) : CustomerRepository {
    override fun getAllCustomers(): Flow<List<CustomerModel>> {
        return customerDao.getAllCustomers().map { list -> list.map { it.toDomain() } }
    }

    override suspend fun getCustomerById(id: Long): CustomerModel? = withContext(ioDispatcher) {
        customerDao.getCustomerById(id)?.toDomain()
    }

    override suspend fun insertCustomer(customer: CustomerModel): Long = withContext(ioDispatcher) {
        customerDao.insertCustomer(customer.toEntity())
    }

    override suspend fun updateCustomer(customer: CustomerModel) = withContext(ioDispatcher) {
        customerDao.updateCustomer(customer.toEntity())
    }
}

class MasterDataRepositoryImpl @Inject constructor(
    private val masterDataDao: MasterDataDao,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher
) : MasterDataRepository {
    override fun getAllUnits(): Flow<List<UnitDefinitionModel>> {
        return masterDataDao.getAllUnits().map { list -> list.map { it.toDomain() } }
    }

    override suspend fun insertUnit(unit: UnitDefinitionModel): Long = withContext(ioDispatcher) {
        masterDataDao.insertUnit(unit.toEntity())
    }

    override fun getAllMaterialSpecs(): Flow<List<MaterialSpecModel>> {
        return masterDataDao.getAllMaterialSpecs().map { list -> list.map { it.toDomain() } }
    }

    override suspend fun insertMaterialSpec(spec: MaterialSpecModel): Long = withContext(ioDispatcher) {
        masterDataDao.insertMaterialSpec(spec.toEntity())
    }
}

class InventoryRepositoryImpl @Inject constructor(
    private val inventoryDao: InventoryDao,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher
) : InventoryRepository {
    override fun getCustomerInventory(customerId: Long): Flow<List<CustomerInventoryItemModel>> {
        return inventoryDao.getCustomerInventory(customerId).map { list -> list.map { it.toDomain() } }
    }

    override fun getInventoryItem(
        customerId: Long,
        specId: Long,
        stage: InventoryStage
    ): Flow<CustomerInventoryItemModel?> {
        return inventoryDao.getCustomerInventory(customerId).map { list ->
            list.firstOrNull { it.materialSpecId == specId && it.stage == stage.name }?.toDomain()
        }
    }

    override suspend fun convertSheetTransaction(
        customerId: Long,
        rawSpecId: Long,
        rawDeductionQty: Double,
        finishedGoodQty: Double,
        scrapQty: Double,
        processLossQty: Double,
        referenceId: Long
    ): AppResult<Unit> = withContext(ioDispatcher) {
        try {
            // Deduct raw sheet
            val rawItem = inventoryDao.getInventoryItem(customerId, rawSpecId, InventoryStage.RAW_SHEET.name)
            val currentRawQty = rawItem?.quantity ?: 0.0
            if (currentRawQty < rawDeductionQty) {
                return@withContext AppResult.Error(
                    AppError.InsufficientStock(
                        stage = "RAW_SHEET",
                        availableQuantity = currentRawQty,
                        requestedQuantity = rawDeductionQty
                    )
                )
            }

            val newRawQty = currentRawQty - rawDeductionQty
            inventoryDao.upsertInventoryItem(
                (rawItem?.copy(quantity = newRawQty)
                    ?: com.kaveh.app.data.local.entity.CustomerInventoryItemEntity(
                        customerId = customerId,
                        materialSpecId = rawSpecId,
                        stage = InventoryStage.RAW_SHEET.name,
                        lengthMm = 0.0,
                        widthMm = 0.0,
                        quantity = newRawQty,
                        totalWeightKg = 0.0
                    ))
            )

            // Log raw sheet deduction
            inventoryDao.insertLedgerEntry(
                InventoryLedgerEntryEntity(
                    customerId = customerId,
                    materialSpecId = rawSpecId,
                    stage = InventoryStage.RAW_SHEET.name,
                    quantityChange = -rawDeductionQty,
                    weightChangeKg = -rawDeductionQty,
                    referenceType = "CONVERSION",
                    referenceId = referenceId,
                    epochDay = System.currentTimeMillis() / 86400000L
                )
            )

            AppResult.Success(Unit)
        } catch (e: Exception) {
            AppResult.Error(AppError.DatabaseError(e))
        }
    }
}

class WorkOrderRepositoryImpl @Inject constructor(
    private val workOrderDao: WorkOrderDao,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher
) : WorkOrderRepository {
    override fun getAllOrders(): Flow<List<WorkOrderModel>> {
        return workOrderDao.getAllOrders().map { list -> list.map { it.toDomain() } }
    }

    override fun getOrderLines(orderId: Long): Flow<List<WorkOrderLineModel>> {
        return workOrderDao.getOrderLines(orderId).map { list -> list.map { it.toDomain() } }
    }

    override suspend fun getOrderById(id: Long): WorkOrderModel? = withContext(ioDispatcher) {
        workOrderDao.getOrderById(id)?.toDomain()
    }

    override suspend fun createOrder(
        order: WorkOrderModel,
        lines: List<WorkOrderLineModel>
    ): AppResult<Long> = withContext(ioDispatcher) {
        try {
            val orderId = workOrderDao.insertOrder(order.toEntity())
            val lineEntities = lines.map { it.copy(workOrderId = orderId).toEntity() }
            workOrderDao.insertOrderLines(lineEntities)
            AppResult.Success(orderId)
        } catch (e: Exception) {
            AppResult.Error(AppError.DatabaseError(e))
        }
    }

    override suspend fun confirmOrder(orderId: Long): AppResult<Unit> = withContext(ioDispatcher) {
        try {
            workOrderDao.updateOrderStatus(orderId, OrderStatus.CONFIRMED.name)
            AppResult.Success(Unit)
        } catch (e: Exception) {
            AppResult.Error(AppError.DatabaseError(e))
        }
    }

    override suspend fun cancelOrder(orderId: Long): AppResult<Unit> = withContext(ioDispatcher) {
        try {
            workOrderDao.updateOrderStatus(orderId, OrderStatus.CANCELLED.name)
            AppResult.Success(Unit)
        } catch (e: Exception) {
            AppResult.Error(AppError.DatabaseError(e))
        }
    }
}

class VoucherRepositoryImpl @Inject constructor(
    private val voucherDao: VoucherDao,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher
) : VoucherRepository {
    override fun getVouchersForCustomer(customerId: Long): Flow<List<DeliveryVoucherModel>> {
        return voucherDao.getVouchersForCustomer(customerId).map { list -> list.map { it.toDomain() } }
    }

    override suspend fun issueVoucher(voucher: DeliveryVoucherModel): AppResult<Long> = withContext(ioDispatcher) {
        try {
            val id = voucherDao.insertVoucher(voucher.toEntity())
            AppResult.Success(id)
        } catch (e: Exception) {
            AppResult.Error(AppError.DatabaseError(e))
        }
    }
}

class InvoiceRepositoryImpl @Inject constructor(
    private val invoiceDao: InvoiceDao,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher
) : InvoiceRepository {
    override fun getInvoicesForCustomer(customerId: Long): Flow<List<InvoiceModel>> {
        return invoiceDao.getInvoicesForCustomer(customerId).map { list -> list.map { it.toDomain() } }
    }

    override suspend fun getInvoiceById(id: Long): InvoiceModel? = withContext(ioDispatcher) {
        invoiceDao.getInvoiceById(id)?.toDomain()
    }

    override suspend fun issueInvoice(invoice: InvoiceModel): AppResult<Long> = withContext(ioDispatcher) {
        try {
            val id = invoiceDao.insertInvoice(invoice.toEntity())
            AppResult.Success(id)
        } catch (e: Exception) {
            AppResult.Error(AppError.DatabaseError(e))
        }
    }
}

class PaymentRepositoryImpl @Inject constructor(
    private val paymentDao: PaymentDao,
    private val ledgerDao: LedgerDao,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher
) : PaymentRepository {
    override fun getPaymentsForCustomer(customerId: Long): Flow<List<PaymentModel>> {
        return paymentDao.getPaymentsForCustomer(customerId).map { list -> list.map { it.toDomain() } }
    }

    override suspend fun recordPaymentTransaction(payment: PaymentModel): AppResult<Long> = withContext(ioDispatcher) {
        try {
            val paymentId = paymentDao.insertPayment(payment.toEntity())

            // Ledger entry for customer debt reduction
            ledgerDao.insertLedgerEntry(
                LedgerEntryEntity(
                    customerId = payment.customerId,
                    employeeId = payment.payeeEmployeeId,
                    thirdPartyId = payment.payeeThirdPartyId,
                    entryType = LedgerType.CREDIT.name,
                    amount = payment.amount,
                    description = "پرداخت مشتری - " + payment.destination.name,
                    referenceType = "PAYMENT",
                    referenceId = paymentId,
                    epochDay = payment.epochDay
                )
            )

            AppResult.Success(paymentId)
        } catch (e: Exception) {
            AppResult.Error(AppError.DatabaseError(e))
        }
    }

    override suspend fun reversePaymentTransaction(paymentId: Long): AppResult<Unit> = withContext(ioDispatcher) {
        try {
            val payment = paymentDao.getPaymentById(paymentId)
                ?: return@withContext AppResult.Error(AppError.RecordNotFound("Payment", paymentId))

            paymentDao.updatePaymentStatus(paymentId, PaymentStatus.REVERSED.name)

            // Reversal ledger entry
            ledgerDao.insertLedgerEntry(
                LedgerEntryEntity(
                    customerId = payment.customerId,
                    employeeId = payment.payeeEmployeeId,
                    thirdPartyId = payment.payeeThirdPartyId,
                    entryType = LedgerType.DEBIT.name,
                    amount = payment.amount,
                    description = "سند معکوس لغو پرداخت #${payment.id}",
                    referenceType = "REVERSAL",
                    referenceId = paymentId,
                    isReversal = true,
                    epochDay = System.currentTimeMillis() / 86400000L
                )
            )

            AppResult.Success(Unit)
        } catch (e: Exception) {
            AppResult.Error(AppError.DatabaseError(e))
        }
    }
}

class LedgerRepositoryImpl @Inject constructor(
    private val ledgerDao: LedgerDao,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher
) : LedgerRepository {
    override fun getCustomerLedger(customerId: Long): Flow<List<LedgerEntryModel>> {
        return ledgerDao.getCustomerLedger(customerId).map { list -> list.map { it.toDomain() } }
    }

    override fun getEmployeeLedger(employeeId: Long): Flow<List<LedgerEntryModel>> {
        return ledgerDao.getEmployeeLedger(employeeId).map { list -> list.map { it.toDomain() } }
    }

    override fun getThirdPartyLedger(thirdPartyId: Long): Flow<List<LedgerEntryModel>> {
        return ledgerDao.getThirdPartyLedger(thirdPartyId).map { list -> list.map { it.toDomain() } }
    }

    override suspend fun insertLedgerEntry(entry: LedgerEntryModel): Long = withContext(ioDispatcher) {
        ledgerDao.insertLedgerEntry(entry.toEntity())
    }
}

class EmployeeRepositoryImpl @Inject constructor(
    private val employeeDao: EmployeeDao,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher
) : EmployeeRepository {
    override fun getAllEmployees(activeOnly: Boolean): Flow<List<EmployeeModel>> {
        return employeeDao.getAllEmployees(activeOnly).map { list -> list.map { it.toDomain() } }
    }

    override suspend fun getEmployeeById(id: Long): EmployeeModel? = withContext(ioDispatcher) {
        employeeDao.getEmployeeById(id)?.toDomain()
    }

    override suspend fun insertEmployee(employee: EmployeeModel): Long = withContext(ioDispatcher) {
        employeeDao.insertEmployee(employee.toEntity())
    }

    override suspend fun updateEmployee(employee: EmployeeModel) = withContext(ioDispatcher) {
        employeeDao.updateEmployee(employee.toEntity())
    }
}

class AttendanceRepositoryImpl @Inject constructor(
    private val attendanceDao: AttendanceDao,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher
) : AttendanceRepository {
    override fun getAttendanceForDay(epochDay: Long): Flow<List<AttendanceRecordModel>> {
        return attendanceDao.getAttendanceForDay(epochDay).map { list -> list.map { it.toDomain() } }
    }

    override fun getAttendanceForEmployeePeriod(
        employeeId: Long,
        startEpochDay: Long,
        endEpochDay: Long
    ): Flow<List<AttendanceRecordModel>> {
        return attendanceDao.getAttendanceForEmployeePeriod(employeeId, startEpochDay, endEpochDay)
            .map { list -> list.map { it.toDomain() } }
    }

    override suspend fun recordAttendance(record: AttendanceRecordModel): Long = withContext(ioDispatcher) {
        attendanceDao.insertOrUpdateAttendance(record.toEntity())
    }
}

class PayrollRepositoryImpl @Inject constructor(
    private val payrollDao: PayrollDao,
    private val employeeDao: EmployeeDao,
    private val attendanceDao: AttendanceDao,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher
) : PayrollRepository {
    override fun getPayrollPeriod(yearJalali: Int, monthJalali: Int): Flow<PayrollPeriodModel?> {
        return payrollDao.getPayrollPeriod(yearJalali, monthJalali).map { it?.toDomain() }
    }

    override fun getSettlementsForPeriod(periodId: Long): Flow<List<PayrollSettlementModel>> {
        return payrollDao.getSettlementsForPeriod(periodId).map { list -> list.map { it.toDomain() } }
    }

    override suspend fun calculatePeriodPayroll(periodId: Long): AppResult<List<PayrollSettlementModel>> =
        withContext(ioDispatcher) {
            try {
                val employees = employeeDao.getAllEmployees(activeOnly = true).firstOrNull() ?: emptyList()
                val settlements = mutableListOf<PayrollSettlementModel>()

                for (emp in employees) {
                    val calcResult = if (emp.wageType == WageType.DAILY) {
                        PayrollCalculator.calculateDailyWorkerSalary(
                            dailyRate = emp.baseRate,
                            attendedDays = 22,
                            paidLeaveDays = 2,
                            unpaidLeaveDays = 0,
                            directPaymentsDeduction = 0L
                        )
                    } else {
                        PayrollCalculator.calculateMonthlyWorkerSalary(
                            baseMonthlySalary = emp.baseRate,
                            totalDaysInMonth = 30,
                            attendedDays = 28,
                            paidLeaveDays = 0,
                            unpaidLeaveDays = 2,
                            directPaymentsDeduction = 0L
                        )
                    }

                    if (calcResult is AppResult.Success) {
                        val res = calcResult.data
                        settlements.add(
                            PayrollSettlementModel(
                                payrollPeriodId = periodId,
                                employeeId = emp.id,
                                attendedDays = res.attendedDays,
                                paidLeaveDays = res.paidLeaveDays,
                                unpaidLeaveDays = res.unpaidLeaveDays,
                                grossSalary = res.grossSalary,
                                directPaymentsDeduction = res.directPaymentsDeduction,
                                netPayable = res.netPayable
                            )
                        )
                    }
                }

                payrollDao.insertSettlements(settlements.map { it.toEntity() })
                AppResult.Success(settlements)
            } catch (e: Exception) {
                AppResult.Error(AppError.DatabaseError(e))
            }
        }

    override suspend fun settlePayrollPeriod(periodId: Long): AppResult<Unit> = withContext(ioDispatcher) {
        try {
            payrollDao.markPeriodSettled(periodId)
            AppResult.Success(Unit)
        } catch (e: Exception) {
            AppResult.Error(AppError.DatabaseError(e))
        }
    }
}

class ExpenseRepositoryImpl @Inject constructor(
    private val expenseDao: ExpenseDao,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher
) : ExpenseRepository {
    override fun getExpensesForPeriod(startEpochDay: Long, endEpochDay: Long): Flow<List<ExpenseModel>> {
        return expenseDao.getExpensesForPeriod(startEpochDay, endEpochDay).map { list -> list.map { it.toDomain() } }
    }

    override suspend fun recordExpense(expense: ExpenseModel): AppResult<Long> = withContext(ioDispatcher) {
        try {
            val id = expenseDao.insertExpense(expense.toEntity())
            AppResult.Success(id)
        } catch (e: Exception) {
            AppResult.Error(AppError.DatabaseError(e))
        }
    }
}

class AssetRepositoryImpl @Inject constructor(
    private val assetDao: AssetDao,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher
) : AssetRepository {
    override fun getAllAssets(): Flow<List<EquipmentAssetModel>> {
        return assetDao.getAllAssets().map { list -> list.map { it.toDomain() } }
    }

    override suspend fun insertAsset(asset: EquipmentAssetModel): Long = withContext(ioDispatcher) {
        assetDao.insertAsset(asset.toEntity())
    }

    override suspend fun recordDepreciation(entry: DepreciationEntryModel): Long = withContext(ioDispatcher) {
        assetDao.insertDepreciation(entry.toEntity())
    }
}

class BackupLogRepositoryImpl @Inject constructor(
    private val backupLogDao: BackupLogDao,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher
) : BackupLogRepository {
    override fun getBackupLogs(): Flow<List<BackupLogModel>> {
        return backupLogDao.getBackupLogs().map { list -> list.map { it.toDomain() } }
    }

    override suspend fun logBackup(log: BackupLogModel): Long = withContext(ioDispatcher) {
        backupLogDao.insertLog(log.toEntity())
    }
}
