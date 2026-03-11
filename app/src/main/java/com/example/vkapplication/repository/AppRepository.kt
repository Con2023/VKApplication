package com.example.vkapplication.repository

import com.example.vkapplication.domain.CardApp
import com.example.vkapplication.domain.InfoApp
import com.example.vkapplication.domain.WhatNewItem

interface AppRepository {
     fun getAppDetails(appId: String): CardApp?
     fun getAppInfo(): InfoApp
     fun getWhatNew(): WhatNewItem
}