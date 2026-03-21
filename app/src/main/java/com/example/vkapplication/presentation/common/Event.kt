package com.example.vkapplication.presentation.common

sealed interface Event {
    data object UnderDevelopment : Event
    data  object LogoClick: Event
    object NavigateBack : Event
    data class ShowError(val message: String?) : Event
    data class NavigateToAppDetails(val appId: String) : Event
}