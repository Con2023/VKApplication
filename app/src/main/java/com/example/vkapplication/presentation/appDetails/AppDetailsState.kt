package com.example.vkapplication.presentation.appDetails

import com.example.vkapplication.domain.CardDetails

sealed class AppDetailsState {
    object Loading : AppDetailsState()
    data class Content(
        val app: CardDetails,
        val descriptionCollapsed: Boolean,
        ) : AppDetailsState()
    object Error : AppDetailsState()
}