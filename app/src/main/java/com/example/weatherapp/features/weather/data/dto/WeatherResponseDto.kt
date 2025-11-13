package com.example.weatherapp.features.weather.data.dto

import com.google.gson.annotations.SerializedName

data class WeatherResponseDto(
    @SerializedName("list") val forecast: List<ForecastDto>,
    @SerializedName("city") val city: CityDto
)

data class ForecastDto(
    @SerializedName("dt") val date: Long,
    @SerializedName("main") val main: MainDto,
    @SerializedName("weather") val weather: List<WeatherDto>,
    @SerializedName("wind") val wind: WindDto,
    @SerializedName("dt_txt") val dateText: String
)

data class MainDto(
    @SerializedName("temp") val temperature: Double,
    @SerializedName("feels_like") val feelsLike: Double,
    @SerializedName("pressure") val pressure: Int,
    @SerializedName("humidity") val humidity: Int
)

data class WeatherDto(
    @SerializedName("id") val id: Int,
    @SerializedName("main") val main: String,
    @SerializedName("description") val description: String,
    @SerializedName("icon") val icon: String
)

data class WindDto(
    @SerializedName("speed") val speed: Double
)

data class CityDto(
    @SerializedName("name") val name: String,
    @SerializedName("country") val country: String
)