package com.example.travelplanner.data.linkpreview

import android.util.Log
import com.example.travelplanner.domain.model.PlaceCategory
import org.json.JSONArray
import org.json.JSONObject
import org.jsoup.nodes.Document

/**
 * Strict category inference from JSON-LD [schema.org](https://schema.org) types only:
 * - exact label match to a [PlaceCategory] display name after normalization, or
 * - explicit mapping from known schema types to a fixed category.
 *
 * No Open Graph heuristics, keyword meta, or free-text guessing for category.
 * Supplemental schema types may be returned as suggested tag strings (not categories).
 */
object CategoryInference {

    private const val TAG = "LinkPreviewCategory"

    /**
     * Maps known JSON-LD @type values (normalized, last segment) to a fixed category.
     * Only these explicit mappings may set category from structured data.
     */
    private val SCHEMA_TYPE_TO_CATEGORY: Map<String, PlaceCategory> = mapOf(
        // Food & drink
        "Restaurant" to PlaceCategory.FOOD,
        "FoodEstablishment" to PlaceCategory.FOOD,
        "CafeOrCoffeeShop" to PlaceCategory.COFFEE,
        "BarOrPub" to PlaceCategory.DRINKS,
        // Retail & shopping
        "Store" to PlaceCategory.SHOPPING,
        // Activities & sights
        "TouristAttraction" to PlaceCategory.ACTIVITY,
        "Museum" to PlaceCategory.ACTIVITY,
        "Event" to PlaceCategory.ACTIVITY,
        // Lodging
        "Hotel" to PlaceCategory.LODGING,
        "LodgingBusiness" to PlaceCategory.LODGING,
        // Outdoors
        "Park" to PlaceCategory.OUTDOORS,
        "Campground" to PlaceCategory.OUTDOORS
    )

    data class InferenceResult(
        /** Canonical category label for [PlaceCategory.fromStrictLabel], or null if unset. */
        val category: String?,
        /** Optional human-readable strings from extra JSON-LD types (not categories). */
        val tags: List<String>,
        val strategy: String
    )

    @Suppress("UNUSED_PARAMETER")
    fun infer(
        doc: Document,
        title: String?,
        description: String?,
        ogType: String?,
        siteName: String?
    ): InferenceResult {
        inferStrictFromJsonLd(doc)?.let { (cat, tagHints) ->
            Log.d(TAG, "strategy=json-ld-strict category=$cat tags=$tagHints")
            return InferenceResult(cat?.storageKey, tagHints, "json-ld-strict")
        }

        Log.d(TAG, "strategy=none (no strict category)")
        return InferenceResult(null, emptyList(), "none")
    }

    private fun inferStrictFromJsonLd(doc: Document): Pair<PlaceCategory?, List<String>>? {
        val types = extractAllJsonLdTypes(doc)
        if (types.isEmpty()) return null
        val normalized = types.map { normalizeSchemaType(it) }.filter { it.isNotEmpty() }.distinct()

        var matched: PlaceCategory? = null
        val consumedForCategory = mutableSetOf<String>()

        for (t in normalized) {
            val cat = SCHEMA_TYPE_TO_CATEGORY[t] ?: continue
            when {
                matched == null -> {
                    matched = cat
                    consumedForCategory.add(t)
                }
                matched == cat -> consumedForCategory.add(t)
            }
        }

        if (matched == null) {
            for (t in normalized) {
                val fromLabel = categoryFromExactLabelMatch(t)
                if (fromLabel != null) {
                    matched = fromLabel
                    consumedForCategory.add(t)
                    break
                }
            }
        }

        val tagHints = normalized
            .filter { it !in consumedForCategory }
            .map { humanizeSchemaType(it) }
            .distinct()
            .take(8)

        return matched to tagHints
    }

    private fun categoryFromExactLabelMatch(normalizedType: String): PlaceCategory? {
        val label = normalizedType.trim()
        if (label.isEmpty()) return null
        return PlaceCategory.fromStrictLabel(label)
    }

    private fun humanizeSchemaType(type: String): String {
        val base = type.substringAfterLast('/').substringAfterLast('#')
        if (base.isEmpty()) return type
        return buildString {
            for (i in base.indices) {
                val c = base[i]
                if (i > 0 && c.isUpperCase() && base[i - 1].isLowerCase()) append(' ')
                append(c)
            }
        }
    }

    private fun extractAllJsonLdTypes(doc: Document): List<String> {
        val out = ArrayList<String>()
        val scripts = doc.select("script[type=application/ld+json]")
        for (script in scripts) {
            val jsonText = script.data().trim()
            if (jsonText.isEmpty()) continue
            try {
                val root: Any = when {
                    jsonText.trim().startsWith("[") -> JSONArray(jsonText.trim())
                    else -> JSONObject(jsonText.trim())
                }
                for (obj in collectAllObjects(root)) {
                    out.addAll(extractTypes(obj))
                }
            } catch (e: Exception) {
                Log.d(TAG, "json-ld: block skip ${e.message}")
            }
        }
        return out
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
}
