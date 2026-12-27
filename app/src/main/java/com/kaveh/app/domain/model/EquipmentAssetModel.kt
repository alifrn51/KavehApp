package com.kaveh.app.domain.model

data class EquipmentAssetModel(
    val id: Long = 0,
    val name: String,
    val purchasePrice: Long,
    val usefulLifeYears: Int,
    val purchaseEpochDay: Long
)
