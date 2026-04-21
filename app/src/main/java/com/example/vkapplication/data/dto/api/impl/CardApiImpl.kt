package com.example.vkapplication.data.dto.api.impl

import com.example.vkapplication.data.dto.CardDetailsDto
import com.example.vkapplication.data.dto.api.CardApi
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CardApiImpl @Inject constructor(
    private val cardApi: CardApi
) {
    suspend fun getCardDetails(appId: String): CardDetailsDto? {
            return cardApi.getCardDetails(appId)

    }
}