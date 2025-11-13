package com.example.weatherapp.core.di

import com.example.weatherapp.features.calculator.data.repository.CalculatorRepositoryImpl
import com.example.weatherapp.features.calculator.domain.repository.CalculatorRepository
import com.example.weatherapp.features.calculator.domain.usecase.CalculateExpressionUseCase
import com.example.weatherapp.features.calculator.presentation.viewmodel.CalculatorViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val calculatorModule = module {


    single<CalculatorRepository> { CalculatorRepositoryImpl() }


    factory { CalculateExpressionUseCase(get()) }


    viewModel { CalculatorViewModel(get()) }
}