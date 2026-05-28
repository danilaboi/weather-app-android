package com.example.weather_app_android.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.weather_app_android.data.LocalWeather
import com.example.weather_app_android.data.WeatherRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class WeatherViewModel(application: Application) : AndroidViewModel(application) {
    // Подключаем наш репозиторий
    private val repository = WeatherRepository(application)

    // Состояние для погоды (чтобы Compose понимал, когда перерисовывать экран)
    private val _weatherState = MutableStateFlow<LocalWeather?>(null)
    val weatherState: StateFlow<LocalWeather?> = _weatherState

    // Состояние загрузки (чтобы показывать крутилку)
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    // Функция, которую будет вызывать кнопка на экране
    fun fetchWeather(city: String) {
        if (city.isBlank()) return

        viewModelScope.launch {
            _isLoading.value = true
            val result = repository.getWeatherForCity(city)
            _weatherState.value = result
            _isLoading.value = false
        }
    }
}