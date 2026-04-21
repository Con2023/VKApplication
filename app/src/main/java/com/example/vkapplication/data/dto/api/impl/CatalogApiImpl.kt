package com.example.vkapplication.data.dto.api.impl

import com.example.vkapplication.data.dto.CardDto
import com.example.vkapplication.data.dto.api.CatalogApi
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CatalogApiImpl @Inject constructor(
    private val catalogApi: CatalogApi
) {
    suspend fun getCatalog(): List<CardDto> {
        return try {
            catalogApi.getCatalog()
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }
}