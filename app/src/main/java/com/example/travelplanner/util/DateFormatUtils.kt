package com.example.travelplanner.util

import java.time.Instant
import java.time.LocalDate
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter
import java.util.Locale

private val shortDate: DateTimeFormatter =
    DateTimeFormatter.ofPattern("MMM d, yyyy", Locale.getDefault())

/**
 * Material3 [androidx.compose.material3.DatePicker] stores [selectedDateMillis] as UTC midnight
 * for the chosen calendar day. Formatting that instant in the system default zone shifts the
 * clock time and can show the **previous** calendar day in the Americas. We always interpret the
 * millis as a UTC calendar date when formatting.
 */
private fun millisToPickerLocalDate(millis: Long): LocalDate =
    Instant.ofEpochMilli(millis).atZone(ZoneOffset.UTC).toLocalDate()

fun formatDateShort(millis: Long?): String {
    if (millis == null) return "Not set"
    return shortDate.format(millisToPickerLocalDate(millis))
}

fun formatDateRange(startMillis: Long?, endMillis: Long?): String? {
    if (startMillis == null && endMillis == null) return null
    val start = startMillis?.let { shortDate.format(millisToPickerLocalDate(it)) }
    val end = endMillis?.let { shortDate.format(millisToPickerLocalDate(it)) }
    return when {
        start != null && end != null -> "$start – $end"
        start != null -> start
        end != null -> end
        else -> null
    }
}
