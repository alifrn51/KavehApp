package com.kaveh.app.presentation.feature.dashboard

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

/**
 * Route boundary composable for Dashboard destination.
 * Collects ViewModel UI state and handles navigation callbacks.
 */
@Composable
fun DashboardRoute(
    modifier: Modifier = Modifier,
    onNavigateToOrders: () -> Unit = {},
    onNavigateToSettings: () -> Unit = {},
    viewModel: DashboardViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    DashboardScreen(
        uiState = uiState,
        modifier = modifier,
        onUrgentOrderClick = onNavigateToOrders,
        onStockOrderClick = onNavigateToOrders,
        onBackupClick = onNavigateToSettings
    )
}
