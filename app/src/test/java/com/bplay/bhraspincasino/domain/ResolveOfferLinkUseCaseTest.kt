package com.bplay.bhraspincasino.domain

import com.bplay.bhraspincasino.core.OfferEndpoint
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class ResolveOfferLinkUseCaseTest {

    private val composer =
        OfferLinkComposer(OfferEndpoint(baseUrl = "https://host.test/path", source = "src"))

    @Test
    fun `link carries the advertising id`() = runTest {
        val resolve = ResolveOfferLinkUseCase(
            advertisingIds = FixedAdvertisingId("aaid-1"),
            composer = composer,
        )

        assertEquals(
            "https://host.test/path?track_sr=src&track_gi=aaid-1",
            resolve(),
        )
    }

    @Test
    fun `unavailable advertising id still produces a link`() = runTest {
        val resolve = ResolveOfferLinkUseCase(
            advertisingIds = FixedAdvertisingId(null),
            composer = composer,
        )

        assertEquals("https://host.test/path?track_sr=src&track_gi=", resolve())
    }

    private class FixedAdvertisingId(private val value: String?) : AdvertisingIdSource {
        override suspend fun advertisingId(): String? = value
    }
}
