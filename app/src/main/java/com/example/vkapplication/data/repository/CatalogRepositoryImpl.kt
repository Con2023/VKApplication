package com.example.vkapplication.data.repository

import android.util.Log
import com.example.vkapplication.data.dto.api.impl.CatalogApiImpl
import com.example.vkapplication.data.mapper.toCardAppDomain
import com.example.vkapplication.domain.CardApp
import com.example.vkapplication.domain.repository.CatalogRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CatalogRepositoryImpl @Inject constructor(
    private val catalogApi: CatalogApiImpl
) : CatalogRepository {

    override suspend fun getAllCards(): List<CardApp> {
        return withContext(Dispatchers.IO) {
            try {
                val cardsDto = catalogApi.getCatalog()
                cardsDto.map { it.toCardAppDomain() }
            } catch (e: Exception) {
                Log.e("CatalogRepository", "Error: ${e.message}", e)
                emptyList()
            }
        }
    }
}