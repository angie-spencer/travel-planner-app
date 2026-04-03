package com.example.travelplanner.data.linkpreview

import android.util.Log
import com.example.travelplanner.util.AddressTextParser
import org.json.JSONArray
import org.json.JSONObject
import org.jsoup.nodes.Document

/**
 * Extracts [ParsedAddressParts] from `<script type="application/ld+json">` blocks.
 * Walks single objects, arrays, and `@graph`; supports common Place/Business schema.org types.
 */
object JsonLdAddressParser {

    private const val TAG = "LinkPreviewAddr"

    private val RELEVANT_TYPES = setOf(
        "LocalBusiness",
        "Restaurant",
        "CafeOrCoffeeShop",
        "Store",
        "TouristAttraction",
        "Organization",
        "Place",
        "FoodEstablishment",
        "LodgingBusiness",
        "Hotel"
    )

    fun extract(doc: Document): ParsedAddressParts? {
        val scripts = doc.select("script[type=application/ld+json]")
        if (scripts.isEmpty()) {
            Log.d(TAG, "json-ld: no application/ld+json script tags")
            return null
        }
        Log.d(TAG, "json-ld: found ${scripts.size} script block(s)")
        for ((index, script) in scripts.withIndex()) {
            val jsonText = script.data().trim()
            if (jsonText.isEmpty()) continue
            try {
                extractFromJsonString(jsonText)?.let {
                    Log.d(TAG, "json-ld: extracted from block #$index (types matched or PostalAddress)")
                    return it
                }
            } catch (e: Exception) {
                Log.d(TAG, "json-ld: block #$index skipped: ${e.message}")
            }
        }
        Log.d(TAG, "json-ld: no address fields extracted")
        return null
    }

    private fun extractFromJsonString(jsonText: String): ParsedAddressParts? {
        val trimmed = jsonText.trim()
        val root: Any = when {
            trimmed.startsWith("[") -> JSONArray(trimmed)
            else -> JSONObject(trimmed)
        }
        val objects = collectAllObjects(root)
        // Prefer place-like types with an address field
        for (obj in objects) {
            val types = extractTypes(obj)
            if (types.any { it in RELEVANT_TYPES }) {
                parseAddressField(obj.opt("address"))?.let { return it }
            }
        }
        // PostalAddress nodes
        for (obj in objects) {
            val types = extractTypes(obj)
            if (types.contains("PostalAddress")) {
                postalAddressFromObject(obj)?.let { return it }
            }
        }
        // Any remaining object with address
        for (obj in objects) {
            parseAddressField(obj.opt("address"))?.let { return it }
        }
        return null
    }

    private fun collectAllObjects(root: Any): List<JSONObject> {
        val out = ArrayList<JSONObject>()
        fun walk(node: Any) {
            when (node) {
                is JSONObject -> {
                    out.add(node)
                    if (node.has("@graph")) {
                        val g = node.optJSONArray("@graph")
                        if (g != null) {
                            for (i in 0 until g.length()) walk(g.get(i))
                        }
                    }
                    val keys = node.keys()
                    while (keys.hasNext()) {
                        val k = keys.next()
                        if (k == "@graph") continue
                        when (val v = node.opt(k)) {
                            is JSONObject -> walk(v)
                            is JSONArray -> for (i in 0 until v.length()) walk(v.get(i))
                        }
                    }
                }
                is JSONArray -> for (i in 0 until node.length()) walk(node.get(i))
            }
        }
        walk(root)
        return out
    }

    private fun extractTypes(obj: JSONObject): Set<String> {
        if (!obj.has("@type")) return emptySet()
        return when (val t = obj.get("@type")) {
            is String -> setOf(normalizeSchemaType(t))
            is JSONArray -> {
                val s = mutableSetOf<String>()
                for (i in 0 until t.length()) {
                    s.add(normalizeSchemaType(t.optString(i)))
                }
                s
            }
            else -> emptySet()
        }
    }

    private fun normalizeSchemaType(s: String): String =
        s.trim().substringAfterLast('/').substringAfterLast('#')

    private fun parseAddressField(value: Any?): ParsedAddressParts? {
        if (value == null || value === JSONObject.NULL) return null
        when (value) {
            is JSONObject -> {
                val types = extractTypes(value)
                if (types.contains("PostalAddress") || value.has("streetAddress") || value.has("addressLocality")) {
                    return postalAddressFromObject(value)
                }
                return null
            }
            is JSONArray -> {
                for (i in 0 until value.length()) {
                    parseAddressField(value.get(i))?.let { return it }
                }
                return null
            }
            is String -> {
                val t = value.trim()
                if (t.isEmpty()) return null
                return AddressTextParser.parseLoose(t)
            }
            else -> return null
        }
    }

    private fun postalAddressFromObject(o: JSONObject): ParsedAddressParts? {
        val line1 = o.optStringOrNull("streetAddress")
        val line2 = o.optStringOrNull("streetAddress2")
        val street = listOfNotNull(line1, line2).joinToString(", ").takeIf { it.isNotBlank() }
        val city = o.optStringOrNull("addressLocality")
        val region = o.optStringOrNull("addressRegion")
        val postal = o.optStringOrNull("postalCode")
        val country = o.optStringOrNull("addressCountry")
        if (street == null && city == null && region == null && country == null && postal == null) return null
        return ParsedAddressParts(
            addressLine = street,
            city = city,
            stateOrRegion = region,
            country = country,
            postalCode = postal
        )
    }

    private fun JSONObject.optStringOrNull(key: String): String? {
        if (!has(key) || isNull(key)) return null
        val s = optString(key).trim()
        return s.takeIf { it.isNotEmpty() }
    }
}
