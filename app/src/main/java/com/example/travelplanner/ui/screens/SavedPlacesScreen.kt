package com.example.travelplanner.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.outlined.Bookmark
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.ViewList
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.travelplanner.ui.components.EmptyState
import com.example.travelplanner.ui.components.PlaceCardGridTile
import com.example.travelplanner.ui.components.PlaceCardRow
import com.example.travelplanner.util.assignmentLabel
import com.example.travelplanner.viewmodel.SavedPlacesFilter
import com.example.travelplanner.viewmodel.SavedPlacesViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SavedPlacesScreen(
    viewModel: SavedPlacesViewModel,
    onNavigateToPlace: (placeId: Long) -> Unit,
    onNavigateCreatePlace: () -> Unit
) {
    val filter by viewModel.filter.collectAsState()
    val items by viewModel.places.collectAsState()
    var gridMode by rememberSaveable { mutableStateOf(false) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "Saved Places",
                        style = MaterialTheme.typography.titleLarge
                    )
                },
                actions = {
                    IconButton(onClick = { gridMode = !gridMode }) {
                        Icon(
                            imageVector = if (gridMode) Icons.Outlined.ViewList else Icons.Outlined.GridView,
                            contentDescription = if (gridMode) "List view" else "Grid view"
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onNavigateCreatePlace) {
                Icon(Icons.Default.Add, contentDescription = "Add place")
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                FilterChip(
                    selected = filter == SavedPlacesFilter.ALL,
                    onClick = { viewModel.setFilter(SavedPlacesFilter.ALL) },
                    label = { Text("All") }
                )
                FilterChip(
                    selected = filter == SavedPlacesFilter.UNASSIGNED,
                    onClick = { viewModel.setFilter(SavedPlacesFilter.UNASSIGNED) },
                    label = { Text("Unassigned") }
                )
                FilterChip(
                    selected = filter == SavedPlacesFilter.ASSIGNED,
                    onClick = { viewModel.setFilter(SavedPlacesFilter.ASSIGNED) },
                    label = { Text("In trips") }
                )
            }
            when {
                items.isEmpty() -> {
                    EmptyState(
                        icon = Icons.Outlined.Bookmark,
                        title = "No places match",
                        message = "Try another filter or add a new place.",
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp)
                    )
                }
                gridMode -> {
                    LazyVerticalGrid(
                        columns = GridCells.Adaptive(minSize = 160.dp),
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(items, key = { it.place.id }) { row ->
                            PlaceCardGridTile(
                                card = row.place,
                                tags = row.tags,
                                assignmentLabel = assignmentLabel(row.tripCount),
                                onClick = { onNavigateToPlace(row.place.id) }
                            )
                        }
                    }
                }
                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(items, key = { it.place.id }) { row ->
                            PlaceCardRow(
                                card = row.place,
                                tags = row.tags,
                                assignmentLabel = assignmentLabel(row.tripCount),
                                onClick = { onNavigateToPlace(row.place.id) }
                            )
                        }
                    }
                }
            }
        }
    }
}
