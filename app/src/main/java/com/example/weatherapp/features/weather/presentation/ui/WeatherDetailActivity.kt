package com.example.weatherapp.features.weather.presentation.ui

import android.content.Context
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.weatherapp.databinding.ActivityWeatherDetailBinding
import com.example.weatherapp.features.weather.domain.model.Weather

class WeatherDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityWeatherDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWeatherDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        displayWeatherDetails()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Детали погоды"
    }

    private fun displayWeatherDetails() {
        val weather = intent.getSerializableExtra(EXTRA_WEATHER) as? Weather
        weather?.let {
            binding.tvDate.text = it.date
            binding.tvTemperature.text = "${it.temperature}°C"
            binding.tvDescription.text = it.description
            binding.tvFeelsLike.text = "Ощущается как: ${it.feelsLike}°C"
            binding.tvHumidity.text = "Влажность: ${it.humidity}%"
            binding.tvPressure.text = "Давление: ${it.pressure} hPa"
            binding.tvWind.text = "Ветер: ${it.windSpeed} м/с"
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }

    companion object {
        private const val EXTRA_WEATHER = "extra_weather"

        fun start(context: Context, weather: Weather) {
            val intent = Intent(context, WeatherDetailActivity::class.java).apply {
                putExtra(EXTRA_WEATHER, weather)
            }
            context.startActivity(intent)
        }
    }
}