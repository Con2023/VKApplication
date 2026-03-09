package com.example.vkapplication

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.NavType

@Composable
fun AppNavigation(modifier: Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "first_screen",
        modifier = modifier
    ) {
        composable("first_screen") {
            FirstScreen(
                onNavigateToSecond = { text ->
                    navController.navigate("second_screen/${text}")
                }
            )
        }

        composable(
                route = "second_screen/{text}",
                arguments = listOf(navArgument("text") { type = NavType.StringType })
            ) { backStackEntry ->
                val text = backStackEntry.arguments?.getString("text") ?: ""
                SecondScreen(
                    receivedText = text,
                    onNavigateBack = {
                        navController.popBackStack()
                    }
                )
            }
        }
}