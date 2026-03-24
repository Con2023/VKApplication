package com.example.vkapplication.presentation.appDetails.components

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.vkapplication.domain.CardDetails
import com.example.vkapplication.presentation.appDetails.AppDetailsState
import com.example.vkapplication.ui.theme.VKApplicationTheme
import java.util.UUID

@Composable
fun AppDetailsContent(
    content: AppDetailsState.Content,
    onInstallClick: () -> Unit,
    onOpenClick: () -> Unit,
    onReadMoreClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val app = content.app
    val descriptionCollapsed = content.descriptionCollapsed

    LazyColumn(
        modifier = modifier.fillMaxSize()
    ) {
        item {
            AppHeader(
                app = app,
                onInstallClick = onInstallClick,
                onOpenClick = onOpenClick
            )
        }
        item {
            AppInfoSection(
                developer = app.developer,
                category = app.category,
                ageRating = app.ageRating,
                size = app.size
            )
        }

        item {
            AppDescription(
                description = app.description,
                onReadMoreClick = onReadMoreClick,
                collapsed = descriptionCollapsed
            )
        }
        if (!app.screenshotUrlList.isNullOrEmpty()) {
            item {
                ScreenshotsSection(screenshots = app.screenshotUrlList)
            }
        }
        item {
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Preview
@Composable
fun AppDetailsContentPreview(){
    VKApplicationTheme() {
        val mockCard =
            CardDetails(
                id = UUID.randomUUID().toString(),
                name = "СберБанк Онлайн",
                description = "Больше чем банк",
                category = "Финансы",
                iconUrl = "R.drawable.sberbank_logo_2020_cropped",
                developer = "Имя разработчика",
                ageRating = 12,
                size = 12.3,
                screenshotUrlList = listOf(
                    "https://fastly.picsum.photos/id/238/200/200.jpg?hmac=O4Jc6lqHVfaKVzLf8bWssNTbWzQoaRUC0TDXod9xDdM",
                    "https://fastly.picsum.photos/id/239/200/200.jpg?hmac=8JqlXUpZ9Xy0H6tMK8sCPQAYU9vUn9Qa8Kg-U9h3sCY"
                )
            )
        AppDetailsContent(
            content = AppDetailsState.Content(mockCard,  true),
            onReadMoreClick = {},
            onOpenClick = {},
            onInstallClick = {}
        )
    }
}