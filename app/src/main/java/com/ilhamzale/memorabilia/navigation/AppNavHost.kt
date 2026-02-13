package com.ilhamzale.memorabilia.navigation

import androidx.compose.foundation.layout.padding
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
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.ilhamzale.memorabilia.ui.addEditItem.AddEditItemScreen
import com.ilhamzale.memorabilia.ui.editProfile.EditProfileScreen
import com.ilhamzale.memorabilia.ui.home.HomeScreen
import com.ilhamzale.memorabilia.ui.itemDetail.ItemDetailScreen
import com.ilhamzale.memorabilia.ui.items.ItemsScreen
import com.ilhamzale.memorabilia.ui.login.LoginScreen
import com.ilhamzale.memorabilia.ui.profile.ProfileScreen
import com.ilhamzale.memorabilia.ui.register.RegisterScreen
import com.ilhamzale.memorabilia.ui.splash.SplashScreen

@Composable
fun AppNavHost(
    navController: NavHostController = rememberNavController()
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    
    val currentRoute = currentDestination?.route
    
    // Daftar route yang tidak menampilkan bottom bar
    val hideBottomBarRoutes = listOf(
        AppDestination.Splash.route,
        AppDestination.Login.route,
        AppDestination.Register.route,
        AppDestination.AddEditItem.route,
        AppDestination.ItemDetail.route,
        AppDestination.EditProfile.route
    )
    
    val showBottomBar = currentRoute != null && 
        hideBottomBarRoutes.none { currentRoute.startsWith(it.substringBefore("?").substringBefore("{")) }
    
    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surface
                ) {
                    AppDestination.bottomNavItems.forEach { destination ->
                        val selected = currentDestination.hierarchy.any {
                            it.route == destination.route
                        }

                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                navController.navigate(destination.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = {
                                Icon(
                                    imageVector = if (selected) {
                                        destination.selectedIcon!!
                                    } else {
                                        destination.unselectedIcon!!
                                    },
                                    contentDescription = destination.title
                                )
                            },
                            label = {
                                Text(destination.title)
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = MaterialTheme.colorScheme.primary,
                                selectedTextColor = MaterialTheme.colorScheme.primary,
                                unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                indicatorColor = MaterialTheme.colorScheme.primaryContainer
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = AppDestination.Splash.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            // Auth Screens
            composable(AppDestination.Splash.route) {
                SplashScreen(
                    onNavigateToLogin = {
                        navController.navigate(AppDestination.Login.route) {
                            popUpTo(AppDestination.Splash.route) { inclusive = true }
                        }
                    },
                    onNavigateToHome = {
                        navController.navigate(AppDestination.Home.route) {
                            popUpTo(AppDestination.Splash.route) { inclusive = true }
                        }
                    }
                )
            }
            
            composable(AppDestination.Login.route) {
                LoginScreen(
                    onLoginSuccess = {
                        navController.navigate(AppDestination.Home.route) {
                            popUpTo(AppDestination.Login.route) { inclusive = true }
                        }
                    },
                    onNavigateToRegister = {
                        navController.navigate(AppDestination.Register.route)
                    }
                )
            }
            
            composable(AppDestination.Register.route) {
                RegisterScreen(
                    onRegisterSuccess = {
                        navController.navigate(AppDestination.Home.route) {
                            popUpTo(AppDestination.Login.route) { inclusive = true }
                        }
                    },
                    onNavigateBack = {
                        navController.popBackStack()
                    }
                )
            }
            
            // Main Screens
            composable(AppDestination.Home.route) {
                HomeScreen()
            }
            
            composable(AppDestination.Inventory.route) {
                ItemsScreen(
                    onAddItem = {
                        navController.navigate(AppDestination.AddEditItem.createRoute()) {
                            launchSingleTop = true
                        }
                    },
                    onItemClick = { itemId ->
                        navController.navigate(AppDestination.ItemDetail.createRoute(itemId)) {
                            launchSingleTop = true
                        }
                    }
                )
            }
            
            composable(AppDestination.Profile.route) {
                ProfileScreen(
                    onLogout = {
                        navController.navigate(AppDestination.Login.route) {
                            popUpTo(0) { inclusive = true }
                        }
                    },
                    onEditProfile = {
                        navController.navigate(AppDestination.EditProfile.route) {
                            launchSingleTop = true
                        }
                    }
                )
            }
            
            composable(AppDestination.EditProfile.route) {
                EditProfileScreen(
                    onBackClick = { navController.popBackStack() },
                    onSaveSuccess = { navController.popBackStack() }
                )
            }
            
            // Detail Screens
            composable(
                route = AppDestination.AddEditItem.route,
                arguments = listOf(
                    navArgument(AppDestination.AddEditItem.ITEM_ID_ARG) {
                        type = NavType.StringType
                    }
                )
            ) { backStackEntry ->
                val itemIdArg = backStackEntry.arguments?.getString(AppDestination.AddEditItem.ITEM_ID_ARG)
                val itemId = if (itemIdArg == "new") null else itemIdArg
                AddEditItemScreen(
                    onBack = { navController.popBackStack() },
                    onSaveSuccess = { 
                        // If editing from ItemDetail, pop back to Inventory
                        if (itemId != null) {
                            navController.popBackStack(AppDestination.Inventory.route, inclusive = false)
                        } else {
                            navController.popBackStack()
                        }
                    },
                    itemId = itemId
                )
            }
            
            composable(
                route = AppDestination.ItemDetail.route,
                arguments = listOf(
                    navArgument(AppDestination.ItemDetail.ITEM_ID_ARG) {
                        type = NavType.StringType
                    }
                )
            ) { backStackEntry ->
                val itemId = backStackEntry.arguments?.getString(AppDestination.ItemDetail.ITEM_ID_ARG) ?: ""
                ItemDetailScreen(
                    onBack = { navController.popBackStack() },
                    onEdit = { id ->
                        navController.navigate(AppDestination.AddEditItem.createRoute(id)) {
                            launchSingleTop = true
                        }
                    },
                    onDeleteSuccess = {
                        navController.popBackStack(AppDestination.Inventory.route, inclusive = false)
                    },
                    itemId = itemId
                )
            }
        }
    }
}
