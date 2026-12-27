package com.kaveh.app.domain.model

data class DepreciationEntryModel(
    val id: Long = 0,
    val assetId: Long,
    val amount: Long,
    val yearJalali: Int,
    val epochDay: Long
)
