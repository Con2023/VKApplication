package com.example.vkapplication.domain

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
enum class Category {

    @SerialName("Приложения")
    APP,

    @SerialName("Игры")
    GAME,

    @SerialName("Финансы")
    FINANCE,

    @SerialName("Социальные сети")
    SOCIAL,

    @SerialName("Образование")
    EDUCATION,

    @SerialName("Развлечения")
    ENTERTAINMENT,

    @SerialName("Транспорт")
    TRANSPORT,

    @SerialName("Магазин")
    SHOPPING,

    @SerialName("Инструменты")
    TOOLS,

    @SerialName("Еда")
    FOOD,

    @SerialName("Карты")
    MAPS,

    @SerialName("Путешествия")
    TRAVEL,

    @SerialName("Бизнес")
    BUSINESS
}