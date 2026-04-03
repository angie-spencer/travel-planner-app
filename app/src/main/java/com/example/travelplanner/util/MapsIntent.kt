package com.example.travelplanner.util

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri

private const val GOOGLE_MAPS_PACKAGE = "com.google.android.apps.maps"

/**
 * Opens a geo search for [address] in Google Maps when available, otherwise any maps-capable app.
 * Uses `geo:0,0?q=…` so the handler can geocode or search the query string.
 */
fun openInMaps(context: Context, address: String) {
    val trimmed = address.trim()
    if (trimmed.isEmpty()) return

    val encoded = Uri.encode(trimmed)
    val uri = Uri.parse("geo:0,0?q=$encoded")
    val baseIntent = Intent(Intent.ACTION_VIEW, uri)

    val mapsIntent = Intent(baseIntent).apply { setPackage(GOOGLE_MAPS_PACKAGE) }
    try {
        context.startActivity(mapsIntent)
        return
    } catch (_: ActivityNotFoundException) {
        // Google Maps not installed or not handling this URI
    } catch (_: Exception) {
        // e.g. SecurityException on some devices
    }

    val fallback = Intent(baseIntent)
    try {
        context.startActivity(Intent.createChooser(fallback, null))
    } catch (_: ActivityNotFoundException) {
        // No app can handle geo: — nothing to do
    }
}
