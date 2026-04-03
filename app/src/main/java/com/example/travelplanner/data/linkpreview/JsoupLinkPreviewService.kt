package com.example.travelplanner.data.linkpreview

import android.util.Log
import com.example.travelplanner.domain.linkpreview.LinkPreviewResult
import com.example.travelplanner.domain.linkpreview.LinkPreviewService
import com.example.travelplanner.util.extractDomain
import com.example.travelplanner.util.normalizeImageUrl
import com.example.travelplanner.util.normalizeUrlForFetch
import com.example.travelplanner.util.resolveAgainstBase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.jsoup.HttpStatusException
import org.jsoup.Jsoup
import org.jsoup.nodes.Document
import org.jsoup.nodes.Element
import java.io.IOException
import java.net.SocketTimeoutException
import java.net.UnknownHostException

class JsoupLinkPreviewService : LinkPreviewService {

    override suspend fun fetchPreview(url: String): LinkPreviewResult = withContext(Dispatchers.IO) {
        val normalized = normalizeUrlForFetch(url)
            ?: return@withContext LinkPreviewResult.Failure("That doesn't look like a valid web address")

        try {
            val doc = Jsoup.connect(normalized)
                .userAgent(USER_AGENT)
                .timeout(TIMEOUT_MS)
                .followRedirects(true)
                .ignoreHttpErrors(false)
                .get()

            val baseUri = doc.baseUri().ifBlank { normalized }

            val ogTitle = ogProperty(doc, "og:title")
            val ogDescription = ogProperty(doc, "og:description")
            val ogSiteName = ogProperty(doc, "og:site_name")
            val ogType = ogProperty(doc, "og:type")

            // OG image: explicit resolution + normalization (never persist raw attr alone).
            val imageUrl = resolveOgImageUrl(doc, baseUri)
                ?: firstNormalizableImage(twitterImageCandidates(doc), baseUri)

            val pageTitle = doc.title().takeIf { it.isNotBlank() }
            val metaDesc = doc.select("meta[name]").firstOrNull { el ->
                el.attr("name").equals("description", ignoreCase = true)
            }?.attr("content")?.trim()

            val canonicalHref = doc.selectFirst("link[rel=canonical]")?.attr("href")?.trim()
            val canonicalAbsolute = resolveAgainstBase(baseUri, canonicalHref)

            val title = listOf(ogTitle, pageTitle).firstOrNull { !it.isNullOrBlank() }?.trim()
            val description = listOf(ogDescription, metaDesc).firstOrNull { !it.isNullOrBlank() }?.trim()
            val siteName = ogSiteName?.trim()

            val domain = extractDomain(canonicalAbsolute ?: baseUri)
                ?: extractDomain(baseUri)

            val locationOutcome = LocationExtractor.extract(doc)
            val loc = locationOutcome.parts
            val previewAddress = loc?.let { parts ->
                buildList {
                    parts.addressLine?.takeIf { it.isNotBlank() }?.let { add(it) }
                    parts.postalCode?.takeIf { it.isNotBlank() }?.let { add(it) }
                }.joinToString(", ").takeIf { it.isNotBlank() }
            }
            if (locationOutcome.strategy != null) {
                Log.d(
                    TAG,
                    "location: strategy=${locationOutcome.strategy} filled=" +
                        "${listOf(previewAddress, loc?.city, loc?.stateOrRegion, loc?.country).any { !it.isNullOrBlank() }}"
                )
            }

            val categoryInference = CategoryInference.infer(
                doc = doc,
                title = title,
                description = description,
                ogType = ogType,
                siteName = siteName
            )
            Log.d(
                TAG,
                "category inference: strategy=${categoryInference.strategy} " +
                    "category=${categoryInference.category} tags=${categoryInference.tags}"
            )

            LinkPreviewResult.Success(
                title = title,
                imageUrl = imageUrl,
                description = description,
                siteName = siteName,
                canonicalUrl = canonicalAbsolute,
                domain = domain,
                address = previewAddress,
                city = loc?.city,
                stateOrRegion = loc?.stateOrRegion,
                country = loc?.country,
                category = categoryInference.category,
                tags = categoryInference.tags
            )
        } catch (e: SocketTimeoutException) {
            LinkPreviewResult.Failure("The request timed out. Try again or check your connection.")
        } catch (e: UnknownHostException) {
            LinkPreviewResult.Failure("Couldn’t reach that site. Check the URL or your connection.")
        } catch (e: HttpStatusException) {
            LinkPreviewResult.Failure(
                when (e.statusCode) {
                    403, 401 -> "This site blocked the request. Try another page or enter details manually."
                    404 -> "That page wasn’t found."
                    in 500..599 -> "The server had a problem. Try again later."
                    else -> "Couldn’t fetch details from that link."
                }
            )
        } catch (e: IOException) {
            LinkPreviewResult.Failure("Couldn’t fetch details from that link.")
        } catch (e: Exception) {
            LinkPreviewResult.Failure("Couldn’t read that page. Try again or enter details manually.")
        }
    }

