package com.example.vkapplication.repository

import com.example.vkapplication.domain.CardApp
import kotlinx.coroutines.flow.Flow

interface CardsRepository {
    fun  getAllCards() : List<CardApp>
}