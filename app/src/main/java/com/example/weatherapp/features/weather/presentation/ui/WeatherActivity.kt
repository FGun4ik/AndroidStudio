package com.example.weatherapp.features.weather.presentation.ui

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.activity.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.weatherapp.databinding.ActivityWeatherBinding
import com.example.weatherapp.features.weather.presentation.adapter.WeatherAdapter
import com.example.weatherapp.features.weather.presentation.viewmodel.WeatherViewModel
import kotlinx.coroutines.launch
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
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = getString(com.example.weatherapp.R.string.weather_title)
    }

    private fun setupRecyclerView() {
        weatherAdapter = WeatherAdapter { weather ->
            // Обработка нажатия на элемент
            WeatherDetailActivity.start(this, weather)
        }

        binding.rvWeather.apply {
            layoutManager = LinearLayoutManager(this@WeatherActivity)
            adapter = weatherAdapter
        }
    }

    private fun setupObservers() {
        lifecycleScope.launch {
            viewModel.weatherList.observe(this@WeatherActivity) { weatherList ->
                weatherList?.let {
                    weatherAdapter.submitList(it)
                }
            }
        }

        lifecycleScope.launch {
            viewModel.isLoading.observe(this@WeatherActivity) { isLoading ->
                binding.progressBar.visibility = if (isLoading) android.view.View.VISIBLE else android.view.View.GONE
            }
        }

        lifecycleScope.launch {
            viewModel.error.observe(this@WeatherActivity) { error ->
                binding.tvError.visibility = if (error != null) android.view.View.VISIBLE else android.view.View.GONE
                binding.tvError.text = error
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}