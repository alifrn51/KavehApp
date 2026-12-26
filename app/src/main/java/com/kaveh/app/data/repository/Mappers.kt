package com.kaveh.app.data.repository

import com.kaveh.app.data.local.entity.*
import com.kaveh.app.domain.model.*

fun CustomerEntity.toDomain() = CustomerModel(
    id = id,
    name = name,
    phoneNumber = phoneNumber,
    customerType = CustomerType.valueOf(customerType),
    notes = notes,
    createdAt = createdAt
)

fun CustomerModel.toEntity() = CustomerEntity(
    id = id,
    name = name,
    phoneNumber = phoneNumber,
    customerType = customerType.name,
    notes = notes,
    createdAt = createdAt
)

fun ThirdPartyEntity.toDomain() = ThirdPartyModel(
    id = id,
    name = name,
    category = category,
    phoneNumber = phoneNumber,
    notes = notes
)

fun ThirdPartyModel.toEntity() = ThirdPartyEntity(
    id = id,
    name = name,
    category = category,
    phoneNumber = phoneNumber,
    notes = notes
)

fun UnitDefinitionEntity.toDomain() = UnitDefinitionModel(
    id = id,
    name = name,
    isSystemDefault = isSystemDefault
)

fun UnitDefinitionModel.toEntity() = UnitDefinitionEntity(
    id = id,
    name = name,
    isSystemDefault = isSystemDefault
)

fun MaterialSpecEntity.toDomain() = MaterialSpecModel(
    id = id,
    materialType = materialType,
    thicknessMm = thicknessMm,
    densityGcm3 = densityGcm3
)

fun MaterialSpecModel.toEntity() = MaterialSpecEntity(
    id = id,
    materialType = materialType,
    thicknessMm = thicknessMm,
    densityGcm3 = densityGcm3
)

fun CustomerInventoryItemEntity.toDomain() = CustomerInventoryItemModel(
    id = id,
    customerId = customerId,
    materialSpecId = materialSpecId,
    stage = InventoryStage.valueOf(stage),
    lengthMm = lengthMm,
    widthMm = widthMm,
    quantity = quantity,
    totalWeightKg = totalWeightKg,
    updatedAt = updatedAt
)

fun CustomerInventoryItemModel.toEntity() = CustomerInventoryItemEntity(
    id = id,
    customerId = customerId,
    materialSpecId = materialSpecId,
    stage = stage.name,
    lengthMm = lengthMm,
    widthMm = widthMm,
    quantity = quantity,
    totalWeightKg = totalWeightKg,
    updatedAt = updatedAt
)

fun WorkOrderEntity.toDomain() = WorkOrderModel(
    id = id,
    orderNumber = orderNumber,
    customerId = customerId,
    orderType = OrderType.valueOf(orderType),
    status = OrderStatus.valueOf(status),
    notes = notes,
    epochDay = epochDay,
    createdAt = createdAt
)

fun WorkOrderModel.toEntity() = WorkOrderEntity(
    id = id,
    orderNumber = orderNumber,
    customerId = customerId,
    orderType = orderType.name,
    status = status.name,
    notes = notes,
    epochDay = epochDay,
    createdAt = createdAt
)

fun WorkOrderLineEntity.toDomain() = WorkOrderLineModel(
    id = id,
    workOrderId = workOrderId,
    operationType = operationType,
    materialSpecId = materialSpecId,
    lengthMm = lengthMm,
    widthMm = widthMm,
    quantity = quantity,
    unitNameSnapshot = unitNameSnapshot,
    manualWageSnapshot = manualWageSnapshot,
    lineTotalWage = lineTotalWage
)

fun WorkOrderLineModel.toEntity() = WorkOrderLineEntity(
    id = id,
    workOrderId = workOrderId,
    operationType = operationType,
    materialSpecId = materialSpecId,
    lengthMm = lengthMm,
    widthMm = widthMm,
    quantity = quantity,
    unitNameSnapshot = unitNameSnapshot,
    manualWageSnapshot = manualWageSnapshot,
    lineTotalWage = lineTotalWage
)

