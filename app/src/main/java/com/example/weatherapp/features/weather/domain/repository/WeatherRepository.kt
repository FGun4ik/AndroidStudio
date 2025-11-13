package com.example.weatherapp.features.weather.domain.repository

import com.example.weatherapp.features.weather.domain.model.Weather

interface WeatherRepository {
    suspend fun getWeatherForecast(): List<Weather>
}