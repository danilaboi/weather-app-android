package com.example.weather_app_android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.weather_app_android.ui.WeatherViewModel
// Убедись, что тут импортирована ТВОЯ тема:
import com.example.weather_app_android.ui.theme.WeatherappandroidTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            WeatherappandroidTheme {
                // Главный контейнер
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    WeatherScreen()
                }
            }
        }
    }
}

// Сам экран приложения
@Composable
fun WeatherScreen(viewModel: WeatherViewModel = viewModel()) {
    // Подписываемся на обновления из ViewModel
    val weather by viewModel.weatherState.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    // Переменная для хранения текста, который вводит пользователь
    var cityInput by remember { mutableStateOf("") }

    // Вертикальная колонка для элементов
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Поле ввода
        OutlinedTextField(
            value = cityInput,
            onValueChange = { cityInput = it },
            label = { Text("Введите город (например, Minsk)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Кнопка поиска
        Button(
            onClick = { viewModel.fetchWeather(cityInput) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Узнать погоду")
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Показываем либо загрузку, либо результат
        if (isLoading) {
            CircularProgressIndicator()
        } else {
            weather?.let {
                // Карточка с погодой
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(text = it.city, style = MaterialTheme.typography.headlineMedium)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(text = "${it.temp} °C", style = MaterialTheme.typography.displaySmall)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(text = it.description.replaceFirstChar { char -> char.uppercase() }, style = MaterialTheme.typography.bodyLarge)
                    }
                }
            }
        }
    }
}