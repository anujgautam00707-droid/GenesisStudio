package com.genesisstudio.app.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController

@Composable
fun GenesisScaffold(
    navController: NavHostController,
    showBottomBar: Boolean,
    content: @Composable (Modifier) -> Unit
) {
    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                GenesisBottomBar(navController = navController)
            }
        }
    ) { innerPadding ->
        content(Modifier.padding(innerPadding))
    }
}
