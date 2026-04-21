package com.example.vkapplication.domain.repository

import com.example.vkapplication.domain.CardDetails
import kotlinx.coroutines.flow.Flow

interface CardDetailsRepository {
     suspend fun getAppDetails(appId: String): CardDetails?

     suspend fun toggleWishlist(id: String)

     fun observeAppDetails(id: String): Flow<CardDetails>
}