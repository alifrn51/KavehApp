package com.kaveh.app.data.local

import androidx.room.TypeConverter
import com.kaveh.app.domain.model.*

class TypeConverters {

    @TypeConverter
    fun fromCustomerType(value: CustomerType): String = value.name

    @TypeConverter
    fun toCustomerType(value: String): CustomerType = CustomerType.valueOf(value)

    @TypeConverter
    fun fromInventoryStage(value: InventoryStage): String = value.name

    @TypeConverter
    fun toInventoryStage(value: String): InventoryStage = InventoryStage.valueOf(value)

    @TypeConverter
    fun fromOrderType(value: OrderType): String = value.name

    @TypeConverter
    fun toOrderType(value: String): OrderType = OrderType.valueOf(value)

    @TypeConverter
    fun fromOrderStatus(value: OrderStatus): String = value.name

    @TypeConverter
    fun toOrderStatus(value: String): OrderStatus = OrderStatus.valueOf(value)

    @TypeConverter
    fun fromPaymentDestination(value: PaymentDestination): String = value.name

    @TypeConverter
    fun toPaymentDestination(value: String): PaymentDestination = PaymentDestination.valueOf(value)

    @TypeConverter
    fun fromPaymentType(value: PaymentType): String = value.name

    @TypeConverter
    fun toPaymentType(value: String): PaymentType = PaymentType.valueOf(value)

    @TypeConverter
    fun fromPaymentStatus(value: PaymentStatus): String = value.name

    @TypeConverter
    fun toPaymentStatus(value: String): PaymentStatus = PaymentStatus.valueOf(value)

    @TypeConverter
    fun fromInvoiceStatus(value: InvoiceStatus): String = value.name

    @TypeConverter
    fun toInvoiceStatus(value: String): InvoiceStatus = InvoiceStatus.valueOf(value)

    @TypeConverter
    fun fromWageType(value: WageType): String = value.name

    @TypeConverter
    fun toWageType(value: String): WageType = WageType.valueOf(value)

    @TypeConverter
    fun fromAttendanceStatus(value: AttendanceStatus): String = value.name

    @TypeConverter
    fun toAttendanceStatus(value: String): AttendanceStatus = AttendanceStatus.valueOf(value)

    @TypeConverter
    fun fromExpenseCategory(value: ExpenseCategory): String = value.name

    @TypeConverter
    fun toExpenseCategory(value: String): ExpenseCategory = ExpenseCategory.valueOf(value)

    @TypeConverter
    fun fromLedgerType(value: LedgerType): String = value.name

    @TypeConverter
    fun toLedgerType(value: String): LedgerType = LedgerType.valueOf(value)
}
