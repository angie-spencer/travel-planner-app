package com.example.travelplanner.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.travelplanner.TravelPlannerApplication
import com.example.travelplanner.data.repository.TravelRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

enum class SavedPlacesFilter {
    ALL,
    UNASSIGNED,
    ASSIGNED
}

class SavedPlacesViewModel(
    private val repository: TravelRepository
) : ViewModel() {

    private val _filter = MutableStateFlow(SavedPlacesFilter.ALL)
    val filter: StateFlow<SavedPlacesFilter> = _filter.asStateFlow()

    val places = combine(
        repository.observeAllPlacesWithTripCountsAndTags(),
        _filter
    ) { list, filter ->
        when (filter) {
            SavedPlacesFilter.ALL -> list
            SavedPlacesFilter.UNASSIGNED -> list.filter { it.tripCount == 0 }
            SavedPlacesFilter.ASSIGNED -> list.filter { it.tripCount > 0 }
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList()
    )

    fun setFilter(value: SavedPlacesFilter) {
        _filter.value = value
    }
}

class SavedPlacesViewModelFactory(
    private val application: TravelPlannerApplication
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(SavedPlacesViewModel::class.java)) {
            return SavedPlacesViewModel(application.repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
