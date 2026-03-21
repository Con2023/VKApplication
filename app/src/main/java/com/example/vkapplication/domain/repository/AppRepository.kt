package com.example.vkapplication.domain.repository

import com.example.vkapplication.domain.CardApp
import com.example.vkapplication.domain.InfoApp
import com.example.vkapplication.domain.WhatNewItem

interface AppRepository {
     suspend fun getAppDetails(appId: String): CardApp?
     suspend fun getAppInfo(): InfoApp
     suspend fun getWhatNew(): WhatNewItem
}