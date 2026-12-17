package com.bplay.bhraspincasino.domain

import com.bplay.bhraspincasino.core.OfferEndpoint
import org.junit.Assert.assertEquals
import org.junit.Test

class OfferLinkComposerTest {

    private val composer =
        OfferLinkComposer(OfferEndpoint(baseUrl = "https://host.test/path", source = "src"))

    @Test
    fun `link carries the source and advertising id`() {
        val link = composer.compose(advertisingId = "aaid-1")

        assertEquals("https://host.test/path?track_sr=src&track_gi=aaid-1", link)
    }

    @Test
    fun `missing advertising id is sent empty`() {
        val link = composer.compose(advertisingId = null)

        assertEquals("https://host.test/path?track_sr=src&track_gi=", link)
    }

    @Test
    fun `values are url encoded`() {
        val link = composer.compose(advertisingId = "a:b/x+y")

        assertEquals("https://host.test/path?track_sr=src&track_gi=a%3Ab%2Fx%2By", link)
    }
}
