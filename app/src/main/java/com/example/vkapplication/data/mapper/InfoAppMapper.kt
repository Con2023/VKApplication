package com.example.vkapplication.data.mapper

import com.example.vkapplication.data.dto.InfoAppDto
import com.example.vkapplication.domain.InfoApp

fun InfoAppDto.toInfoAppDomain(): InfoApp =
    InfoApp(
    version = version,
    size = size,
    downloads = downloads,
    rating = rating
)