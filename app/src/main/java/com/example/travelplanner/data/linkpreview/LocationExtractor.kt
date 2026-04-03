package com.example.travelplanner.data.linkpreview

import android.util.Log
import org.jsoup.nodes.Document

/**
 * Orchestrates location extraction: JSON-LD first, then HTML fallbacks, then text parsing
 * inside those extractors via [AddressTextParser].
 */
object LocationExtractor {

    private const val TAG = "LinkPreviewAddr"

    fun extract(doc: Document): ExtractionOutcome {
        JsonLdAddressParser.extract(doc)?.let { parts ->
            logOutcome("json-ld", parts)
            return ExtractionOutcome(parts, "json-ld")
        }
        HtmlAddressFallback.extractFromAddressTag(doc)?.let { parts ->
            logOutcome("address-tag", parts)
            return ExtractionOutcome(parts, "address-tag")
        }
        HtmlAddressFallback.extractFromSelectors(doc)?.let { parts ->
            logOutcome("fallback-selector", parts)
            return ExtractionOutcome(parts, "fallback-selector")
        }
        HtmlAddressFallback.extractFromFooter(doc)?.let { parts ->
            logOutcome("footer-contact", parts)
            return ExtractionOutcome(parts, "footer-contact")
        }
        Log.d(TAG, "extraction: no strategy produced address fields")
        return ExtractionOutcome(null, null)
    }

    private fun logOutcome(strategy: String, parts: ParsedAddressParts) {
        Log.d(
            TAG,
            "strategy=$strategy: addressLine=${parts.addressLine} city=${parts.city} " +
                "state=${parts.stateOrRegion} country=${parts.country} postal=${parts.postalCode}"
        )
    }

    data class ExtractionOutcome(
        val parts: ParsedAddressParts?,
        /** Human-readable strategy id for debugging. */
        val strategy: String?
    )
}
