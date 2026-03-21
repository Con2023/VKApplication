package com.example.vkapplication.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.vkapplication.data.repository.AppRepositoryImpl
import com.example.vkapplication.data.repository.CardsRepositoryImpl
import com.example.vkapplication.presentation.appDetails.AppDetailsScreen
import com.example.vkapplication.presentation.appDetails.AppDetailsViewModel
import com.example.vkapplication.presentation.listApps.ListAppsScreen
import com.example.vkapplication.presentation.listApps.ListAppsViewModel
import com.example.vkapplication.domain.repository.AppRepository
import com.example.vkapplication.domain.repository.CardsRepository

@Composable
fun MobileNavigation(
    cardsRepository: CardsRepository = CardsRepositoryImpl(),
    appRepository: AppRepository = AppRepositoryImpl(),
    modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "list_apps",
        modifier = modifier
    ) {
        composable("list_apps") {
            val repository = remember { cardsRepository }
            val viewModel = remember{ ListAppsViewModel(repository) }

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

            val repository = remember { appRepository }
            val viewModel = remember(appId) { AppDetailsViewModel(repository) }

            AppDetailsScreen(
                appId = appId,
                onBackClick = { navController.popBackStack() },
                viewModel = viewModel
            )
        }
    }
}