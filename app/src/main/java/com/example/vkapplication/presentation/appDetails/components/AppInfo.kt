package com.example.vkapplication.presentation.appDetails.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.vkapplication.R
import com.example.vkapplication.domain.InfoApp
import com.example.vkapplication.ui.theme.VKApplicationTheme


@Composable
fun AppInfo(
    infoApp: InfoApp
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            InfoItem(label = "Версия", value = infoApp.version)
            InfoItem(label = "Размер", value = infoApp.size)
            InfoItem(label = "Скачиваний", value = infoApp.downloads)
            InfoItem(label = "Рейтинг", value = infoApp.rating)
        }
    }
}

@Composable
fun InfoItem(
    label: String,
    value: String
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Preview
@Composable
fun InfoItemPreview(){
    VKApplicationTheme {
        InfoItem(
            label = stringResource(R.string.app_info_version),
            value = "4"
        )
    }
}

@Preview
@Composable
fun AppInfoPreview(){
    VKApplicationTheme {
        AppInfo(
            infoApp = InfoApp(
                version = "4.08",
                size = "18T",
                downloads = "300",
                rating = "4.1"
            )
        )
    }
}