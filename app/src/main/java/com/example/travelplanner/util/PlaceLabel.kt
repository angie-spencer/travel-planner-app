package com.example.travelplanner.util

import com.example.travelplanner.domain.model.PlaceCard

/** User-visible location line from optional fields on [PlaceCard]. */
fun placeLocationLabel(place: PlaceCard): String? {
    val parts = listOfNotNull(
        place.cityName?.trim()?.takeIf { it.isNotEmpty() },
        place.stateOrRegion?.trim()?.takeIf { it.isNotEmpty() },
        place.country?.trim()?.takeIf { it.isNotEmpty() }
    )
    return if (parts.isEmpty()) null else parts.joinToString(", ")
}

fun assignmentLabel(tripCount: Int): String = when {
    tripCount <= 0 -> "Unassigned"
    tripCount == 1 -> "In 1 trip"
    else -> "In $tripCount trips"
}
