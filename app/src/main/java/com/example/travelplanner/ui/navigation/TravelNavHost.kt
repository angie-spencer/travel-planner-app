package com.example.travelplanner.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.travelplanner.TravelPlannerApplication
import com.example.travelplanner.ui.screens.PlaceCardEditScreen
import com.example.travelplanner.ui.screens.SavedPlacesScreen
import com.example.travelplanner.ui.screens.TripPlacesScreen
import com.example.travelplanner.ui.screens.TripsScreen
import com.example.travelplanner.viewmodel.PlaceCardEditViewModel
import com.example.travelplanner.viewmodel.PlaceCardEditViewModelFactory
import com.example.travelplanner.viewmodel.SavedPlacesViewModel
import com.example.travelplanner.viewmodel.SavedPlacesViewModelFactory
import com.example.travelplanner.viewmodel.TripPlacesViewModel
import com.example.travelplanner.viewmodel.TripPlacesViewModelFactory
import com.example.travelplanner.viewmodel.TripsViewModel
import com.example.travelplanner.viewmodel.TripsViewModelFactory

@Composable
fun TravelNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    val app = LocalContext.current.applicationContext as TravelPlannerApplication
    NavHost(
        navController = navController,
        startDestination = Routes.TRIPS,
        modifier = modifier
    ) {
        composable(Routes.TRIPS) {
            val vm: TripsViewModel = viewModel(factory = TripsViewModelFactory(app))
            TripsScreen(
                viewModel = vm,
                onOpenTrip = { navController.navigate(Routes.tripPlaces(it)) }
            )
        }
        composable(Routes.SAVED_PLACES) {
            val vm: SavedPlacesViewModel = viewModel(factory = SavedPlacesViewModelFactory(app))
            SavedPlacesScreen(
                viewModel = vm,
                onNavigateToPlace = { id ->
                    navController.navigate(Routes.placeEdit(id, -1L))
                },
                onNavigateCreatePlace = {
                    navController.navigate(Routes.placeEdit(0L, -1L))
                }
            )
        }
        composable(
            route = Routes.TRIP_PLACES,
            arguments = listOf(
                navArgument("tripId") { type = NavType.LongType }
            )
        ) { backStackEntry ->
            val tripId = backStackEntry.arguments?.getLong("tripId") ?: return@composable
            val vm: TripPlacesViewModel = viewModel(
                factory = TripPlacesViewModelFactory(app, tripId)
            )
            TripPlacesScreen(
                viewModel = vm,
                onBack = { navController.navigateUp() },
                onNavigateToPlace = { placeId ->
                    navController.navigate(Routes.placeEdit(placeId, tripId))
                },
                onNavigateCreatePlace = {
                    navController.navigate(Routes.placeEdit(0L, tripId))
                },
                onTripDeleted = {
                    navController.popBackStack(Routes.TRIPS, inclusive = false)
                }
            )
        }
        composable(
            route = Routes.PLACE_EDIT,
            arguments = listOf(
                navArgument("placeId") { type = NavType.LongType },
                navArgument("tripContext") { type = NavType.LongType }
            )
        ) { backStackEntry ->
            val placeId = backStackEntry.arguments?.getLong("placeId") ?: 0L
            val tripContext = backStackEntry.arguments?.getLong("tripContext") ?: -1L
            val vm: PlaceCardEditViewModel = viewModel(
                factory = PlaceCardEditViewModelFactory(app, placeId, tripContext)
            )
            PlaceCardEditScreen(
                viewModel = vm,
                onBack = { navController.navigateUp() }
            )
        }
    }
}
