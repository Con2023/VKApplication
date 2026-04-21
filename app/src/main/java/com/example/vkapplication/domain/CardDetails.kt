package com.example.vkapplication.domain

data class CardDetails(
    val id: String,
    val name: String,
    val developer: String,
    val category: String,
    val ageRating: Int,
    val size: Double,
    val iconUrl: String,
    val screenshotUrlList: List<String>?,
    val description: String,
    val isInWishlist: Boolean = false
)