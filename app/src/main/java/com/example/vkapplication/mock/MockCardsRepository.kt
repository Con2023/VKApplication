package com.example.vkapplication.mock

import com.example.vkapplication.domain.CardApp
import com.example.vkapplication.R
import com.example.vkapplication.domain.Category
import com.example.vkapplication.repository.CardsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow


class MockCardsRepository: CardsRepository {

    override fun getAllCards(): List<CardApp> =
            listOf(
                CardApp(
                    id = "fa2e31b8-1234-4cf7-9914-108a170a1b01",
                    name = "СберБанк Онлайн",
                    description = "Больше чем банк",
                    category = Category.FINANCE,
                    iconUrl = R.drawable.sberbank_logo_2020_cropped,
                ),
                CardApp(
                    id = "2",
                    name = "RuStore",
                    description = "Магазин приложений",
                    category = Category.SHOPPING,
                    iconUrl = R.drawable.rustore_logo,
                ),
                CardApp(
                    id = "3",
                    name = "Яндекс.Браузер",
                    description = "Быстрый и безопасный браузер",
                    category = Category.TOOLS,
                    iconUrl = R.drawable.yandex_browser_icon,
                )
            )
}