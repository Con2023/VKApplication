package com.example.vkapplication.data.mapper

import com.example.vkapplication.data.dto.CardDetailsDto
import com.example.vkapplication.database.entity.CardDetailsEntity
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CardDetailsEntityMapper @Inject constructor() {

    fun toEntity(dto: CardDetailsDto): CardDetailsEntity {
        return CardDetailsEntity(
            id = dto.id,
            name = dto.name,
            developer = dto.developer,
            category = dto.category,
            ageRating = dto.ageRating,
            size = dto.size,
            iconUrl = dto.icon,
            screenshots = dto.screenshots?.let { Json.encodeToString(it) },
            description = dto.description,
            isInWishlist = false
        )
    }
}