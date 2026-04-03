package com.example.travelplanner.util

import com.example.travelplanner.data.linkpreview.ParsedAddressParts
import java.util.regex.Pattern

/**
 * Best-effort parsing of US-style and generic address lines from unstructured text.
 */
object AddressTextParser {

    /**
     * "City, ST 12345" or "City, ST" at end of a longer block.
     */
    private val US_CITY_STATE_ZIP = Pattern.compile(
        """([A-Za-z\s'.-]+),\s*([A-Z]{2})\s*(\d{5})(?:-\d{4})?\s*$""",
        Pattern.CASE_INSENSITIVE or Pattern.MULTILINE
    )

    private val US_CITY_STATE = Pattern.compile(
        """([A-Za-z\s'.-]+),\s*([A-Z]{2})\s*$""",
        Pattern.CASE_INSENSITIVE or Pattern.MULTILINE
    )

    /**
     * If [text] looks like a full US block, split into street line vs city/state/zip line.
     */
    fun splitUsStyleBlock(text: String): ParsedAddressParts? {
        val lines = text.lines().map { it.trim() }.filter { it.isNotEmpty() }
        if (lines.size < 2) return null
        val last = lines.last()
        val mZip = US_CITY_STATE_ZIP.matcher(last)
        if (mZip.find()) {
            val city = mZip.group(1)?.trim()
            val state = mZip.group(2)?.trim()
            val zip = mZip.group(3)?.trim()
            val streetPart = lines.dropLast(1).joinToString(", ")
            return ParsedAddressParts(
                addressLine = streetPart.ifBlank { null },
                city = city,
                stateOrRegion = state,
                country = "US",
                postalCode = zip
            )
        }
        val mState = US_CITY_STATE.matcher(last)
        if (mState.find()) {
            val city = mState.group(1)?.trim()
            val state = mState.group(2)?.trim()
            val streetPart = lines.dropLast(1).joinToString(", ")
            return ParsedAddressParts(
                addressLine = streetPart.ifBlank { null },
                city = city,
                stateOrRegion = state,
                country = null,
                postalCode = null
            )
        }
        return null
    }

    /**
     * Light cleanup: collapse whitespace, trim.
     */
    fun cleanVisibleAddress(text: String): String =
        text.replace(Regex("\\s+"), " ").trim()

    /**
     * Try multi-line US block, then single-line "..., City, ST ZIP".
     */
    fun parseLoose(text: String): ParsedAddressParts? {
        val cleaned = cleanVisibleAddress(text)
        if (cleaned.length < 8) return null
        splitUsStyleBlock(cleaned)?.let { return it }
        val singleLine = Regex(
            """^(.+),\s*([A-Za-z\s'.-]+),\s*([A-Z]{2})\s+(\d{5})(?:-\d{4})?$""",
            RegexOption.IGNORE_CASE
        ).find(cleaned)
        if (singleLine != null) {
            return ParsedAddressParts(
                addressLine = singleLine.groupValues[1].trim(),
                city = singleLine.groupValues[2].trim(),
                stateOrRegion = singleLine.groupValues[3].trim(),
                country = "US",
                postalCode = singleLine.groupValues[4].trim()
            )
        }
        // Street-only or partial: use first substantial line as address
        val firstLine = cleaned.lines().map { it.trim() }.firstOrNull { it.length >= 5 }
        return if (firstLine != null) {
            ParsedAddressParts(addressLine = firstLine, city = null, stateOrRegion = null, country = null)
        } else {
            null
        }
    }
}
