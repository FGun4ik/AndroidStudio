package com.example.weatherapp.features.calculator.domain.repository

import com.example.weatherapp.features.calculator.domain.model.CalculatorResult

interface CalculatorRepository {
    fun calculateExpression(expression: String): CalculatorResult
}