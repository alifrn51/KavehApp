package com.kaveh.app.domain.model

data class UnitDefinitionModel(
    val id: Long = 0,
    val name: String,
    val isSystemDefault: Boolean = false
)
