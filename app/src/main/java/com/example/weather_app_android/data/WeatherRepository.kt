package com.example.weather_app_android.data

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class WeatherRepository(context: Context) {
    private val api = RetrofitClient.api
    private val dbHelper = WeatherDbHelper(context)

    // Твой ключ от OpenWeatherMap (вставь свой из первой лабы)
    private val API_KEY = "2bf8b84d407fdcaf5e98baf3c4e7eb31"

    suspend fun getWeatherForCity(city: String): LocalWeather {
        return withContext(Dispatchers.IO) { // Уводим работу в фоновый поток
            try {
                // 1. Пытаемся сходить в интернет
                val response = api.getCurrentWeather(city, API_KEY)

                // 2. Если получилось, сохраняем в БД (кэшируем)
                val temp = response.mainInfo.temp
                val desc = response.weatherDetails.firstOrNull()?.description ?: "Нет данных"
                dbHelper.saveWeather(city, temp, desc)

                // Возвращаем свежие данные
                LocalWeather(city, temp, desc)
            } catch (e: Exception) {
                // 3. Если нет интернета или ошибка сети, достаем из базы
                dbHelper.getWeather(city) ?: LocalWeather(city, 0.0, "Ошибка сети и нет кэша")
            }
        }
    }
}