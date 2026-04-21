package com.example.vkapplication.presentation.listApps.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.vkapplication.domain.CardApp
import com.example.vkapplication.presentation.listApps.ListAppsState
import com.example.vkapplication.ui.theme.VKApplicationTheme
import java.util.UUID

@Composable
fun ListCardsAppContent(
    content: ListAppsState.Content,
    onMenuClick: () -> Unit,
    onAppClick: (String) -> Unit,
    onLogoClick: () -> Unit
) {
    val appCards = content.appCards

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color(0xFF406fec)
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Toolbar(
                onMenuClick = onMenuClick,
                onLogoClick = onLogoClick,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 24.dp)
            )


            Box(modifier = Modifier
                .clip(RoundedCornerShape(
                    topStart = 15.dp,
                    topEnd = 15.dp
                ))
                .background(MaterialTheme.colorScheme.background)
                .padding(horizontal = 16.dp),
            ){
                CardAppForm(
                    appCards = appCards,
                    onAppClick = onAppClick,
                )
            }
        }

    }

}

@Preview
@Composable
fun ListCardsAppFormContentPreview(){
    VKApplicationTheme{
        val mockCards = listOf(
            CardApp(
                id = UUID.randomUUID().toString(),
                name = "СберБанк Онлайн",
                description = "Больше чем банк",
                category = "Финансы",
                iconUrl = "R.drawable.sberbank_logo_2020_cropped"
            ),
            CardApp(
                id = UUID.randomUUID().toString(),
                name = "RuStore",
                description = "Магазин приложений",
                category = "Финансы",
                iconUrl = "R.drawable.rustore_logo"
            ))
        ListCardsAppContent(
            content = ListAppsState.Content(mockCards),
            onMenuClick = {},
            onAppClick = {},
            onLogoClick = {}
        )
    }
}