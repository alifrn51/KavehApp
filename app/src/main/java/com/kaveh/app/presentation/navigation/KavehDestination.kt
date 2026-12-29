package com.kaveh.app.presentation.navigation

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ReceiptLong
import androidx.compose.material.icons.automirrored.rounded.ReceiptLong
import androidx.compose.material.icons.outlined.AccountBalance
import androidx.compose.material.icons.outlined.Badge
import androidx.compose.material.icons.outlined.Dashboard
import androidx.compose.material.icons.outlined.Inventory2
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.rounded.AccountBalance
import androidx.compose.material.icons.rounded.Badge
import androidx.compose.material.icons.rounded.Dashboard
import androidx.compose.material.icons.rounded.Inventory2
import androidx.compose.material.icons.rounded.Settings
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
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
) {
    data object Dashboard : KavehDestination(
        route = "dashboard",
        titleRes = R.string.nav_dashboard,
        selectedIcon = Icons.Rounded.Dashboard,
        unselectedIcon = Icons.Outlined.Dashboard
    )

    data object Orders : KavehDestination(
        route = "orders",
        titleRes = R.string.nav_orders,
        selectedIcon = Icons.AutoMirrored.Rounded.ReceiptLong,
        unselectedIcon = Icons.AutoMirrored.Outlined.ReceiptLong
    )

    data object Inventory : KavehDestination(
        route = "inventory",
        titleRes = R.string.nav_inventory,
        selectedIcon = Icons.Rounded.Inventory2,
        unselectedIcon = Icons.Outlined.Inventory2
    )

    data object Finance : KavehDestination(
        route = "finance",
        titleRes = R.string.nav_finance,
        selectedIcon = Icons.Rounded.AccountBalance,
        unselectedIcon = Icons.Outlined.AccountBalance
    )

    data object Workers : KavehDestination(
        route = "workers",
        titleRes = R.string.nav_workers,
        selectedIcon = Icons.Rounded.Badge,
        unselectedIcon = Icons.Outlined.Badge
    )

    data object Settings : KavehDestination(
        route = "settings",
        titleRes = R.string.settings_title,
        selectedIcon = Icons.Rounded.Settings,
        unselectedIcon = Icons.Outlined.Settings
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
