package com.example.weatherapp.features.weather.data.repository

import com.example.weatherapp.features.weather.data.remote.WeatherApi
import com.example.weatherapp.features.weather.domain.model.Weather
import com.example.weatherapp.features.weather.domain.model.WeatherCondition
import com.example.weatherapp.features.weather.domain.repository.WeatherRepository
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class WeatherRepositoryImpl(
    private val api: WeatherApi
) : WeatherRepository {

    override suspend fun getWeatherForecast(): List<Weather> {
        return try {
            val response = api.getWeatherForecast()
            response.forecast.mapIndexed { index, forecast ->
                Weather(
                    id = index.toLong(),
                    city = response.city.name,
                    country = response.city.country,
                    temperature = forecast.main.temperature.toInt(),
                    feelsLike = forecast.main.feelsLike.toInt(),
                    humidity = forecast.main.humidity,
                    pressure = forecast.main.pressure,
                    windSpeed = forecast.wind.speed,
                    description = forecast.weather.firstOrNull()?.description ?: "",
                    icon = forecast.weather.firstOrNull()?.icon ?: "",
                    date = formatDate(forecast.dateText),
                    condition = mapToWeatherCondition(forecast.weather.firstOrNull()?.main ?: "")
                )
            }
        } catch (e: Exception) {
            e.printStackTrace()
            throw e
        }
    }

    private fun formatDate(dateText: String): String {
        return try {
            val inputFormat = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
            val outputFormat = SimpleDateFormat("EEE, MMM d, HH:mm", Locale.getDefault())
            val date = inputFormat.parse(dateText)
            outputFormat.format(date ?: Date())
        } catch (e: Exception) {
            dateText
        }
    }

    private fun mapToWeatherCondition(main: String): WeatherCondition {
        return when (main.lowercase()) {
            "clear" -> WeatherCondition.CLEAR
            "clouds" -> WeatherCondition.CLOUDS
            "rain" -> WeatherCondition.RAIN
            "snow" -> WeatherCondition.SNOW
            "thunderstorm" -> WeatherCondition.THUNDERSTORM
            "drizzle" -> WeatherCondition.DRIZZLE
            "mist", "fog", "haze" -> WeatherCondition.MIST
            else -> WeatherCondition.CLEAR
        }
    }
}