fun DeliveryVoucherEntity.toDomain() = DeliveryVoucherModel(
    id = id,
    voucherNumber = voucherNumber,
    workOrderId = workOrderId,
    customerId = customerId,
    driverName = driverName,
    plateNumber = plateNumber,
    epochDay = epochDay,
    createdAt = createdAt
)

fun DeliveryVoucherModel.toEntity() = DeliveryVoucherEntity(
    id = id,
    voucherNumber = voucherNumber,
    workOrderId = workOrderId,
    customerId = customerId,
    driverName = driverName,
    plateNumber = plateNumber,
    epochDay = epochDay,
    createdAt = createdAt
)

fun InvoiceEntity.toDomain() = InvoiceModel(
    id = id,
    invoiceNumber = invoiceNumber,
    workOrderId = workOrderId,
    customerId = customerId,
    totalWageAmount = totalWageAmount,
    totalMaterialAmount = totalMaterialAmount,
    discountAmount = discountAmount,
    taxAmount = taxAmount,
    finalAmount = finalAmount,
    paidAmount = paidAmount,
    remainingBalance = remainingBalance,
    status = InvoiceStatus.valueOf(status),
    epochDay = epochDay,
    createdAt = createdAt
)

fun InvoiceModel.toEntity() = InvoiceEntity(
    id = id,
    invoiceNumber = invoiceNumber,
    workOrderId = workOrderId,
    customerId = customerId,
    totalWageAmount = totalWageAmount,
    totalMaterialAmount = totalMaterialAmount,
    discountAmount = discountAmount,
    taxAmount = taxAmount,
    finalAmount = finalAmount,
    paidAmount = paidAmount,
    remainingBalance = remainingBalance,
    status = status.name,
    epochDay = epochDay,
    createdAt = createdAt
)

fun PaymentEntity.toDomain() = PaymentModel(
    id = id,
    customerId = customerId,
    invoiceId = invoiceId,
    amount = amount,
    destination = PaymentDestination.valueOf(paymentDestination),
    payeeEmployeeId = payeeEmployeeId,
    payeeThirdPartyId = payeeThirdPartyId,
    paymentType = PaymentType.valueOf(paymentType),
    status = PaymentStatus.valueOf(status),
    trackingNumber = trackingNumber,
    notes = notes,
    epochDay = epochDay,
    createdAt = createdAt
)

fun PaymentModel.toEntity() = PaymentEntity(
    id = id,
    customerId = customerId,
    invoiceId = invoiceId,
    amount = amount,
    paymentDestination = destination.name,
    payeeEmployeeId = payeeEmployeeId,
    payeeThirdPartyId = payeeThirdPartyId,
    paymentType = paymentType.name,
    status = status.name,
    trackingNumber = trackingNumber,
    notes = notes,
    epochDay = epochDay,
    createdAt = createdAt
)

fun LedgerEntryEntity.toDomain() = LedgerEntryModel(
    id = id,
    customerId = customerId,
    employeeId = employeeId,
    thirdPartyId = thirdPartyId,
    entryType = LedgerType.valueOf(entryType),
    amount = amount,
    description = description,
    referenceType = referenceType,
    referenceId = referenceId,
    isReversal = isReversal,
    epochDay = epochDay,
    createdAt = createdAt
)

fun LedgerEntryModel.toEntity() = LedgerEntryEntity(
    id = id,
    customerId = customerId,
    employeeId = employeeId,
    thirdPartyId = thirdPartyId,
    entryType = entryType.name,
    amount = amount,
    description = description,
    referenceType = referenceType,
    referenceId = referenceId,
    isReversal = isReversal,
    epochDay = epochDay,
    createdAt = createdAt
)

fun EmployeeEntity.toDomain() = EmployeeModel(
    id = id,
    fullName = fullName,
    phoneNumber = phoneNumber,
    wageType = WageType.valueOf(wageType),
    baseRate = baseRate,
    isActive = isActive,
    createdAt = createdAt
)

fun EmployeeModel.toEntity() = EmployeeEntity(
    id = id,
    fullName = fullName,
    phoneNumber = phoneNumber,
    wageType = wageType.name,
    baseRate = baseRate,
    isActive = isActive,
    createdAt = createdAt
)

