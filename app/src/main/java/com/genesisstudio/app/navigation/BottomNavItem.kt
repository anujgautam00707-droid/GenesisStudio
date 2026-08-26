package com.genesisstudio.app.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector

data class BottomNavItem(
    val route: String,
    val label: String,
    val icon: ImageVector
)

val bottomNavItems = listOf(
    BottomNavItem(route = Routes.Home, label = "Home", icon = Icons.Filled.Home),
    BottomNavItem(route = Routes.Projects, label = "Projects", icon = Icons.Filled.Folder),
    BottomNavItem(route = Routes.Settings, label = "Settings", icon = Icons.Filled.Settings)
)
