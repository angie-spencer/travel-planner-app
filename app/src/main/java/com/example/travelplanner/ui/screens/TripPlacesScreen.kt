package com.example.travelplanner.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items as lazyGridItems
import androidx.compose.foundation.lazy.items as lazyColumnItems
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.MoreVert
import androidx.compose.material.icons.outlined.ViewList
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.travelplanner.ui.components.AddPlaceToTripDialog
import com.example.travelplanner.ui.components.EmptyState
import com.example.travelplanner.domain.model.PlaceCardWithTags
import com.example.travelplanner.ui.components.PlaceCardGridTile
import com.example.travelplanner.ui.components.PlaceCardRow
import com.example.travelplanner.ui.trip.CityPlaceGroup
import com.example.travelplanner.ui.trip.TripCitySectionHeader
import com.example.travelplanner.ui.trip.toCityPlaceGroups
import com.example.travelplanner.viewmodel.TripPlacesViewModel

/** Flat row for [LazyVerticalGrid]: full-width city header or a place tile. */
private sealed class TripGridRow {
    data class CityHeaderRow(val group: CityPlaceGroup, val index: Int) : TripGridRow()
    data class PlaceTile(val groupKey: String, val item: PlaceCardWithTags) : TripGridRow()
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TripPlacesScreen(
    viewModel: TripPlacesViewModel,
    onBack: () -> Unit,
    onNavigateToPlace: (placeId: Long) -> Unit,
    onNavigateCreatePlace: () -> Unit,
    onTripDeleted: () -> Unit
) {
    val trip by viewModel.trip.collectAsState()
    val deleteError by viewModel.deleteError.collectAsState()
    val cards by viewModel.places.collectAsState()
    val available by viewModel.placesAvailableToAdd.collectAsState()
    var gridMode by rememberSaveable { mutableStateOf(false) }
    var showAddDialog by rememberSaveable { mutableStateOf(false) }
    var tripMenuExpanded by remember { mutableStateOf(false) }
    var showDeleteConfirm by remember { mutableStateOf(false) }

    val cityGroups = remember(cards) { cards.toCityPlaceGroups() }
    var collapsedKeys by rememberSaveable { mutableStateOf(listOf<String>()) }
    val collapsed = remember(collapsedKeys) { collapsedKeys.toSet() }
    val gridRows = remember(cityGroups, collapsedKeys) {
        val collapsedSet = collapsedKeys.toSet()
        buildList {
            cityGroups.forEachIndexed { index, group ->
                add(TripGridRow.CityHeaderRow(group, index))
                if (group.groupKey !in collapsedSet) {
                    group.places.forEach { item ->
                        add(TripGridRow.PlaceTile(group.groupKey, item))
                    }
                }
            }
        }
    }
    fun toggleCity(key: String) {
        collapsedKeys =
            if (key in collapsedKeys) collapsedKeys.filter { it != key } else collapsedKeys + key
    }

    if (showDeleteConfirm) {
        AlertDialog(
            onDismissRequest = { showDeleteConfirm = false },
            title = { Text("Delete this trip?") },
            text = {
                Text(
                    "This trip will be removed from your list. Saved places stay in the app; " +
                        "they will no longer be linked to this trip."
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDeleteConfirm = false
                        viewModel.deleteTrip(onTripDeleted)
                    },
                    colors = ButtonDefaults.textButtonColors(
                        contentColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Text("Delete trip")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteConfirm = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    deleteError?.let { message ->
        AlertDialog(
            onDismissRequest = viewModel::clearDeleteError,
            title = { Text("Couldn’t delete trip") },
            text = { Text(message) },
            confirmButton = {
                TextButton(onClick = viewModel::clearDeleteError) {
                    Text("OK")
                }
            }
        )
    }

    if (showAddDialog) {
        AddPlaceToTripDialog(
            places = available,
            onDismiss = { showAddDialog = false },
            onPickPlace = { id ->
                viewModel.addPlaceToTrip(id)
                showAddDialog = false
            },
            onCreateNew = {
                showAddDialog = false
                onNavigateCreatePlace()
            }
        )
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        trip?.name ?: "Trip places",
                        style = MaterialTheme.typography.titleLarge
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                actions = {
                    if (trip != null) {
                        IconButton(onClick = { tripMenuExpanded = true }) {
                            Icon(
                                Icons.Outlined.MoreVert,
                                contentDescription = "Trip options"
                            )
                        }
                        DropdownMenu(
                            expanded = tripMenuExpanded,
                            onDismissRequest = { tripMenuExpanded = false }
                        ) {
                            DropdownMenuItem(
                                text = { Text("Delete trip") },
                                onClick = {
                                    tripMenuExpanded = false
                                    showDeleteConfirm = true
                                },
                                leadingIcon = {
                                    Icon(
                                        Icons.Outlined.Delete,
                                        contentDescription = null
                                    )
                                }
                            )
                        }
                    }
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
            FloatingActionButton(onClick = { showAddDialog = true }) {
                Icon(Icons.Default.Add, contentDescription = "Add place")
            }
        }
    ) { innerPadding ->
        if (cards.isEmpty()) {
            EmptyState(
                icon = Icons.Outlined.Explore,
                title = "No places in this trip yet",
                message = "Tap + to add saved places or create a new one. Removing a place from the trip keeps it in Saved Places.",
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            )
        } else if (gridMode) {
            LazyVerticalGrid(
                columns = GridCells.Adaptive(minSize = 160.dp),
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentPadding = PaddingValues(16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                lazyGridItems(
                    items = gridRows,
                    key = { row: TripGridRow ->
                        when (row) {
                            is TripGridRow.CityHeaderRow -> "h-${row.group.groupKey}"
                            is TripGridRow.PlaceTile -> "p-${row.groupKey}-${row.item.place.id}"
                        }
                    },
                    // Receiver is LazyGridItemSpanScope; only (item) is the explicit parameter.
                    span = { item: TripGridRow ->
                        when (item) {
                            is TripGridRow.CityHeaderRow -> GridItemSpan(maxLineSpan)
                            is TripGridRow.PlaceTile -> GridItemSpan(1)
                        }
                    }
                ) { row: TripGridRow ->
                    when (row) {
                        is TripGridRow.CityHeaderRow -> TripCitySectionHeader(
                            group = row.group,
                            expanded = row.group.groupKey !in collapsed,
                            onToggle = { toggleCity(row.group.groupKey) },
                            showTopDivider = row.index > 0
                        )
                        is TripGridRow.PlaceTile -> PlaceCardGridTile(
                            card = row.item.place,
                            tags = row.item.tags,
                            onClick = { onNavigateToPlace(row.item.place.id) }
                        )
                    }
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(0.dp)
            ) {
                lazyColumnItems(
                    items = cityGroups.mapIndexed { index, group -> index to group },
                    key = { (_, g) -> g.groupKey }
                ) { (index, group) ->
                    Column(
                        modifier = Modifier
                            .animateContentSize()
                            .padding(bottom = 12.dp)
                    ) {
                        TripCitySectionHeader(
                            group = group,
                            expanded = group.groupKey !in collapsed,
                            onToggle = { toggleCity(group.groupKey) },
                            showTopDivider = index > 0
                        )
                        AnimatedVisibility(
                            visible = group.groupKey !in collapsed,
                            enter = fadeIn() + expandVertically(),
                            exit = fadeOut() + shrinkVertically()
                        ) {
                            Column(
                                verticalArrangement = Arrangement.spacedBy(12.dp),
                                modifier = Modifier.padding(top = 8.dp)
                            ) {
                                group.places.forEach { item ->
                                    PlaceCardRow(
                                        card = item.place,
                                        tags = item.tags,
                                        onClick = { onNavigateToPlace(item.place.id) },
                                        onRemoveFromTrip = {
                                            viewModel.removePlaceFromTrip(item.place.id)
                                        }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
