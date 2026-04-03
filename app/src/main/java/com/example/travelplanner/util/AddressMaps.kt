package com.example.travelplanner.util

import com.example.travelplanner.domain.model.PlaceCard

/**
 * Builds a single comma-separated query for maps from structured fields.
 * Returns null if nothing useful is present.
 */
fun buildFullAddressForMaps(place: PlaceCard): String? =
    buildFullAddressForMaps(
        address = place.address,
        cityName = place.cityName,
        stateOrRegion = place.stateOrRegion,
        country = place.country
    )

fun buildFullAddressForMaps(
    address: String?,
    cityName: String?,
    stateOrRegion: String?,
    country: String?
): String? {
    val parts = listOfNotNull(
        address?.trim()?.takeIf { it.isNotEmpty() },
        cityName?.trim()?.takeIf { it.isNotEmpty() },
        stateOrRegion?.trim()?.takeIf { it.isNotEmpty() },
        country?.trim()?.takeIf { it.isNotEmpty() }
    )
    return if (parts.isEmpty()) null else parts.joinToString(", ")
}

/**
 * Maps search string for opening in an external app, only when the place has a street [PlaceCard.address].
 * City/state/country alone do not enable the clickable maps row on cards.
 */
fun mapsQueryForPlaceCard(place: PlaceCard): String? {
    if (place.address?.trim().isNullOrEmpty()) return null
    return buildFullAddressForMaps(place)
}
