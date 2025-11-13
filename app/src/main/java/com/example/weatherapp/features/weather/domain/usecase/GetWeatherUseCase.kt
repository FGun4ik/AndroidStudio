package com.example.weatherapp.features.weather.domain.usecase

import com.example.weatherapp.features.weather.domain.model.Weather
import com.example.weatherapp.features.weather.domain.repository.WeatherRepository

class GetWeatherUseCase(
    private val repository: WeatherRepository
) {
    suspend operator fun invoke(): List<Weather> {
        return repository.getWeatherForecast()
    }
}