package com.kaveh.app.presentation.navigation

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector
import com.kaveh.app.R

/**
 * Navigation destinations for Kaveh Application.
 * The 5 main bottom tabs are ordered from Start to End (Right to Left in RTL layout):
 * 1. Dashboard (داشبورد)
 * 2. Orders (سفارش‌ها)
 * 3. Inventory (مشتریان و انبار)
 * 4. Finance (مالی)
 * 5. Workers (کارگران)
 */
sealed class KavehDestination(
    val route: String,
    @StringRes val titleRes: Int,
    val icon: ImageVector,
) {
    data object Dashboard : KavehDestination(
        route = "dashboard",
        titleRes = R.string.nav_dashboard,
        icon = Icons.Default.Dashboard
    )

    data object Orders : KavehDestination(
        route = "orders",
        titleRes = R.string.nav_orders,
        icon = Icons.Default.ReceiptLong
    )

    data object Inventory : KavehDestination(
        route = "inventory",
        titleRes = R.string.nav_inventory,
        icon = Icons.Default.Inventory2
    )

    data object Finance : KavehDestination(
        route = "finance",
        titleRes = R.string.nav_finance,
        icon = Icons.Default.AccountBalance
    )

    data object Workers : KavehDestination(
        route = "workers",
        titleRes = R.string.nav_workers,
        icon = Icons.Default.Badge
    )

    data object Settings : KavehDestination(
        route = "settings",
        titleRes = R.string.settings_title,
        icon = Icons.Default.Settings
    )

    companion object {
        val bottomTabs: List<KavehDestination>
            get() = listOf(
                Dashboard,
                Orders,
                Inventory,
                Finance,
                Workers
            )
    }
}
