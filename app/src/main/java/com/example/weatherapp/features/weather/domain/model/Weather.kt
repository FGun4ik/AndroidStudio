package com.example.weatherapp.features.weather.domain.model

import java.io.Serializable

data class Weather(
    val id: Long,
    val city: String,
    val country: String,
    val temperature: Int,
    val feelsLike: Int,
    val humidity: Int,
    val pressure: Int,
    val windSpeed: Double,
    val description: String,
    val icon: String,
    val date: String,
    val condition: WeatherCondition
) : Serializable

enum class WeatherCondition {
    CLEAR, CLOUDS, RAIN, SNOW, THUNDERSTORM, DRIZZLE, MIST
}