package com.example.travelplanner

import com.example.travelplanner.util.extractDomain
import com.example.travelplanner.util.normalizeImageUrl
import org.junit.Assert.assertEquals
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun extractDomain_stripsWww() {
        assertEquals("example.com", extractDomain("https://www.example.com/path"))
    }

    @Test
    fun normalizeImageUrl_httpWithQueryAndParams_upgradesToHttps() {
        val raw =
            "http://thesowsearwi.com/cdn/shop/files/yarn-wall-colorful.jpg?v=1759496480&width=2048"
        val expected =
            "https://thesowsearwi.com/cdn/shop/files/yarn-wall-colorful.jpg?v=1759496480&width=2048"
        assertEquals(expected, normalizeImageUrl(raw, pageUrl = null))
    }

    @Test
    fun normalizeImageUrl_uppercaseHttpScheme_preservesQueryString() {
        val raw =
            "HTTP://thesowsearwi.com/cdn/shop/files/yarn-wall-colorful.jpg?v=1759496480&width=2048"
        val expected =
            "https://thesowsearwi.com/cdn/shop/files/yarn-wall-colorful.jpg?v=1759496480&width=2048"
        assertEquals(expected, normalizeImageUrl(raw, pageUrl = null))
    }
}
