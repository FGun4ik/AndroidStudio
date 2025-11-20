package com.example.weatherapp.features.weather.presentation.ui

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.weatherapp.databinding.ActivityWeatherBinding
import com.example.weatherapp.features.weather.presentation.adapter.WeatherAdapter
import com.example.weatherapp.features.weather.presentation.viewmodel.WeatherViewModel
import org.koin.androidx.viewmodel.ext.android.viewModel

class WeatherActivity : AppCompatActivity() {

    private lateinit var binding: ActivityWeatherBinding
    private val viewModel: WeatherViewModel by viewModel()
    private lateinit var weatherAdapter: WeatherAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWeatherBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupRecyclerView()
        setupObservers()

        viewModel.loadWeather()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = getString(com.example.weatherapp.R.string.weather_title)
    }

    private fun setupRecyclerView() {
        weatherAdapter = WeatherAdapter { weather ->
            WeatherDetailActivity.start(this, weather)
        }

        binding.rvWeather.apply {
            layoutManager = LinearLayoutManager(this@WeatherActivity)
            adapter = weatherAdapter
        }
    }

    private fun setupObservers() {
        viewModel.weatherList.observe(this) { weatherList ->
            weatherList?.let {
                weatherAdapter.submitList(it)
            }
        }

        viewModel.isLoading.observe(this) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }

        viewModel.error.observe(this) { error ->
            if (error != null) {
                binding.tvError.visibility = View.VISIBLE
                binding.tvError.text = error
            } else {
                binding.tvError.visibility = View.GONE
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}