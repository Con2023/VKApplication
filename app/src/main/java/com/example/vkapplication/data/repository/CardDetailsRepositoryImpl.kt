package com.example.vkapplication.data.repository

import android.util.Log
import com.example.vkapplication.data.dto.api.impl.CardApiImpl
import com.example.vkapplication.data.mapper.toCardDetailsDomain
import com.example.vkapplication.domain.CardDetails
import com.example.vkapplication.domain.repository.CardDetailsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CardDetailsRepositoryImpl @Inject constructor(
    private val cardDetailsApi: CardApiImpl
) : CardDetailsRepository {

    override suspend fun getAppDetails(appId: String): CardDetails? {
        return withContext(Dispatchers.IO) {
            try {
                val cardDetailsDto = cardDetailsApi.getCardDetails(appId)
                cardDetailsDto?.toCardDetailsDomain()
            } catch (e: Exception) {
                Log.e("CardDetailsRepository", "Error: ${e.message}", e)
                null
            }
        }
    }
}