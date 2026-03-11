package com.example.vkapplication.domain

data class CardApp(
    val id: String,
    val name: String,
    val description: String,
    val category: Category,
    val iconUrl: Int
)
