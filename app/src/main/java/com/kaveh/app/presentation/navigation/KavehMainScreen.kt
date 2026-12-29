package com.kaveh.app.presentation.navigation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.kaveh.app.R
import com.kaveh.app.presentation.designsystem.components.KavehTopBar
import com.kaveh.app.presentation.feature.dashboard.DashboardRoute
import com.kaveh.app.presentation.feature.finance.FinanceScreen
import com.kaveh.app.presentation.feature.inventory.InventoryScreen
import com.kaveh.app.presentation.feature.orders.OrdersScreen
import com.kaveh.app.presentation.feature.settings.SettingsScreen
import com.kaveh.app.presentation.feature.workers.WorkersScreen

@Composable
fun KavehMainScreen(
    navController: NavHostController = rememberNavController()
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: KavehDestination.Dashboard.route

    val currentDestination = when (currentRoute) {
        KavehDestination.Dashboard.route -> KavehDestination.Dashboard
        KavehDestination.Orders.route -> KavehDestination.Orders
        KavehDestination.Inventory.route -> KavehDestination.Inventory
        KavehDestination.Finance.route -> KavehDestination.Finance
        KavehDestination.Workers.route -> KavehDestination.Workers
        KavehDestination.Settings.route -> KavehDestination.Settings
        else -> KavehDestination.Dashboard
    }

    val isTopLevelDestination = currentDestination != KavehDestination.Settings

    Scaffold(
        topBar = {
            KavehTopBar(
                title = stringResource(id = currentDestination.titleRes),
                canNavigateBack = !isTopLevelDestination,
                onNavigateBack = { navController.popBackStack() },
                onOpenSettings = if (isTopLevelDestination) {
                    { navController.navigate(KavehDestination.Settings.route) }
                } else null
            )
        },
        bottomBar = {
            if (isTopLevelDestination) {
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surfaceContainer
                ) {
                    KavehDestination.bottomTabs.forEach { tab ->
                        val selected = currentRoute == tab.route
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                if (currentRoute != tab.route) {
                                    navController.navigate(tab.route) {
                                        popUpTo(navController.graph.findStartDestination().id) {
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            },
                            icon = {
                                Icon(
                                    imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                    contentDescription = stringResource(id = tab.titleRes)
                                )
                            },
                            label = {
                                Text(text = stringResource(id = tab.titleRes))
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                selectedTextColor = MaterialTheme.colorScheme.primary,
                                indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                                unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )
                    }
                }
            }
        },
        floatingActionButton = {
            // Split FAB strictly displayed inside Orders tab only (placeholder UI without business logic)
            AnimatedVisibility(
                visible = currentRoute == KavehDestination.Orders.route,
                enter = fadeIn(),
                exit = fadeOut()
            ) {
                ExtendedFloatingActionButton(
                    onClick = { /* Split FAB UI Placeholder */ },
                    icon = {
                        Icon(
                            imageVector = Icons.Rounded.Add,
                            contentDescription = null
                        )
                    },
                    text = {
                        Text(text = stringResource(id = R.string.split_fab_desc))
                    },
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = KavehDestination.Dashboard.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(KavehDestination.Dashboard.route) {
                DashboardRoute(
                    onNavigateToOrders = {
                        navController.navigate(KavehDestination.Orders.route)
                    },
                    onNavigateToSettings = {
                        navController.navigate(KavehDestination.Settings.route)
                    }
                )
            }
            composable(KavehDestination.Orders.route) {
                OrdersScreen()
            }
            composable(KavehDestination.Inventory.route) {
                InventoryScreen()
            }
            composable(KavehDestination.Finance.route) {
                FinanceScreen()
            }
            composable(KavehDestination.Workers.route) {
                WorkersScreen()
            }
            composable(KavehDestination.Settings.route) {
                SettingsScreen()
            }
        }
    }
}
