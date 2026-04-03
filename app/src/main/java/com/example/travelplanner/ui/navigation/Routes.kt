package com.example.travelplanner.ui.navigation

object Routes {
    const val TRIPS = "trips"
    const val SAVED_PLACES = "saved_places"
    const val TRIP_PLACES = "trip_places/{tripId}"
    const val PLACE_EDIT = "place_edit/{placeId}/{tripContext}"

    fun tripPlaces(tripId: Long) = "trip_places/$tripId"

    /** [tripContext] is a trip id for linking or remove-from-trip context; use -1 when none. */
    fun placeEdit(placeId: Long, tripContext: Long = -1L) =
        "place_edit/$placeId/$tripContext"
}
