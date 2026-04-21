package com.example.vkapplication.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.vo.Entity

@Entity(tableName = "card_details")
data class CardDetailsEntity(
    @PrimaryKey
    val id: String,
    val name: String,
    val developer: String,
    val category: String,
    val ageRating: Int,
    val size: Double,
    val iconUrl: String,
    val screenshots: String?,
    val description: String,
    val isInWishlist: Boolean = false
)