package com.kaveh.app.presentation.feature.dashboard

import androidx.compose.runtime.Immutable

/**
 * Immutable domain/UI model representing a recent workshop activity item in the dashboard feed.
 */
@Immutable
data class WorkshopActivityItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val statusText: String?,
    val amountText: String?,
    val isPositiveAmount: Boolean = true
)
