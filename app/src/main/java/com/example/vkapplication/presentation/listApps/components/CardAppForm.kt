package com.example.vkapplication.presentation.listApps.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import coil3.compose.AsyncImage
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.vkapplication.R
import com.example.vkapplication.domain.CardApp
import com.example.vkapplication.domain.Category
import com.example.vkapplication.ui.theme.VKApplicationTheme
import kotlinx.coroutines.flow.Flow
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.draw.shadow
import kotlinx.coroutines.flow.map
import java.util.UUID

@Composable
fun CardAppForm(
    appCards: List<CardApp>,
    onAppClick: (String) -> Unit,
    ) {
    LazyColumn(
        modifier = Modifier.fillMaxSize()
            .padding(vertical = 24.dp)
            .background(MaterialTheme.colorScheme.background),
        verticalArrangement = Arrangement.spacedBy(5.dp)

    ) {
        items(
            items = appCards,
            key = CardApp::id
        ) { card ->
            CardAppItem(
                appCard = card,
                onAppClick = { onAppClick(card.id) }
            )
        }
    }
}

@Composable
fun CardAppItem(
    appCard: CardApp,
    onAppClick: (String) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onAppClick(appCard.id) }
            .shadow(
                elevation = 1.dp,
                shape = RoundedCornerShape(3.dp),
                clip = true,
                ambientColor = Color.Black.copy(alpha = 0.03f),
                spotColor = Color.Black.copy(alpha = 0.05f)
            )
            .padding(3.dp)
            .background(MaterialTheme.colorScheme.background, RoundedCornerShape(8.dp)),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically

    ) {
        Box(
            modifier = Modifier.size(70.dp)
        ) {
            AsyncImage(
                model = appCard.iconUrl,
                contentDescription = "App icon",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(128.dp)
                    .clip(RoundedCornerShape(16.dp)),
            )
        }

        Spacer(modifier = Modifier.width(8.dp))

        Box(
            modifier = Modifier.weight(3f)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = appCard.name,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = appCard.description,
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(modifier = Modifier.height(5.dp))
                Text(
                    text = getCategoryText(appCard.category),
                    style = MaterialTheme.typography.labelMedium,
                    modifier = Modifier.alpha(0.5f)
                )

            }

        }
    }
}

@Composable
private fun getCategoryText(category: Category): String = when (category) {
    Category.APP -> "Приложения"
    Category.GAME -> "Игры"
    Category.SOCIAL -> "Социальные сети"
    Category.EDUCATION -> "Образование"
    Category.ENTERTAINMENT -> "Развлечения"
    Category.BUSINESS -> "Бизнес"
    Category.FINANCE -> "Финансы"
    Category.TRAVEL -> "Путешествия"
    Category.MAPS -> "Карты"
    Category.FOOD -> "Еда"
    Category.SHOPPING -> "Покупки"
    Category.TRANSPORT -> "Транспорт"
    Category.TOOLS -> "Инструменты"
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun CardAppFormPreview() {
    VKApplicationTheme {
        val mockCards = listOf(
            CardApp(
                id = UUID.randomUUID().toString(),
                name = "СберБанк Онлайн",
                description = "Больше чем банк",
                category = Category.FINANCE,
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

        CardAppForm(
            appCards = mockCards,
            onAppClick = { appId ->
                println("Clicked on app: $appId")
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun CardAppItemPreview() {
    VKApplicationTheme {
        CardAppItem(
            appCard = CardApp(
                id = "1",
                name = "СберБанк Онлайн",
                description = "Больше чем банк",
                category = Category.FINANCE,
                iconUrl = R.drawable.sberbank_logo_2020_cropped
            ),
            onAppClick = {}
        )
    }
}