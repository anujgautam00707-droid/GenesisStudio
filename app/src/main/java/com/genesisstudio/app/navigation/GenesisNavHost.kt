package com.genesisstudio.app.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.genesisstudio.app.ui.screens.CreateProjectScreen
import com.genesisstudio.app.ui.screens.HomeScreen
import com.genesisstudio.app.ui.screens.ProjectsScreen
import com.genesisstudio.app.ui.screens.SettingsScreen
import com.genesisstudio.app.ui.screens.WorkspaceScreen

@Composable
fun GenesisNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Routes.Home,
        modifier = modifier
    ) {
        composable(Routes.Home) {
            HomeScreen(
                onCreateProjectClick = { navController.navigate(Routes.CreateProject) }
            )
        }
        composable(Routes.Projects) {
            ProjectsScreen()
        }
        composable(Routes.Settings) {
            SettingsScreen()
        }
        composable(Routes.CreateProject) {
            CreateProjectScreen(
                onCreateClick = { navController.navigate(Routes.workspace("demo-project")) }
            )
        }
        composable(
            route = Routes.Workspace,
            arguments = listOf(navArgument(Routes.WorkspaceProjectIdArg) { type = NavType.StringType })
        ) { backStackEntry ->
            val projectId = backStackEntry.arguments
                ?.getString(Routes.WorkspaceProjectIdArg)
                .orEmpty()
            WorkspaceScreen(
                projectId = projectId,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
