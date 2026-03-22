package com.example.vkapplication.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.vkapplication.presentation.appDetails.AppDetailsScreen
import com.example.vkapplication.presentation.appDetails.AppDetailsViewModel
import com.example.vkapplication.presentation.listApps.ListAppsScreen
import com.example.vkapplication.presentation.listApps.ListAppsViewModel

@Composable
fun MobileNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "list_apps",
        modifier = modifier
    ) {
        composable("list_apps") {
            val viewModel: ListAppsViewModel = hiltViewModel()

            ListAppsScreen(
                onNavigateToAppDetails = { appId ->
                    navController.navigate("app_details/${appId}")
                },
                viewModel = viewModel
            )
        }

        composable(
            route = "app_details/{appId}",
            arguments = listOf(navArgument("appId") { type = NavType.StringType })
        ) { backStackEntry ->
            val appId = backStackEntry.arguments?.getString("appId") ?: ""

            val viewModel: AppDetailsViewModel = hiltViewModel()
            AppDetailsScreen(
                appId = appId,
                onBackClick = { navController.popBackStack() },
                viewModel = viewModel
            )
        }
    }
}