package com.genesisstudio.app

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.genesisstudio.app.navigation.GenesisNavHost
import com.genesisstudio.app.navigation.Routes
import com.genesisstudio.app.ui.components.GenesisScaffold

private val bottomBarRoutes = setOf(Routes.Home, Routes.Projects, Routes.Settings)

@Composable
fun GenesisStudioApp() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val showBottomBar = currentRoute in bottomBarRoutes

    GenesisScaffold(
        navController = navController,
        showBottomBar = showBottomBar
    ) { modifier ->
        GenesisNavHost(navController = navController, modifier = modifier)
    }
}
