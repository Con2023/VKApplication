package com.example.vkapplication.data.mapper

import com.example.vkapplication.data.dto.CardDto
import com.example.vkapplication.domain.CardApp
import com.example.vkapplication.domain.Category

fun CardDto.toCardAppDomain(): CardApp =
    CardApp(
        id = id,
        name = name,
        description = description,
        category = Category.valueOf(category),
        iconUrl = iconUrl,
    )