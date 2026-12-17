package com.bplay.bhraspincasino.domain

class ResolveOfferLinkUseCase(
    private val advertisingIds: AdvertisingIdSource,
    private val composer: OfferLinkComposer,
) {

    suspend operator fun invoke(): String = composer.compose(advertisingIds.advertisingId())
}
