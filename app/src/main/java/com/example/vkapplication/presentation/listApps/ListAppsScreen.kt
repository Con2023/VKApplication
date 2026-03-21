package com.example.vkapplication.presentation.listApps

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.vkapplication.R
import com.example.vkapplication.domain.CardApp
import com.example.vkapplication.domain.Category
import com.example.vkapplication.presentation.common.AppError
import com.example.vkapplication.presentation.common.Event
import com.example.vkapplication.presentation.common.Loading
import com.example.vkapplication.presentation.listApps.ListAppsState
import com.example.vkapplication.presentation.listApps.ListAppsViewModel
import com.example.vkapplication.presentation.listApps.components.ListCardsAppContent
import com.example.vkapplication.ui.theme.VKApplicationTheme
import kotlinx.coroutines.launch
import java.util.UUID


@Composable
fun ListAppsScreen(
    viewModel: ListAppsViewModel,
    onNavigateToAppDetails: (String) -> Unit
) {
    val state by viewModel.state.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        viewModel.events.collect { event ->
            when (event) {
                is Event.NavigateToAppDetails -> {
                    onNavigateToAppDetails(event.appId)
                }
                is Event.UnderDevelopment -> {
                    scope.launch {
                        snackbarHostState.showSnackbar("Функция в разработке")
                    }
                }
                is Event.LogoClick -> {
                    scope.launch {
                        snackbarHostState.showSnackbar("Клик по лого")
                    }
                }
                is Event.ShowError -> {
                    scope.launch {
                        event.message?.let { snackbarHostState.showSnackbar(it) }
                    }
                }

                else -> {}
            }
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        when (state) {
            is ListAppsState.Loading -> {
                Loading(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                )
            }
            is ListAppsState.Error -> {
                AppError(
                    onRefreshClick = { viewModel.loadApps() },
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                )
            }
            is ListAppsState.Content -> {
                val contentState = state as ListAppsState.Content
                ListCardsAppContent(
                    content = contentState,
                    onMenuClick = { viewModel.onMenuClick() },
                    onLogoClick = { viewModel.onLogoClick() },
                    onAppClick = { appId -> viewModel.onAppClick(appId) }
                )
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun ListAppsScreenPreview() {
    VKApplicationTheme {
        val mockCards = listOf(
            CardApp(
                id = UUID.randomUUID().toString(),
                name = "СберБанк Онлайн",
                description = "Больше чем банк",
                category = Category.BUSINESS,
                iconUrl = R.drawable.sberbank_logo_2020_cropped
            ),
            CardApp(
                id = UUID.randomUUID().toString(),
                name = "RuStore",
                description = "Магазин приложений",
                category = Category.BUSINESS,
                iconUrl = R.drawable.rustore_logo
            )
        )

        ListCardsAppContent(
            content = ListAppsState.Content(mockCards),
            onMenuClick = {},
            onAppClick = {},
            onLogoClick = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ListAppsLoadingPreview() {
    VKApplicationTheme {
        Loading(
            modifier = Modifier.fillMaxSize()
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ListAppsErrorPreview() {
    VKApplicationTheme {
        AppError(
            onRefreshClick = {},
            modifier = Modifier.fillMaxSize()
        )
    }
}