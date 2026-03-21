package com.example.vkapplication.presentation.appDetails

import com.example.vkapplication.domain.CardApp
import com.example.vkapplication.domain.InfoApp
import com.example.vkapplication.domain.WhatNewItem

sealed class AppDetailsState {
    object Loading : AppDetailsState()
    data class Content(
        val app: CardApp,
        val info: InfoApp,
        val whatNew: WhatNewItem,
        val descriptionCollapsed: Boolean,
        ) : AppDetailsState()
    object Error : AppDetailsState()
}