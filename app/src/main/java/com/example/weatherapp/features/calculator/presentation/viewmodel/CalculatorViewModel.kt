package com.example.weatherapp.features.calculator.presentation.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.weatherapp.features.calculator.domain.model.CalculatorResult
import com.example.weatherapp.features.calculator.domain.usecase.CalculateExpressionUseCase

class CalculatorViewModel(
    private val calculateExpressionUseCase: CalculateExpressionUseCase
) : ViewModel() {

    private val _calculationResult = MutableLiveData<CalculatorResult>()
    val calculationResult: LiveData<CalculatorResult> = _calculationResult

    private val _currentExpression = MutableLiveData<String>("")
    val currentExpression: LiveData<String> = _currentExpression

    fun calculate() {
        val expression = _currentExpression.value ?: ""
        if (expression.isNotBlank()) {
            val result = calculateExpressionUseCase(expression)
            _calculationResult.value = result
        }
    }

    fun appendToExpression(value: String) {
        val current = _currentExpression.value ?: ""
        _currentExpression.value = current + value
    }

    fun clearExpression() {
        _currentExpression.value = ""
        _calculationResult.value = CalculatorResult()
    }

    fun deleteLast() {
        val current = _currentExpression.value ?: ""
        if (current.isNotEmpty()) {
            _currentExpression.value = current.dropLast(1)
        }
    }
}