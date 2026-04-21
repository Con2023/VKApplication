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

    private val appId: String = checkNotNull(savedStateHandle["appId"])

    private val _state = MutableStateFlow<AppDetailsState>(AppDetailsState.Loading)
    val state: StateFlow<AppDetailsState> = _state

    private val _events = Channel<Event>()
    val events = _events.receiveAsFlow()

    init {
        // Загружаем данные один раз (чтобы заполнить БД)
        loadOnce()
        // Подписываемся на обновления из БД (включая изменения wishlist)
        observeAppDetails()
    }

    // Одноразовая загрузка из сети/БД
    private fun loadOnce() {
        viewModelScope.launch {
            try {
                val app = repository.getAppDetails(appId)
                if (app == null) {
                    _state.value = AppDetailsState.Error
                    _events.send(Event.ShowError("Приложение не найдено"))
                }
                // Стейт обновится из observeAppDetails, здесь не трогаем
            } catch (e: Exception) {
                _state.value = AppDetailsState.Error
                _events.send(Event.ShowError(e.message))
            }
        }
    }

    // Подписка на изменения в БД (включая isInWishlist)
    private fun observeAppDetails() {
        viewModelScope.launch {
            repository.observeAppDetails(appId)
                .catch { e ->
                    _state.value = AppDetailsState.Error
                    _events.send(Event.ShowError(e.message))
                }
                .collect { appDetails ->
                    val currentState = _state.value
                    val descriptionCollapsed = if (currentState is AppDetailsState.Content) {
                        currentState.descriptionCollapsed
                    } else {
                        true
                    }
                    _state.value = AppDetailsState.Content(
                        app = appDetails,
                        descriptionCollapsed = descriptionCollapsed
                    )
                }
        }
    }

    // Вызывается при клике на иконку wishlist
    fun toggleWishlist() {
        viewModelScope.launch {
            repository.toggleWishlist(appId)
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