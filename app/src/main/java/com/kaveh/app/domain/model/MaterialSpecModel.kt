package com.kaveh.app.domain.model

data class MaterialSpecModel(
    val id: Long = 0,
    val materialType: String,
    val thicknessMm: Double,
    val densityGcm3: Double = 7.85 // Default steel density g/cm3
)
