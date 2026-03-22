package com.example.vkapplication.domain.repository

import com.example.vkapplication.domain.CardApp

interface CardsRepository {
    suspend fun  getAllCards() : List<CardApp>
}