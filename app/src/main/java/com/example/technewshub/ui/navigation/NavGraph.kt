package com.example.technewshub.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.technewshub.ui.screens.AnalyticsScreen
import com.example.technewshub.ui.screens.HomeScreen
import com.example.technewshub.ui.screens.NewsScreen
import com.example.technewshub.viewmodel.NewsViewModel

@Composable
fun NavGraph(
    navController: NavHostController,
    viewModel: NewsViewModel,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier
    ) {
        composable(Screen.Home.route) {
            HomeScreen(viewModel = viewModel)
        }
        composable(Screen.Space.route) {
            NewsScreen(viewModel = viewModel, query = "space technology NASA SpaceX")
        }
        composable(Screen.Engineering.route) {
            NewsScreen(viewModel = viewModel, query = "engineering industry technology")
        }
        composable(Screen.AI.route) {
            NewsScreen(viewModel = viewModel, query = "artificial intelligence machine learning")
        }
        composable(Screen.Analytics.route) {
            AnalyticsScreen()
        }
    }
}