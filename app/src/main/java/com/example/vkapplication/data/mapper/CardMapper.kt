package com.example.vkapplication.data.mapper

import com.example.vkapplication.data.dto.CardDetailsDto
import com.example.vkapplication.data.dto.CardDto
import com.example.vkapplication.domain.CardApp
import com.example.vkapplication.domain.CardDetails

fun CardDto.toCardAppDomain(): CardApp =
    CardApp(
        id = id,
        name = name,
        description = description,
        category = category,
        iconUrl = iconUrl,
    )

fun CardDetailsDto.toCardDetailsDomain(): CardDetails =
    CardDetails(
        id = id,
        name = name,
        description = description,
        category = category,
        iconUrl = icon,
        developer = developer,
        ageRating = ageRating,
        size = size,
        screenshotUrlList = screenshots,
        isInWishlist = false
    )