    private fun ogProperty(doc: Document, name: String): String? =
        doc.getElementsByAttributeValue("property", name).firstOrNull()?.attr("content")?.trim()

    /**
     * Resolves Open Graph image tags in priority order. For each tag, prefers Jsoup
     * [Element.absUrl] against the document base (handles relative and protocol-relative URLs),
     * falls back to raw `content` when needed, then always runs [normalizeImageUrl] before use.
     * Nothing from `og:image` is returned without passing that normalization step.
     */
    private fun resolveOgImageUrl(doc: Document, baseUri: String): String? {
        val propertyKeys = listOf(
            "og:image:secure_url",
            "og:image",
            "og:image:url"
        )
        for (key in propertyKeys) {
            val elements = doc.getElementsByAttributeValue("property", key)
            for (el in elements) {
                val normalized = normalizeMetaImageContent(el, baseUri, source = "property=$key")
                if (normalized != null) return normalized
            }
        }
        for (el in doc.select("meta[name=og:image]")) {
            val normalized = normalizeMetaImageContent(el, baseUri, source = "name=og:image")
            if (normalized != null) return normalized
        }
        return null
    }

    /**
     * Combines Jsoup absolute resolution with app normalization (https upgrade, etc.).
     */
    private fun normalizeMetaImageContent(el: Element, baseUri: String, source: String): String? {
        val abs = el.absUrl("content").trim()
        val raw = el.attr("content").trim()
        val candidates = buildList {
            if (abs.isNotBlank()) add(abs to "absUrl")
            if (raw.isNotEmpty() && raw != abs) add(raw to "raw")
        }

        for ((candidate, kind) in candidates) {
            val normalized = normalizeImageUrl(candidate, baseUri)
            if (normalized != null) {
                Log.d(
                    TAG,
                    "og:image [$source] $kind -> $normalized (input=${candidate.take(100)})"
                )
                return normalized
            }
        }
        Log.d(TAG, "og:image [$source] no usable URL (abs='${abs.take(80)}' raw='${raw.take(80)}')")
        return null
    }

    private fun twitterImageCandidates(doc: Document): List<String> = buildList {
        addAll(metaContentCandidates(doc, "meta[name=twitter:image]"))
        addAll(metaContentCandidates(doc, "meta[property=twitter:image]"))
        addAll(metaContentCandidates(doc, "meta[name=twitter:image:src]"))
    }

    private fun metaContentCandidates(doc: Document, query: String): List<String> = buildList {
        doc.select(query).forEach { el ->
            val abs = el.absUrl("content").trim().takeIf { it.isNotBlank() }
            val raw = el.attr("content").trim()
            if (abs != null) add(abs)
            if (raw.isNotEmpty() && raw != abs) add(raw)
        }
    }

    private fun firstNormalizableImage(candidates: List<String>, baseUri: String): String? {
        for (raw in candidates) {
            val normalized = normalizeImageUrl(raw, baseUri)
            if (normalized != null) {
                Log.d(
                    TAG,
                    "preview image (twitter/fallback): raw=${raw.take(120)} normalized=$normalized"
                )
                return normalized
            }
        }
        Log.d(TAG, "preview image: no usable image from ${candidates.size} candidate(s)")
        return null
    }

    companion object {
        private const val TAG = "LinkPreview"
        private const val USER_AGENT =
            "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) " +
                "Chrome/120.0.0.0 Mobile Safari/537.36 TravelPlanner/1.0"
        private const val TIMEOUT_MS = 12_000
    }
}
