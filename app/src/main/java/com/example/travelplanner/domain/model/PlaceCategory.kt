package com.example.travelplanner.domain.model

import java.util.Locale

/**
 * Fixed, app-controlled categories. Persisted on [PlaceCard.category] as [storageKey].
 */
enum class PlaceCategory(val storageKey: String) {
    FOOD("Food"),
    COFFEE("Coffee"),
    DRINKS("Drinks"),
    SHOPPING("Shopping"),
    ACTIVITY("Activity"),
    LODGING("Lodging"),
    OUTDOORS("Outdoors"),
    OTHER("Other");

    val displayLabel: String get() = storageKey

    companion object {
        val all: List<PlaceCategory> = entries

        /** Parses stored DB value; only exact keys (case-sensitive) or case-insensitive label match. */
        fun fromStorageString(raw: String?): PlaceCategory? {
            val s = raw?.trim().orEmpty()
            if (s.isEmpty()) return null
            entries.firstOrNull { it.storageKey == s }?.let { return it }
            val lower = s.lowercase(Locale.US)
            return entries.firstOrNull { it.storageKey.lowercase(Locale.US) == lower }
        }

        /**
         * Strict: only accepts a value that matches a known category label (trimmed, case-insensitive).
         * Used when interpreting metadata strings that are already canonical labels.
         */
        fun fromStrictLabel(raw: String?): PlaceCategory? {
            val s = raw?.trim().orEmpty()
            if (s.isEmpty()) return null
            val lower = s.lowercase(Locale.US)
            return entries.firstOrNull { it.storageKey.lowercase(Locale.US) == lower }
        }
    }
}
