package com.example.weatherapp.features.calculator.domain.usecase

import com.example.weatherapp.features.calculator.domain.model.CalculatorResult
import com.example.weatherapp.features.calculator.domain.repository.CalculatorRepository

class CalculateExpressionUseCase(
    private val repository: CalculatorRepository
) {
    operator fun invoke(expression: String): CalculatorResult {
        return repository.calculateExpression(expression)
    }
}