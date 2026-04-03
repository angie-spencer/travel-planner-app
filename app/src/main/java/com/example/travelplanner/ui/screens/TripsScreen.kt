package com.example.travelplanner.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.outlined.Luggage
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.travelplanner.domain.model.Trip
import com.example.travelplanner.ui.components.AddTripDialog
import com.example.travelplanner.ui.components.EmptyState
import com.example.travelplanner.ui.components.TripCard
import com.example.travelplanner.viewmodel.TripsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TripsScreen(
    viewModel: TripsViewModel,
    onOpenTrip: (Long) -> Unit
) {
    val trips by viewModel.trips.collectAsState()
    var showAdd by remember { mutableStateOf(false) }

    if (showAdd) {
        AddTripDialog(
            onDismiss = { showAdd = false },
            onConfirm = { name, start, end ->
                viewModel.addTrip(Trip(name = name, startDate = start, endDate = end))
                showAdd = false
            }
        )
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "My trips",
                        style = MaterialTheme.typography.titleLarge
                    )
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showAdd = true }) {
                Icon(Icons.Default.Add, contentDescription = "Add trip")
            }
        }
    ) { innerPadding ->
        if (trips.isEmpty()) {
            EmptyState(
                icon = Icons.Outlined.Luggage,
                title = "No trips yet",
                message = "Tap + to plan a trip and add saved places to your itinerary.",
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            )
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(trips, key = { it.trip.id }) { item ->
                    TripCard(
                        item = item,
                        onClick = { onOpenTrip(item.trip.id) }
                    )
                }
            }
        }
    }
}
