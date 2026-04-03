package com.example.travelplanner.util

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.util.Log
import java.net.MalformedURLException
import java.net.URI
import java.net.URL

private const val URL_TAG = "UrlUtils"

/** Matches a leading `http://` scheme in any letter case; used to upgrade to https without breaking paths or query strings. */
private val LEADING_HTTP_SCHEME = Regex("^http://", RegexOption.IGNORE_CASE)

fun extractDomain(url: String?): String? {
    if (url.isNullOrBlank()) return null
    val trimmed = url.trim()
    val normalized = if (trimmed.startsWith("http://", ignoreCase = true) ||
        trimmed.startsWith("https://", ignoreCase = true)
    ) {
        trimmed
    } else {
        "https://$trimmed"
    }
    return try {
        val host = Uri.parse(normalized).host
        if (host.isNullOrBlank()) null else host.removePrefix("www.")
    } catch (_: Exception) {
        null
    }
}

/**
 * Returns a normalized absolute http(s) URL, or null if the input cannot be used for fetching.
 */
fun normalizeUrlForFetch(input: String): String? {
    val trimmed = input.trim()
    if (trimmed.isEmpty()) return null
    val withScheme = if (
        trimmed.startsWith("http://", ignoreCase = true) ||
        trimmed.startsWith("https://", ignoreCase = true)
    ) {
        trimmed
    } else {
        "https://$trimmed"
    }
    return try {
        val url = URL(withScheme)
        if (url.host.isNullOrBlank()) return null
        url.toString()
    } catch (_: MalformedURLException) {
        null
    }
}

/**
 * Resolves a possibly relative [href] against [baseUrl]. Returns null if resolution fails.
 */
fun resolveAgainstBase(baseUrl: String, href: String?): String? {
    if (href.isNullOrBlank()) return null
    val h = href.trim()
    if (h.startsWith("http://", ignoreCase = true) || h.startsWith("https://", ignoreCase = true)) {
        return h
    }
    if (h.startsWith("//")) {
        return "https:$h"
    }
    return try {
        URI(baseUrl).resolve(h).toString()
    } catch (_: Exception) {
        null
    }
}

/**
 * Normalizes an image URL for loading over HTTPS: trims whitespace, resolves protocol-relative
 * and relative paths against [pageUrl], and upgrades `http://` to `https://` (cleartext is
 * blocked by default on Android).
 *
 * @param pageUrl Base URL of the page that provided this image (e.g. website or canonical URL).
 */
fun normalizeImageUrl(rawUrl: String?, pageUrl: String?): String? {
    if (rawUrl.isNullOrBlank()) return null
    var s = rawUrl.trim()
    if (s.isEmpty()) return null

    if (s.startsWith("//")) {
        s = "https:$s"
    }

    val isAbsolute = s.startsWith("http://", ignoreCase = true) ||
        s.startsWith("https://", ignoreCase = true)

    if (!isAbsolute) {
        val base = pageUrl?.trim()?.takeIf { it.isNotEmpty() } ?: run {
            Log.d(URL_TAG, "normalizeImageUrl: relative URL but no pageUrl: $rawUrl")
            return null
        }
        val normalizedBase = normalizeUrlForFetch(base) ?: base
        s = resolveAgainstBase(normalizedBase, s) ?: run {
            Log.d(URL_TAG, "normalizeImageUrl: could not resolve relative against $normalizedBase: $rawUrl")
            return null
        }
    }

    // Upgrade cleartext http to https; preserve path, query (?v=…&width=…), and fragment intact.
    // Regex replace avoids substring-length mistakes with mixed-case schemes (e.g. HTTP://).
    if (s.startsWith("http://", ignoreCase = true)) {
        s = s.replaceFirst(LEADING_HTTP_SCHEME, "https://")
    }

    return try {
        val url = URL(s)
        if (url.host.isNullOrBlank()) null else url.toString()
    } catch (e: MalformedURLException) {
        Log.d(URL_TAG, "normalizeImageUrl: malformed after normalize: $s (${e.message})")
        null
    }
}

/**
 * Opens an http(s) URL in the user's default browser (or a chooser).
 * [url] may omit the scheme; [normalizeUrlForFetch] is applied first.
 */
fun openUrlInBrowser(context: Context, url: String) {
    val normalized = normalizeUrlForFetch(url) ?: return
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(normalized))
    try {
        context.startActivity(intent)
    } catch (_: ActivityNotFoundException) {
        try {
            context.startActivity(Intent.createChooser(intent, null))
        } catch (_: Exception) {
            // No handler
        }
    }
}
