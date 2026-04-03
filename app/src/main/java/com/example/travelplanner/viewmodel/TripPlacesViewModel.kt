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
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TripPlacesViewModel(
    private val repository: TravelRepository,
    private val tripId: Long
) : ViewModel() {

    val trip = repository.observeTrip(tripId)
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = null
        )

    val places = repository.observePlacesForTripWithTags(tripId)
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    val placesAvailableToAdd = repository.observePlacesNotInTrip(tripId)
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    private val _deleteError = MutableStateFlow<String?>(null)
    val deleteError: StateFlow<String?> = _deleteError.asStateFlow()

    fun clearDeleteError() {
        _deleteError.value = null
    }

    /**
     * Deletes this trip and its place links; saved places remain in the database.
     */
    fun deleteTrip(onSuccess: () -> Unit) {
        viewModelScope.launch {
            try {
                repository.deleteTripById(tripId)
                _deleteError.value = null
                onSuccess()
            } catch (e: Exception) {
                _deleteError.value = e.message ?: "Couldn’t delete this trip. Try again."
            }
        }
    }

    fun addPlaceToTrip(placeId: Long) {
        viewModelScope.launch {
            repository.addPlaceToTrip(placeId, tripId)
        }
    }

    fun removePlaceFromTrip(placeId: Long) {
        viewModelScope.launch {
            repository.removePlaceFromTrip(placeId, tripId)
        }
    }
}

class TripPlacesViewModelFactory(
    private val application: TravelPlannerApplication,
    private val tripId: Long
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(TripPlacesViewModel::class.java)) {
            return TripPlacesViewModel(application.repository, tripId) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
