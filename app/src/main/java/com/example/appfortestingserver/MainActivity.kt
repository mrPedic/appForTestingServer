package com.example.appfortestingserver

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.appfortestingserver.GistFetcher
import com.example.appfortestingserver.RetrofitFactory
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PingScreen()
        }
    }
}

@Composable
fun PingScreen() {
    var result by remember { mutableStateOf("Нажмите кнопку") }
    var isLoading by remember { mutableStateOf(false) }
    val coroutineScope = rememberCoroutineScope()

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = result)
            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    isLoading = true
                    coroutineScope.launch (Dispatchers.IO) {
                        try {
                            // Выполняем сетевой запрос в IO контексте
                            val baseUrl = withContext(Dispatchers.IO) { GistFetcher.fetchBaseUrl() }
                            if (baseUrl == null) {
                                result = "Не удалось получить адрес сервера"
                            } else {
                                val response = withContext(Dispatchers.IO) {
                                    val service = RetrofitFactory.create(baseUrl)
                                    service.ping()
                                }
                                result = "Ответ: $response"
                            }
                        } catch (e: Exception) {
                            result = "Ошибка: ${e.message}"
                        } finally {
                            isLoading = false
                        }
                    }
                },
                enabled = !isLoading
            ) {
                Text("Проверить соединение")
            }
        }
    }
}
