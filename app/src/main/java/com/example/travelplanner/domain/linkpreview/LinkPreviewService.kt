package com.example.travelplanner.domain.linkpreview

/**
 * Fetches Open Graph / HTML metadata for a public URL. Implementations may use
 * on-device HTTP + HTML parsing; replaceable for richer providers later.
 */
interface LinkPreviewService {

    suspend fun fetchPreview(url: String): LinkPreviewResult
}

sealed class LinkPreviewResult {
    data class Success(
        val title: String?,
        val imageUrl: String?,
        val description: String?,
        val siteName: String?,
        val canonicalUrl: String?,
        val domain: String?,
        val address: String? = null,
        val city: String? = null,
        val stateOrRegion: String? = null,
        val country: String? = null,
        val category: String? = null,
        val tags: List<String> = emptyList()
    ) : LinkPreviewResult()

    data class Failure(val userMessage: String) : LinkPreviewResult()
}
