package com.example.vkapplication.presentation.listApps

import androidx.compose.runtime.Immutable
import com.example.vkapplication.domain.CardApp

@Immutable
sealed interface ListAppsState {
    data object Error : ListAppsState
    data object Loading : ListAppsState
    data class Content(
        val appCards: List<CardApp>
    ) : ListAppsState
}