package com.example.weatherapp.features.calculator.data.repository

import com.example.weatherapp.features.calculator.domain.model.CalculatorResult
import com.example.weatherapp.features.calculator.domain.repository.CalculatorRepository
import net.objecthunter.exp4j.ExpressionBuilder

class CalculatorRepositoryImpl : CalculatorRepository {

    override fun calculateExpression(expression: String): CalculatorResult {
        return try {
            if (expression.isBlank()) {
                return CalculatorResult(error = "Пустое выражение")
            }


            val processedExpression = expression
                .replace("×", "*")
                .replace("÷", "/")
                .replace("π", "pi")

            val result = ExpressionBuilder(processedExpression)
                .build()
                .evaluate()

            CalculatorResult(result = result)
        } catch (e: Exception) {
            CalculatorResult(error = "Ошибка вычисления: ${e.message}")
        }
    }
}