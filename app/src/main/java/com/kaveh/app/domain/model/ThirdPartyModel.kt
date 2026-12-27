package com.kaveh.app.domain.model

data class ThirdPartyModel(
    val id: Long = 0,
    val name: String,
    val category: String,
    val phoneNumber: String? = null,
    val notes: String? = null
)
