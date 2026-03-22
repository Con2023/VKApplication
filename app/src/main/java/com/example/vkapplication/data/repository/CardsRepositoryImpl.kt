package com.example.vkapplication.data.repository

import com.example.vkapplication.R
import com.example.vkapplication.data.dto.CardDto
import com.example.vkapplication.data.mapper.toCardAppDomain
import com.example.vkapplication.domain.CardApp
import com.example.vkapplication.domain.repository.CardsRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CardsRepositoryImpl @Inject constructor() : CardsRepository {

    private val cardsDto = listOf(
        CardDto(
            id = "fa2e31b8-1234-4cf7-9914-108a170a1b01",
            name = "СберБанк Онлайн",
            description = "Больше чем банк",
            category = "FINANCE",
            iconUrl = R.drawable.sberbank_logo_2020_cropped
        ),
        CardDto(
            id = "2",
            name = "RuStore",
            description = "Магазин приложений",
            category = "SHOPPING",
            iconUrl = R.drawable.rustore_logo
        ),
        CardDto(
            id = "3",
            name = "Яндекс.Браузер",
            description = "Быстрый и безопасный браузер",
            category = "TOOLS",
            iconUrl = R.drawable.yandex_browser_icon
        )
    )

    override suspend fun getAllCards(): List<CardApp> {
        return cardsDto.map { it.toCardAppDomain() }
    }

}