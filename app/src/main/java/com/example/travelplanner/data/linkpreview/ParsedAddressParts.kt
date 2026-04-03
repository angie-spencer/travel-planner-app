package com.example.travelplanner.data.linkpreview

/**
 * Normalized location fields extracted from JSON-LD, HTML, or free text.
 * [addressLine] is a single user-facing street / first line (may include unit).
 */
data class ParsedAddressParts(
    val addressLine: String?,
    val city: String?,
    val stateOrRegion: String?,
    val country: String?,
    val postalCode: String? = null
)
