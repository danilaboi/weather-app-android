package com.example.weather_app_android.data

import com.google.gson.annotations.SerializedName

// Главный ответ от сервера
data class WeatherResponse(
    @SerializedName("name") val cityName: String,
    @SerializedName("main") val mainInfo: MainInfo,
    @SerializedName("weather") val weatherDetails: List<WeatherDetail>
)

// Температура и ощущения
data class MainInfo(
    @SerializedName("temp") val temp: Double,
    @SerializedName("feels_like") val feelsLike: Double,
    @SerializedName("humidity") val humidity: Int
)

// Описание погоды (ясно, облачно и т.д.)
data class WeatherDetail(
    @SerializedName("description") val description: String,
    @SerializedName("icon") val icon: String
)