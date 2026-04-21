package com.example.vkapplication.presentation.appDetails

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.vkapplication.R
import com.example.vkapplication.presentation.appDetails.components.AppDetailsContent
import com.example.vkapplication.presentation.common.AppError
import com.example.vkapplication.presentation.common.Event
import com.example.vkapplication.presentation.common.Loading
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppDetailsScreen(
    appId: String,
    onBackClick: () -> Unit,
    viewModel: AppDetailsViewModel
) {
    val state by viewModel.state.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        viewModel.events.collect { event ->
            when (event) {
                is Event.UnderDevelopment -> {
                    scope.launch {
                        snackbarHostState.showSnackbar("Функция в разработке")
                    }
                }
                is Event.ShowError -> {
                    scope.launch {
                        event.message?.let { snackbarHostState.showSnackbar(it) }
                    }
                }
                is Event.NavigateBack -> {
                    onBackClick()
                }

                else -> {}
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    when (val currentState = state) {
                        is AppDetailsState.Content -> Text(currentState.app.name)
                        else -> Text("Детали приложения")
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.back)
                        )
                    }
                },
                actions = {
                    // Кнопка Wishlist
                    when (val currentState = state) {
                        is AppDetailsState.Content -> {
                            IconButton(onClick = { viewModel.toggleWishlist() }) {
                                Icon(
                                    imageVector = if (currentState.app.isInWishlist) {
                                        Icons.Filled.Favorite
                                    } else {
                                        Icons.Outlined.Favorite
                                    },
                                    contentDescription = if (currentState.app.isInWishlist) {
                                        "Удалить из избранного"
                                    } else {
                                        "Добавить в избранное"
                                    }
                                )
                            }
                        }
                        else -> {}
                    }
                }
            )
        }
    ){ paddingValues ->
        when (val currentState = state) {
            is AppDetailsState.Loading -> {
                Loading(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                )
            }

            is AppDetailsState.Error -> {
                AppError(
                    onRefreshClick = { viewModel.refresh() },
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                )
            }

            is AppDetailsState.Content -> {
                AppDetailsContent(
                    content = currentState,
                    onInstallClick = { viewModel.onInstallClick() },
                    onOpenClick = { viewModel.onOpenClick() },
                    onReadMoreClick = { viewModel.onDescriptionToggle() },
                    modifier = Modifier.padding(paddingValues)
                )
            }
        }
    }
}