fun AttendanceRecordEntity.toDomain() = AttendanceRecordModel(
    id = id,
    employeeId = employeeId,
    epochDay = epochDay,
    status = AttendanceStatus.valueOf(status),
    isManualOverride = isManualOverride,
    notes = notes
)

fun AttendanceRecordModel.toEntity() = AttendanceRecordEntity(
    id = id,
    employeeId = employeeId,
    epochDay = epochDay,
    status = status.name,
    isManualOverride = isManualOverride,
    notes = notes
)

fun PayrollPeriodEntity.toDomain() = PayrollPeriodModel(
    id = id,
    yearJalali = yearJalali,
    monthJalali = monthJalali,
    startEpochDay = startEpochDay,
    endEpochDay = endEpochDay,
    isSettled = isSettled
)

fun PayrollPeriodModel.toEntity() = PayrollPeriodEntity(
    id = id,
    yearJalali = yearJalali,
    monthJalali = monthJalali,
    startEpochDay = startEpochDay,
    endEpochDay = endEpochDay,
    isSettled = isSettled
)

fun PayrollSettlementEntity.toDomain() = PayrollSettlementModel(
    id = id,
    payrollPeriodId = payrollPeriodId,
    employeeId = employeeId,
    attendedDays = attendedDays,
    paidLeaveDays = paidLeaveDays,
    unpaidLeaveDays = unpaidLeaveDays,
    grossSalary = grossSalary,
    directPaymentsDeduction = directPaymentsDeduction,
    netPayable = netPayable,
    isPaid = isPaid,
    paidAt = paidAt
)

fun PayrollSettlementModel.toEntity() = PayrollSettlementEntity(
    id = id,
    payrollPeriodId = payrollPeriodId,
    employeeId = employeeId,
    attendedDays = attendedDays,
    paidLeaveDays = paidLeaveDays,
    unpaidLeaveDays = unpaidLeaveDays,
    grossSalary = grossSalary,
    directPaymentsDeduction = directPaymentsDeduction,
    netPayable = netPayable,
    isPaid = isPaid,
    paidAt = paidAt
)

fun ExpenseEntity.toDomain() = ExpenseModel(
    id = id,
    category = ExpenseCategory.valueOf(category),
    amount = amount,
    paymentSource = PaymentDestination.valueOf(paymentSource),
    description = description,
    epochDay = epochDay,
    createdAt = createdAt
)

fun ExpenseModel.toEntity() = ExpenseEntity(
    id = id,
    category = category.name,
    amount = amount,
    paymentSource = paymentSource.name,
    description = description,
    epochDay = epochDay,
    createdAt = createdAt
)

fun EquipmentAssetEntity.toDomain() = EquipmentAssetModel(
    id = id,
    name = name,
    purchasePrice = purchasePrice,
    usefulLifeYears = usefulLifeYears,
    purchaseEpochDay = purchaseEpochDay
)

fun EquipmentAssetModel.toEntity() = EquipmentAssetEntity(
    id = id,
    name = name,
    purchasePrice = purchasePrice,
    usefulLifeYears = usefulLifeYears,
    purchaseEpochDay = purchaseEpochDay
)

fun DepreciationEntryEntity.toDomain() = DepreciationEntryModel(
    id = id,
    assetId = assetId,
    amount = amount,
    yearJalali = yearJalali,
    epochDay = epochDay
)

fun DepreciationEntryModel.toEntity() = DepreciationEntryEntity(
    id = id,
    assetId = assetId,
    amount = amount,
    yearJalali = yearJalali,
    epochDay = epochDay
)

fun BackupLogEntity.toDomain() = BackupLogModel(
    id = id,
    backupType = backupType,
    filePath = filePath,
    fileSizeBytes = fileSizeBytes,
    status = status,
    timestamp = timestamp
)

fun BackupLogModel.toEntity() = BackupLogEntity(
    id = id,
    backupType = backupType,
    filePath = filePath,
    fileSizeBytes = fileSizeBytes,
    status = status,
    timestamp = timestamp
)
