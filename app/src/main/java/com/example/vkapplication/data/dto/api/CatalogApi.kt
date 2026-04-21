package com.example.vkapplication.data.dto.api

import com.example.vkapplication.data.dto.CardDto
import retrofit2.http.GET

interface CatalogApi {
    @GET("catalog")
    suspend fun getCatalog(): List<CardDto>
}