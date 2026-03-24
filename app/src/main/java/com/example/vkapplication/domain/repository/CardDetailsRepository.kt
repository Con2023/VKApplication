package com.example.vkapplication.domain.repository

import com.example.vkapplication.domain.CardDetails

interface CardDetailsRepository {
     suspend fun getAppDetails(appId: String): CardDetails?
}