package com.example.weatherapp.core.di

import com.example.weatherapp.features.weather.data.remote.WeatherApi
import com.example.weatherapp.features.weather.data.repository.WeatherRepositoryImpl
import com.example.weatherapp.features.weather.domain.repository.WeatherRepository
import com.example.weatherapp.features.weather.domain.usecase.GetWeatherUseCase
import com.example.weatherapp.features.weather.presentation.viewmodel.WeatherViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

val weatherModule = module {

    single<WeatherApi> {
        Retrofit.Builder()
            .baseUrl("https://api.openweathermap.org/data/2.5/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(WeatherApi::class.java)
    }


    single<WeatherRepository> {
        WeatherRepositoryImpl(api = get())
    }


    single {
        GetWeatherUseCase(repository = get())
    }


    viewModel {
        WeatherViewModel(getWeatherUseCase = get())
    }
}