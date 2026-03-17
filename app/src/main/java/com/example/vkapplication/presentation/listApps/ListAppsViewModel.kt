package com.example.vkapplication.presentation.listApps

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.vkapplication.R
import com.example.vkapplication.domain.CardApp
import com.example.vkapplication.domain.Category
import com.example.vkapplication.presentation.appDetails.AppDetailsState
import com.example.vkapplication.presentation.common.Event
import com.example.vkapplication.repository.AppRepository
import com.example.vkapplication.repository.CardsRepository
import com.example.vkapplication.repository.impl.CardsRepositoryImpl
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

class ListAppsViewModel(
    private val repository: CardsRepository
) : ViewModel() {

    private val _state = MutableStateFlow<ListAppsState>(ListAppsState.Loading)
    val state = _state.asStateFlow()

    private val _events = Channel<Event>()
    val events = _events.receiveAsFlow()

    init {
        loadApps()
    }
    fun loadApps() {
        viewModelScope.launch {

            _state.value = ListAppsState.Loading

            val app = repository.getAllCards()
            _state.value = ListAppsState.Content(app)
        }
    }

    fun onAppClick(appId: String) {
        viewModelScope.launch {
            _events.send(Event.NavigateToAppDetails(appId))
        }
    }

    fun onMenuClick() {
        viewModelScope.launch {
            _events.send(Event.UnderDevelopment)
        }
    }

    fun onLogoClick() {
        viewModelScope.launch {
            _events.send(Event.LogoClick)
        }
    }
}