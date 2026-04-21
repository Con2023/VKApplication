package com.example.vkapplication.data.dto.api

import com.example.vkapplication.data.dto.CardDetailsDto
import retrofit2.http.GET
import retrofit2.http.Path

interface CardApi {
    @GET("catalog/{id}")
    suspend fun getCardDetails(@Path("id")id: String): CardDetailsDto?
}