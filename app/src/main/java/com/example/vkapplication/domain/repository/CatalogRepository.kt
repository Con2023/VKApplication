package com.example.vkapplication.domain.repository

import com.example.vkapplication.domain.CardApp

interface CatalogRepository {
    suspend fun  getAllCards() : List<CardApp>
}