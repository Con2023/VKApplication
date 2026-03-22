package com.example.vkapplication.presentation.appDetails.components

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.vkapplication.R
import com.example.vkapplication.domain.CardApp
import com.example.vkapplication.domain.Category
import com.example.vkapplication.domain.InfoApp
import com.example.vkapplication.domain.WhatNewItem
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
            AppDescription(
                description = app.description,
                onReadMoreClick = onReadMoreClick,
                collapsed = descriptionCollapsed
            )
        }

        item {
            InfoApp(
                version = content.info.version,
                size = content.info.size,
                downloads = content.info.downloads,
                rating = content.info.rating
            )
        }

        item {
                WhatNewItem(
                    version = content.whatNew.version,
                    changes = content.whatNew.changes
                )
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
            CardApp(
                id = UUID.randomUUID().toString(),
                name = "СберБанк Онлайн",
                description = "Больше чем банк",
                category = Category.FINANCE,
                iconUrl = R.drawable.sberbank_logo_2020_cropped
            )
        val mockInfoApp = InfoApp(
            version = "2.3.1",
            size = "45 MB",
            downloads = "1M+",
            rating = "4.5"
                )

        val mockWhatNew = WhatNewItem(
            version = "2.3.0", changes = listOf(
                "Новый дизайн",
                "Улучшена безопасность"
            )
        )
        AppDetailsContent(
            content = AppDetailsState.Content(mockCard, mockInfoApp, mockWhatNew, true),
            onReadMoreClick = {},
            onOpenClick = {},
            onInstallClick = {}
        )
    }
}