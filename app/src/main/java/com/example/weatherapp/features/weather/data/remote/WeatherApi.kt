package com.example.weatherapp.features.weather.data.remote

import com.example.weatherapp.features.weather.data.dto.WeatherResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApi {
    @GET("forecast")
    suspend fun getWeatherForecast(
        @Query("lat") lat: Double = 55.7558, // Москва
        @Query("lon") lon: Double = 37.6173,
        @Query("appid") apiKey: String = "0f9b44f617e1ec0f687269d4362351c5",
        @Query("units") units: String = "metric",
        @Query("lang") lang: String = "ru"
    ): WeatherResponseDto
}