package com.kaveh.app.domain.model

data class PayrollPeriodModel(
    val id: Long = 0,
    val yearJalali: Int,
    val monthJalali: Int,
    val startEpochDay: Long,
    val endEpochDay: Long,
    val isSettled: Boolean = false
)
