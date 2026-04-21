package com.example.vkapplication.data.repository

import android.util.Log
import com.example.vkapplication.data.dto.api.impl.CardApiImpl
import com.example.vkapplication.data.mapper.AppDetailsMapper
import com.example.vkapplication.data.mapper.CardDetailsEntityMapper
import com.example.vkapplication.data.mapper.toCardDetailsDomain
import com.example.vkapplication.database.dao.CardDetailsDao
import com.example.vkapplication.database.entity.CardDetailsEntity
import com.example.vkapplication.domain.CardDetails
import com.example.vkapplication.domain.repository.CardDetailsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CardDetailsRepositoryImpl @Inject constructor(
    private val cardDetailsApi: CardApiImpl,
    private val dao: CardDetailsDao,
    private val appDetailsMapper: AppDetailsMapper,
    private val entityMapper: CardDetailsEntityMapper
) : CardDetailsRepository {

    override fun observeAppDetails(id: String): Flow<CardDetails> {
        return dao.getAppDetails(id)
            .map { entity ->
                if (entity == null) {
                    throw IllegalStateException("No data in DB for id $id")
                } else {
                    appDetailsMapper.toDomain(entity)
                }
            }
    }

    override suspend fun getAppDetails(appId: String): CardDetails? {
        return withContext(Dispatchers.IO) {
            try {
                val entity = dao.getAppDetails(appId).first()
                if (entity != null) {
                    return@withContext appDetailsMapper.toDomain(entity as CardDetailsEntity)
                }

                val dto = cardDetailsApi.getCardDetails(appId)
                if (dto != null) {
                    val newEntity = entityMapper.toEntity(dto)
                    dao.insert(newEntity)
                    return@withContext dto.toCardDetailsDomain()
                } else {
                    return@withContext null
                }
            } catch (e: Exception) {
                Log.e("CardDetailsRepository", "Error: ${e.message}", e)
                return@withContext null
            }
        }

    }
    override suspend fun toggleWishlist(id: String) {
        withContext(Dispatchers.IO) {
            val entity = dao.getAppDetails(id).first()
            entity?.let {
                dao.updateWishlistStatus(id, !it.isInWishlist)
            }
        }
    }
}