package com.bplay.bhraspincasino.domain

import com.bplay.bhraspincasino.core.OfferEndpoint
import org.junit.Assert.assertEquals
import org.junit.Test

class OfferLinkComposerTest {

    private val composer =
        OfferLinkComposer(OfferEndpoint(baseUrl = "https://host.test/path", source = "src"))

    @Test
    fun `link carries the source, advertising id and push token`() {
        val link = composer.compose(advertisingId = "aaid-1", pushToken = "token-1")

        assertEquals("https://host.test/path?track_sr=src&track_gi=aaid-1&track_ph=token-1", link)
    }

    @Test
    fun `missing ids are sent empty and values are url encoded`() {
        val link =
            composer.compose(advertisingId = null, pushToken = "abc:APA91/x+y")

        assertEquals(
            "https://host.test/path?track_sr=src&track_gi=&track_ph=abc%3AAPA91%2Fx%2By",
            link
        )
    }
}
