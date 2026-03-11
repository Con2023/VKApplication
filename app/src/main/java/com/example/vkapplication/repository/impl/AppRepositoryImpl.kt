package com.example.vkapplication.repository.impl

import com.example.vkapplication.domain.CardApp
import com.example.vkapplication.domain.InfoApp
import com.example.vkapplication.domain.WhatNewItem
import com.example.vkapplication.mock.MockAppDetailsRepository
import com.example.vkapplication.repository.AppRepository
import kotlinx.coroutines.delay

class AppRepositoryImpl(
    private val dataSource: MockAppDetailsRepository
) : AppRepository {
    override fun getAppDetails(appId: String): CardApp? {
        return dataSource.mockApps[appId]
    }

    override fun getAppInfo(): InfoApp {
        return dataSource.getAppInfo()
    }

    override fun getWhatNew(): WhatNewItem {
        return dataSource.getWhatNew()
    }
}