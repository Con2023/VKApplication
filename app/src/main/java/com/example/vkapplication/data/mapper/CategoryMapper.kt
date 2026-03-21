package com.example.vkapplication.data.mapper

import com.example.vkapplication.domain.Category

fun String.toCategory(): Category =
    when(this) {
        "Приложения" -> Category.APP
        "Игры" -> Category.GAME
        "Финансы" -> Category.FINANCE
        "Социальные сети" -> Category.SOCIAL
        "Образование" -> Category.EDUCATION
        "Развлечения" -> Category.ENTERTAINMENT
        "Транспорт" -> Category.TRANSPORT
        "Магазин" -> Category.SHOPPING
        "Инструменты" -> Category.TOOLS
        "Еда" -> Category.FOOD
        "Карты" -> Category.MAPS
        "Путешествия" -> Category.TRAVEL
        "Бизнес" -> Category.BUSINESS
        else -> Category.APP
    }

fun Category.toStringCategory(): String =
    when(this) {
        Category.APP -> "Приложения"
        Category.GAME -> "Игры"
        Category.SOCIAL -> "Социальные сети"
        Category.EDUCATION -> "Образование"
        Category.ENTERTAINMENT -> "Развлечения"
        Category.BUSINESS -> "Бизнес"
        Category.FINANCE -> "Финансы"
        Category.TRAVEL -> "Путешествия"
        Category.MAPS -> "Карты"
        Category.FOOD -> "Еда"
        Category.SHOPPING -> "Покупки"
        Category.TRANSPORT -> "Транспорт"
        Category.TOOLS -> "Инструменты"
        else -> "Приложения"
    }