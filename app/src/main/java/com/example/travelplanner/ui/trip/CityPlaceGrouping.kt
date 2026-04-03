package com.example.travelplanner.ui.trip

import com.example.travelplanner.domain.model.PlaceCardWithTags
import java.util.Locale

/**
 * One city bucket for the trip places screen: normalized key, display label, optional
 * consensus region/country, and places sorted by title.
 */
data class CityPlaceGroup(
    /** Stable key for collapse state (normalized; empty-city sentinel is [EMPTY_CITY_KEY]). */
    val groupKey: String,
    val displayCityName: String,
    val stateOrRegion: String?,
    val country: String?,
    val places: List<PlaceCardWithTags>
) {
    val placeCount: Int get() = places.size
}

/** Sentinel for places with no city; avoids colliding with a real city named "Unspecified". */
private const val EMPTY_CITY_KEY = "\u0000empty_city"

private const val UNSPECIFIED_LABEL = "Unspecified"

/**
 * Groups by trimmed, case-insensitive city; empty/missing city → one "Unspecified" bucket.
 * City sections sort A–Z; "Unspecified" last. Cards within each city sort by title A–Z.
 */
fun List<PlaceCardWithTags>.toCityPlaceGroups(): List<CityPlaceGroup> {
    if (isEmpty()) return emptyList()
    val locale = Locale.getDefault()
    val grouped = groupBy { item ->
        val trimmed = item.place.cityName?.trim().orEmpty()
        if (trimmed.isEmpty()) EMPTY_CITY_KEY else trimmed.lowercase(locale)
    }
    return grouped.map { (key, placesInCity) ->
        val sortedPlaces = placesInCity.sortedWith(compareBy { it.place.title.lowercase(locale) })
        val displayCity: String
        val state: String?
        val country: String?
        if (key == EMPTY_CITY_KEY) {
            displayCity = UNSPECIFIED_LABEL
            state = null
            country = null
        } else {
            displayCity = sortedPlaces.first().place.cityName!!.trim()
            state = consensusField(sortedPlaces) { it.place.stateOrRegion }
            country = consensusField(sortedPlaces) { it.place.country }
        }
        CityPlaceGroup(
            groupKey = key,
            displayCityName = displayCity,
            stateOrRegion = state,
            country = country,
            places = sortedPlaces
        )
    }.sortedWith(
        compareBy<CityPlaceGroup> { if (it.groupKey == EMPTY_CITY_KEY) 1 else 0 }
            .thenBy { it.displayCityName.lowercase(locale) }
    )
}

private fun consensusField(
    places: List<PlaceCardWithTags>,
    selector: (PlaceCardWithTags) -> String?
): String? {
    val values = places.mapNotNull { selector(it)?.trim()?.takeIf { s -> s.isNotEmpty() } }
    if (values.isEmpty()) return null
    val firstLower = values.first().lowercase(Locale.getDefault())
    if (values.all { it.lowercase(Locale.getDefault()) == firstLower }) return values.first()
    return null
}
