package com.example.vkapplication.presentation.listApps.components


import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.vkapplication.R
import com.example.vkapplication.ui.theme.VKApplicationTheme

@Composable
fun Toolbar(
    onMenuClick: () -> Unit,
    onLogoClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    Row(
        modifier = modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {

        Row(
            modifier = Modifier
                .weight(1f),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(R.drawable.method_draw_image),
                contentDescription = "RuStoreLogo",
                modifier = Modifier.size(40.dp)
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text(
                text = "RuStore",
                color = MaterialTheme.colorScheme.background,
                style = MaterialTheme.typography.headlineSmall,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.align(Alignment.Bottom)
                    .clickable {

                        onLogoClick(
                        )
                        Log.e("ListApps", "Logo clicked")
                    }
            )
        }

        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(Color(0x8041AAEC))
                .clickable {
                    onMenuClick()
                },
            contentAlignment = Alignment.Center,

        ) {
            Image(
                painter = painterResource(R.drawable.view_cozy_24dp),
                contentDescription = "Open menu",
                modifier = Modifier.size(30.dp)
            )
        }
    }
}


@Preview
@Composable
fun ToolbarPreview(){
    VKApplicationTheme() {
        Toolbar(
            onMenuClick = {},
            onLogoClick = {}
        )
    }
}