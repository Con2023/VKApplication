package com.example.vkapplication.repository.impl

import com.example.vkapplication.domain.CardApp
import com.example.vkapplication.mock.MockCardsRepository
import com.example.vkapplication.repository.CardsRepository
import kotlinx.coroutines.flow.Flow

class CardsRepositoryImpl(
    private val mock: MockCardsRepository
) : CardsRepository {

    override fun getAllCards(): List<CardApp> {
        return mock.getAllCards()
    }
}