package com.example.vkapplication.data.repository

import com.example.vkapplication.R
import com.example.vkapplication.data.dto.CardDto
import com.example.vkapplication.data.dto.InfoAppDto
import com.example.vkapplication.data.dto.WhatNewItemDto
import com.example.vkapplication.data.mapper.toCardAppDomain
import com.example.vkapplication.data.mapper.toInfoAppDomain
import com.example.vkapplication.data.mapper.toWhatNewItemDtoDomain
import com.example.vkapplication.domain.CardApp
import com.example.vkapplication.domain.InfoApp
import com.example.vkapplication.domain.WhatNewItem
import com.example.vkapplication.domain.repository.AppRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AppRepositoryImpl @Inject constructor() : AppRepository {

    private val appsDto = mapOf(
        "fa2e31b8-1234-4cf7-9914-108a170a1b01" to CardDto(
            id = "fa2e31b8-1234-4cf7-9914-108a170a1b01",
            name = "СберБанк Онлайн",
            description = "СберБанк Онлайн - это мобильное приложение Сбербанка, которое позволяет управлять своими счетами, переводить деньги, оплачивать услуги и многое другое. Приложение имеет интуитивно понятный интерфейс и высокий уровень безопасности. С его помощью вы можете оплачивать коммунальные услуги, штрафы ГИБДД, налоги, мобильную связь, интернет и многое другое. Также доступны переводы между своими счетами и картами, а также переводы другим людям по номеру карты, телефона или через Систему быстрых платежей.",
            category = "FINANCE",
            iconUrl = R.drawable.sberbank_logo_2020_cropped
        ),
        "2" to CardDto(
            id = "2",
            name = "RuStore",
            description = "RuStore - официальный магазин приложений для Android в России. Тысячи приложений, игр и программ для вашего устройства. Все приложения проходят проверку на безопасность и соответствие требованиям законодательства РФ.",
            category = "SHOPPING",
            iconUrl = R.drawable.rustore_logo
        ),
        "3" to CardDto(
            id = "3",
            name = "Яндекс.Браузер",
            description = "Быстрый и безопасный браузер с Алисой внутри. Умная строка ищет не только в интернете, но и на вашем компьютере. Защита от слежки и безопасные пароли. Режим чтения без рекламы.",
            category = "TOOLS",
            iconUrl = R.drawable.yandex_browser_icon
        )
    )

    private val infoDto = InfoAppDto(
        version = "2.3.1",
        size = "45 MB",
        downloads = "1M+",
        rating = "4.5"
    )

    private val whatNewDto = WhatNewItemDto(
        version = "2.3.1",
        changes = listOf(
            "Исправлены ошибки",
            "Улучшена производительность",
            "Добавлены новые функции"
        )
    )

    override suspend fun getAppDetails(appId: String): CardApp? {
        return appsDto[appId]?.toCardAppDomain()
    }

    override suspend fun getAppInfo(): InfoApp {
        return infoDto.toInfoAppDomain()
    }

    override suspend fun getWhatNew(): WhatNewItem {
        return whatNewDto.toWhatNewItemDtoDomain()
    }

}