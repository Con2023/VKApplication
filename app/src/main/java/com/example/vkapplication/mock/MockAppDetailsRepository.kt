package com.example.vkapplication.mock

import com.example.vkapplication.R
import com.example.vkapplication.domain.CardApp
import com.example.vkapplication.domain.Category
import com.example.vkapplication.domain.InfoApp
import com.example.vkapplication.domain.WhatNewItem
import com.example.vkapplication.repository.AppRepository

class MockAppDetailsRepository : AppRepository {

    val mockApps = mapOf(
        "fa2e31b8-1234-4cf7-9914-108a170a1b01" to CardApp(
            id = "fa2e31b8-1234-4cf7-9914-108a170a1b01",
            name = "СберБанк Онлайн",
            description = "СберБанк Онлайн - это мобильное приложение Сбербанка, которое позволяет управлять своими счетами, переводить деньги, оплачивать услуги и многое другое. Приложение имеет интуитивно понятный интерфейс и высокий уровень безопасности. С его помощью вы можете оплачивать коммунальные услуги, штрафы ГИБДД, налоги, мобильную связь, интернет и многое другое. Также доступны переводы между своими счетами и картами, а также переводы другим людям по номеру карты, телефона или через Систему быстрых платежей.",
            category = Category.FINANCE,
            iconUrl = R.drawable.sberbank_logo_2020_cropped,
        ),
        "2" to CardApp(
            id = "2",
            name = "RuStore",
            description = "RuStore - официальный магазин приложений для Android в России. Тысячи приложений, игр и программ для вашего устройства. Все приложения проходят проверку на безопасность и соответствие требованиям законодательства РФ.",
            category = Category.SHOPPING,
            iconUrl = R.drawable.rustore_logo,
        ),
        "3" to CardApp(
            id = "3",
            name = "Яндекс.Браузер",
            description = "Быстрый и безопасный браузер с Алисой внутри. Умная строка ищет не только в интернете, но и на вашем компьютере. Защита от слежки и безопасные пароли. Режим чтения без рекламы.",
            category = Category.TOOLS,
            iconUrl = R.drawable.yandex_browser_icon,
        )
    )

    override fun getAppDetails(appId: String): CardApp? {
        return mockApps[appId]
    }

    override fun getAppInfo(): InfoApp {
        return InfoApp(
            version = "2.3.1",
            size = "45 MB",
            downloads = "1M+",
            rating = "4.5"
        )
    }

    override fun getWhatNew(): WhatNewItem =
            WhatNewItem(version = "2.3.1", changes = listOf(
                "Исправлены ошибки",
                "Улучшена производительность",
                "Добавлены новые функции"
            )
        )
}