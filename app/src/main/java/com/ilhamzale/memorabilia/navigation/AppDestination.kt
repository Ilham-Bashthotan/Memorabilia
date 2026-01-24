package com.ilhamzale.memorabilia.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Inventory2
import androidx.compose.material.icons.outlined.Person
import androidx.compose.ui.graphics.vector.ImageVector

sealed class AppDestination(
    val route: String,
    val title: String,
    val selectedIcon: ImageVector? = null,
    val unselectedIcon: ImageVector? = null
) {
    // Auth Destinations
    data object Splash : AppDestination(
        route = "splash",
        title = "Splash"
    )
    
    data object Login : AppDestination(
        route = "login",
        title = "Login"
    )
    
    data object Register : AppDestination(
        route = "register",
        title = "Register"
    )
    
    // Main Destinations
    data object Home : AppDestination(
        route = "home",
        title = "Beranda",
        selectedIcon = Icons.Filled.Home,
        unselectedIcon = Icons.Outlined.Home
    )
    
    data object Inventory : AppDestination(
        route = "inventory",
        title = "Inventori",
        selectedIcon = Icons.Filled.Inventory2,
        unselectedIcon = Icons.Outlined.Inventory2
    )
    
    data object Profile : AppDestination(
        route = "profile",
        title = "Profil",
        selectedIcon = Icons.Filled.Person,
        unselectedIcon = Icons.Outlined.Person
    )
    
    data object EditProfile : AppDestination(
        route = "edit_profile",
        title = "Edit Profil"
    )
    
    data object AddEditItem : AppDestination(
        route = "add_edit_item/{itemId}",
        title = "Tambah/Edit Barang"
    ) {
        const val ITEM_ID_ARG = "itemId"
        fun createRoute(itemId: String? = null): String {
            return "add_edit_item/${itemId ?: "new"}"
        }
    }
    
    data object ItemDetail : AppDestination(
        route = "item_detail/{itemId}",
        title = "Detail Barang"
    ) {
        const val ITEM_ID_ARG = "itemId"
        fun createRoute(itemId: String): String = "item_detail/$itemId"
    }
    
    companion object {
        val bottomNavItems by lazy { listOf(Home, Inventory, Profile) }
        val authRoutes by lazy { listOf(Splash.route, Login.route, Register.route) }
    }
}
