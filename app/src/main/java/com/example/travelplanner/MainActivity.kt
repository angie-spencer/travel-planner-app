package com.example.travelplanner

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Bookmark
import androidx.compose.material.icons.outlined.Luggage
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.travelplanner.ui.navigation.Routes
import com.example.travelplanner.ui.navigation.TravelNavHost
import com.example.travelplanner.ui.theme.TravelPlannerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TravelPlannerTheme {
                val navController = rememberNavController()
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val route = navBackStackEntry?.destination?.route.orEmpty()
                val tripsSelected = route == Routes.TRIPS || route.startsWith("trip_places")
                val savedSelected = route == Routes.SAVED_PLACES

                Scaffold(
                    bottomBar = {
                        NavigationBar {
                            NavigationBarItem(
                                icon = {
                                    Icon(
                                        Icons.Outlined.Luggage,
                                        contentDescription = null
                                    )
                                },
                                label = { Text("Trips") },
                                selected = tripsSelected,
                                onClick = {
                                    navController.navigate(Routes.TRIPS) {
                                        launchSingleTop = true
                                    }
                                }
                            )
                            NavigationBarItem(
                                icon = {
                                    Icon(
                                        Icons.Outlined.Bookmark,
                                        contentDescription = null
                                    )
                                },
                                label = { Text("Saved") },
                                selected = savedSelected,
                                onClick = {
                                    navController.navigate(Routes.SAVED_PLACES) {
                                        launchSingleTop = true
                                    }
                                }
                            )
                        }
                    }
                ) { innerPadding ->
                    TravelNavHost(
                        navController = navController,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
