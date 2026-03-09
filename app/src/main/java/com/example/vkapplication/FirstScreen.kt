package com.example.vkapplication

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.max
import com.example.vkapplication.ui.theme.VKApplicationTheme
import androidx.core.net.toUri

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FirstScreen(
    onNavigateToSecond: (String) -> Unit
) {
    var inputText by remember { mutableStateOf("") }
    val context = LocalContext.current
    var isTouched by remember { mutableStateOf(false) }

    fun showMessage(message: String) {
        Toast.makeText(context, message, Toast.LENGTH_LONG).show()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Первый экран") }
            )
        }
    ) { paddingValues->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top,
        ) {
            OutlinedTextField(
                value = inputText,
                onValueChange = {
                    inputText = it
                    isTouched = true },
                label = { Text("Введите номер телефона:")},
                modifier = Modifier.fillMaxWidth(),
                isError = isTouched && !inputText.any { it.isDigit() },
            )

            if(isTouched && !inputText.any { it.isDigit() }){
                Text(
                    text = "Номер может содержать только цифры",
                    color = MaterialTheme.colorScheme.error
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    if(inputText.isNotBlank() && inputText.all { it.isDigit() }){
                        onNavigateToSecond(inputText)
                    }
                    else{showMessage("Введите правильный номер перед отправкой(только цифры)")}
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = inputText.isNotBlank()
            ) {
                Text("Открыть вторую Activity")
            }

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    if(inputText.isNotBlank() && inputText.all { it.isDigit() }){
                        try {
                            val intent = Intent(Intent.ACTION_DIAL).apply {
                                data = "tel:$inputText".trim().toUri()
                            }
                            context.startActivity(intent)
                        } catch (e: Exception) {
                            showMessage("Не удалось открыть приложение для звонков")
                        }
                    }
                    else{showMessage("Введите правильный номер перед звонком(только цифры)")}
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = inputText.isNotBlank()
            ) {Text("Позвонить другу") }

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    if(inputText.isNotBlank() && inputText.all { it.isDigit() }){
                        try {
                            val intent = Intent(Intent.ACTION_SEND).apply {
                                type = "text/plain"
                                putExtra(Intent.EXTRA_TEXT, inputText)
                            }
                            context.startActivity(
                                Intent.createChooser(intent, "Поделиться через...")
                            )
                        } catch (e: Exception) {
                            showMessage("Не удалось открыть окно для публикации")
                        }
                    }
                    else{showMessage("Введите правильный номер перед звонком(только цифры)")}
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = inputText.isNotBlank()
            ) {Text("Поделиться текстом") }
        }
    }

}

@Preview
@Composable
fun FirstScreenPreview(){
    VKApplicationTheme{
        FirstScreen {

            }
        }
    }