package com.epita.earthquakes.ui.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.epita.earthquakes.ui.screens.DetailsScreen
import com.epita.earthquakes.ui.screens.HomeScreen
import com.epita.earthquakes.ui.screens.ListScreen
import com.epita.earthquakes.ui.screens.SearchScreen
import com.epita.earthquakes.ui.viewmodel.EarthquakeViewModel

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val viewModel: EarthquakeViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "home",
        modifier = Modifier.fillMaxSize().statusBarsPadding()
    ) {
        composable("home") {
            HomeScreen(onStartClick = { navController.navigate("search") })
        }
        composable("search") {
            SearchScreen(
                viewModel = viewModel,
                onAreaClick = {
                    viewModel.fetchEarthquakes()
                    navController.navigate("list")
                }
            )
        }
        composable("list") {
            ListScreen(
                viewModel = viewModel,
                onEarthquakeClick = { earthquake ->
                    viewModel.selectEarthquake(earthquake)
                    navController.navigate("details")
                },
                onBackClick = { navController.popBackStack() }
            )
        }
        composable("details") {
            DetailsScreen(
                viewModel = viewModel,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
