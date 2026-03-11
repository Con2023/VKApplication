package com.example.vkapplication.presentation.appDetails

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.vkapplication.presentation.common.Event
import com.example.vkapplication.repository.AppRepository
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

class AppDetailsViewModel(
    private val repository: AppRepository
) : ViewModel() {

    private val _state = MutableStateFlow<AppDetailsState>(AppDetailsState.Loading)
    val state: StateFlow<AppDetailsState> = _state

    private val _events = Channel<Event>()
    val events = _events.receiveAsFlow()

    private var currentAppId: String? = null
    private var isDescriptionCollapsed = true

    fun loadAppDetails(appId: String) {
        if (currentAppId == appId && _state.value !is AppDetailsState.Loading) {
            return
        }

        currentAppId = appId
        viewModelScope.launch {
            _state.value = AppDetailsState.Loading

            try {
                val app = repository.getAppDetails(appId)
                val info = repository.getAppInfo()
                val whatNew = repository.getWhatNew()

                if (app != null) {
                    _state.value = AppDetailsState.Content(
                        app = app,
                        info = info,
                        whatNew = whatNew,
                        descriptionCollapsed = isDescriptionCollapsed
                    )
                } else {
                    _state.value = AppDetailsState.Error
                    _events.send(Event.ShowError("Приложение не найдено"))
                }
            } catch (e: Exception) {
                _state.value = AppDetailsState.Error
                _events.send(Event.ShowError("Ошибка загрузки: ${e.message}"))
            }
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
        currentAppId?.let { loadAppDetails(it) }
    }
}