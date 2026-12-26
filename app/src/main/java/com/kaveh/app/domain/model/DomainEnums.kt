package com.kaveh.app.domain.model

enum class CustomerType {
    REGULAR,
    WHOLESALE
}

enum class InventoryStage {
    RAW_SHEET,
    FINISHED_GOOD,
    REUSABLE_SCRAP,
    PROCESS_LOSS
}

enum class OrderType {
    INVENTORY,
    WALK_IN_INSTANT
}

enum class OrderStatus {
    DRAFT,
    CONFIRMED,
    DELIVERED,
    CANCELLED
}

enum class PaymentDestination {
    WORKSHOP_CASH,
    WORKSHOP_BANK,
    EMPLOYEE,
    THIRD_PARTY
}

enum class PaymentType {
    DIRECT,
    OFFSET_3WAY
}

enum class PaymentStatus {
    COMPLETED,
    REVERSED
}

enum class InvoiceStatus {
    ISSUED,
    PAID,
    PARTIALLY_PAID,
    CANCELLED
}

enum class WageType {
    DAILY,
    MONTHLY
}

enum class AttendanceStatus {
    PRESENT,
    ABSENT,
    LEAVE_PAID,
    LEAVE_UNPAID,
    HOLIDAY
}

enum class ExpenseCategory {
    RENT,
    UTILITIES,
    MAINTENANCE,
    CONSUMABLES,
    TAX,
    OTHER
}

enum class LedgerType {
    DEBIT,
    CREDIT
}
