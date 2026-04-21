package com.example.vkapplication.presentation.appDetails

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import androidx.lifecycle.viewModelScope
import com.example.vkapplication.presentation.common.Event
import com.example.vkapplication.domain.repository.CardDetailsRepository
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

@HiltViewModel
class AppDetailsViewModel @Inject constructor(
    private val repository: CardDetailsRepository,
) : ViewModel() {

    private val _state = MutableStateFlow<AppDetailsState>(AppDetailsState.Loading)
    val state: StateFlow<AppDetailsState> = _state

    private val _events = Channel<Event>()
    val events = _events.receiveAsFlow()

    private val appId: String = checkNotNull(savedStateHandle["appId"]) {
        "App ID is required"
    }
    private suspend fun loadAppDetails() {
        _state.value = AppDetailsState.Loading
        try {
            val app = repository.getAppDetails(appId)
            if (app != null) {
                _state.value = AppDetailsState.Content(
                    app = app,
                    descriptionCollapsed = true
                )
            } else {
                throw IllegalStateException("Приложение не найдено")
            }
        } catch (e: Exception) {
            _state.value = AppDetailsState.Error
            _events.send(Event.ShowError(e.message))
        }
    }

    init {
        viewModelScope.launch {
            loadAppDetails()
        }
    }

    fun onDescriptionToggle() {
        val currentState = _state.value
        if (currentState is AppDetailsState.Content) {
            _state.value = currentState.copy(
                descriptionCollapsed = !currentState.descriptionCollapsed
            )
        }
    }

    fun onInstallClick() {
        viewModelScope.launch {
            _events.send(Event.UnderDevelopment)
        }
    }

    fun onOpenClick() {
        viewModelScope.launch {
            _events.send(Event.UnderDevelopment)
        }
    }

    fun onBackClick() {
        viewModelScope.launch {
            _events.send(Event.NavigateBack)
        }
    }

    fun refresh() {
        viewModelScope.launch {
            loadAppDetails()
        }
    }
}