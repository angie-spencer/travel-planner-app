package com.example.travelplanner.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.OpenInNew
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.size
import com.example.travelplanner.domain.model.PlaceCategory
import com.example.travelplanner.util.buildFullAddressForMaps
import com.example.travelplanner.util.normalizeUrlForFetch
import com.example.travelplanner.util.openInMaps
import com.example.travelplanner.util.openUrlInBrowser
import com.example.travelplanner.viewmodel.PlaceCardEditViewModel

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun PlaceCardEditScreen(
    viewModel: PlaceCardEditViewModel,
    onBack: () -> Unit
) {
    val state by viewModel.uiState.collectAsState()
    val tagSuggestions by viewModel.tagSuggestions.collectAsState()
    var categoryMenuExpanded by remember { mutableStateOf(false) }
    val context = LocalContext.current
    val mapsQuery = remember(state.address, state.cityName, state.stateOrRegion, state.country) {
        if (state.address.trim().isEmpty()) null
        else buildFullAddressForMaps(state.address, state.cityName, state.stateOrRegion, state.country)
    }
    val websiteOpenUrl = remember(state.websiteUrl) { normalizeUrlForFetch(state.websiteUrl) }
    var showDeleteConfirm by remember { mutableStateOf(false) }
    var showRemoveFromTripConfirm by remember { mutableStateOf(false) }
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(state.previewError) {
        val msg = state.previewError ?: return@LaunchedEffect
        snackbarHostState.showSnackbar(message = msg)
        viewModel.clearPreviewError()
    }

    if (showDeleteConfirm) {
        AlertDialog(
            onDismissRequest = { showDeleteConfirm = false },
            title = { Text("Delete from app?") },
            text = { Text("This removes the place everywhere, including Saved Places and all trips.") },
            confirmButton = {
                Button(
                    onClick = {
                        showDeleteConfirm = false
                        viewModel.delete(onBack)
                    }
                ) { Text("Delete") }
            },
            dismissButton = {
                OutlinedButton(onClick = { showDeleteConfirm = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    if (showRemoveFromTripConfirm) {
        AlertDialog(
            onDismissRequest = { showRemoveFromTripConfirm = false },
            title = { Text("Remove from trip?") },
            text = { Text("The place stays in Saved Places and other trips.") },
            confirmButton = {
                Button(
                    onClick = {
                        showRemoveFromTripConfirm = false
                        viewModel.removeFromTrip(onBack)
                    }
                ) { Text("Remove") }
            },
            dismissButton = {
                OutlinedButton(onClick = { showRemoveFromTripConfirm = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        if (viewModel.isNewCard) "New place" else "Edit place",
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
                }
            )
        }
    ) { innerPadding ->
        if (state.isLoading) {
            Text(
                "Loading…",
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(24.dp)
            )
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedTextField(
                    value = state.title,
                    onValueChange = viewModel::setTitle,
                    label = { Text("Title") },
                    singleLine = true,
                    isError = state.titleError != null,
                    supportingText = {
                        if (state.titleError != null) {
                            Text(state.titleError!!, color = MaterialTheme.colorScheme.error)
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = state.cityName,
                    onValueChange = viewModel::setCityName,
                    label = { Text("City") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = state.stateOrRegion,
                        onValueChange = viewModel::setStateOrRegion,
                        label = { Text("State / region") },
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedTextField(
                        value = state.country,
                        onValueChange = viewModel::setCountry,
                        label = { Text("Country") },
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                }
                OutlinedTextField(
                    value = state.websiteUrl,
                    onValueChange = viewModel::setWebsiteUrl,
                    label = { Text("Website URL") },
                    supportingText = {
                        Text(
                            "We’ll try to fill in details from the webpage",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    },
                    trailingIcon = {
                        if (websiteOpenUrl != null) {
                            IconButton(onClick = { openUrlInBrowser(context, state.websiteUrl) }) {
                                Icon(
                                    Icons.Outlined.OpenInNew,
                                    contentDescription = "Open in browser"
                                )
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                )
                Button(
                    onClick = viewModel::fetchPreviewDetails,
                    enabled = !state.isFetchingPreview,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Fetch details")
                }
                if (state.isFetchingPreview) {
                    LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
                }
                OutlinedTextField(
                    value = state.imageUrl,
                    onValueChange = viewModel::setImageUrl,
                    label = { Text("Image URL") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = state.notes,
                    onValueChange = viewModel::setNotes,
                    label = { Text("Notes") },
                    minLines = 3,
                    modifier = Modifier.fillMaxWidth()
                )
                Box(modifier = Modifier.fillMaxWidth()) {
                    OutlinedTextField(
                        value = state.category?.displayLabel ?: "None",
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Category") },
                        supportingText = {
                            Text(
                                "Choose a type, or leave unset. Fetch details may set it only when metadata matches exactly.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        },
                        trailingIcon = {
                            IconButton(onClick = { categoryMenuExpanded = !categoryMenuExpanded }) {
                                Icon(
                                    Icons.Filled.ArrowDropDown,
                                    contentDescription = "Show categories"
                                )
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { categoryMenuExpanded = !categoryMenuExpanded }
                    )
                    DropdownMenu(
                        expanded = categoryMenuExpanded,
                        onDismissRequest = { categoryMenuExpanded = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text("None") },
                            onClick = {
                                viewModel.setCategory(null)
                                categoryMenuExpanded = false
                            }
                        )
                        PlaceCategory.all.forEach { cat ->
                            DropdownMenuItem(
                                text = { Text(cat.displayLabel) },
                                onClick = {
                                    viewModel.setCategory(cat)
                                    categoryMenuExpanded = false
                                }
                            )
                        }
                    }
                }
                Text(
                    "Tags",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                OutlinedTextField(
                    value = state.tagInput,
                    onValueChange = viewModel::setTagInput,
                    label = { Text("Add tags") },
                    supportingText = {
                        Text(
                            "Type to search saved tags or create new ones",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    },
                    singleLine = true,
                    trailingIcon = {
                        IconButton(onClick = viewModel::addTagFromInputField) {
                            Icon(Icons.Default.Add, contentDescription = "Add tag")
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                )
                if (tagSuggestions.isNotEmpty()) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        tagSuggestions.take(6).forEach { tag ->
                            TextButton(
                                onClick = { viewModel.addTagFromSuggestion(tag) },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    tag.name,
                                    style = MaterialTheme.typography.bodyMedium,
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }
                    }
                }
                if (state.selectedTags.isNotEmpty()) {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        state.selectedTags.forEach { tag ->
                            FilterChip(
                                selected = true,
                                onClick = { viewModel.removeSelectedTag(tag) },
                                label = { Text(tag.label) },
                                trailingIcon = {
                                    Icon(
                                        Icons.Outlined.Close,
                                        contentDescription = "Remove tag",
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            )
                        }
                    }
                }
                OutlinedTextField(
                    value = state.address,
                    onValueChange = viewModel::setAddress,
                    label = { Text("Address") },
                    trailingIcon = {
                        if (mapsQuery != null) {
                            IconButton(onClick = { openInMaps(context, mapsQuery) }) {
                                Icon(
                                    Icons.Outlined.LocationOn,
                                    contentDescription = "Open in Maps"
                                )
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                )
                RowVisited(
                    checked = state.isVisited,
                    onCheckedChange = viewModel::setVisited
                )
                Spacer(modifier = Modifier.height(8.dp))
                Button(
                    onClick = { viewModel.save(onBack) },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Save")
                }
                if (viewModel.showRemoveFromTrip) {
                    OutlinedButton(
                        onClick = { showRemoveFromTripConfirm = true },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Remove from this trip")
                    }
                }
                if (!viewModel.isNewCard) {
                    OutlinedButton(
                        onClick = { showDeleteConfirm = true },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = MaterialTheme.colorScheme.error
                        )
                    ) {
                        Text("Delete from app")
                    }
                }
            }
        }
    }
}

@Composable
private fun RowVisited(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("Visited", style = MaterialTheme.typography.bodyLarge)
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}
