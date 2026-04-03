package com.example.travelplanner.data.linkpreview

import com.example.travelplanner.util.AddressTextParser
import org.jsoup.nodes.Document

/**
 * HTML fallbacks when JSON-LD does not yield an address: `<address>`, heuristic
 * class/id selectors, and footer text.
 */
object HtmlAddressFallback {

    private val selectorQueries = listOf(
        "[class*=address]",
        "[id*=address]",
        "[class*=location]",
        "[id*=location]",
        "[class*=contact]",
        "[id*=contact]"
    )

    fun extractFromAddressTag(doc: Document): ParsedAddressParts? {
        val el = doc.select("address").firstOrNull() ?: return null
        val text = AddressTextParser.cleanVisibleAddress(el.text())
        if (text.length < 8) return null
        return AddressTextParser.parseLoose(text)
    }

    fun extractFromSelectors(doc: Document): ParsedAddressParts? {
        val combined = selectorQueries.joinToString(", ")
        for (el in doc.select(combined)) {
            val text = AddressTextParser.cleanVisibleAddress(el.text())
            if (text.length < 12 || text.length > 900) continue
            val parsed = AddressTextParser.parseLoose(text) ?: continue
            if (!parsed.addressLine.isNullOrBlank() || !parsed.city.isNullOrBlank()) return parsed
        }
        return null
    }

    fun extractFromFooter(doc: Document): ParsedAddressParts? {
        val el = doc.select("footer").firstOrNull() ?: return null
        val text = AddressTextParser.cleanVisibleAddress(el.text())
        if (text.length < 40 || text.length > 4000) return null
        return AddressTextParser.parseLoose(text)
    }
}
