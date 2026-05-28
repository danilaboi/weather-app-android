package com.example.weather_app_android.data

import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApi {
    // Дергаем эндпоинт текущей погоды
    @GET("weather")
    suspend fun getCurrentWeather(
        @Query("q") cityName: String,
        @Query("appid") apiKey: String,
        @Query("units") units: String = "metric", // чтобы темпа была в цельсиях
        @Query("lang") lang: String = "ru" // русский язык описания
    ): WeatherResponse
}