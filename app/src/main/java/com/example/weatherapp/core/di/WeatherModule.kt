package com.example.weatherapp.core.di

import com.example.weatherapp.features.weather.data.repository.WeatherRepositoryImpl
import com.example.weatherapp.features.weather.domain.repository.WeatherRepository
import com.example.weatherapp.features.weather.domain.usecase.GetWeatherUseCase
import com.example.weatherapp.features.weather.presentation.viewmodel.WeatherViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val weatherModule = module {


    single<WeatherRepository> { WeatherRepositoryImpl(get()) }


    factory { GetWeatherUseCase(get()) }


    viewModel { WeatherViewModel(get()) }
}