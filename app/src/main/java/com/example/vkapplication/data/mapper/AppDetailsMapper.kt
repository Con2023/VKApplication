package com.example.vkapplication.data.mapper

import com.example.vkapplication.database.entity.CardDetailsEntity
import com.example.vkapplication.domain.CardDetails
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AppDetailsMapper @Inject constructor() {

    fun toDomain(entity: CardDetailsEntity): CardDetails {
        return CardDetails(
            id = entity.id,
            name = entity.name,
            developer = entity.developer,
            category = entity.category,
            ageRating = entity.ageRating,
            size = entity.size,
            iconUrl = entity.iconUrl,
            screenshotUrlList = entity.screenshots?.let { Json.decodeFromString(it) },
            description = entity.description,
            isInWishlist = entity.isInWishlist
        )
    }
}