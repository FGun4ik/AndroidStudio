package com.example.weatherapp.features.calculator.presentation.ui

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.lifecycle.Observer
import com.example.weatherapp.R
import com.example.weatherapp.databinding.ActivityCalculatorBinding
import com.example.weatherapp.features.calculator.presentation.viewmodel.CalculatorViewModel
import org.koin.androidx.viewmodel.ext.android.viewModel

class CalculatorActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCalculatorBinding
    private val viewModel: CalculatorViewModel by viewModel()

    private lateinit var expressionText: TextView
    private lateinit var resultText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCalculatorBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupViews()
        setupObservers()
    }

    private fun setupToolbar() {
        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = getString(R.string.calculator_title)
        toolbar.setNavigationOnClickListener { onBackPressed() }
    }

    private fun setupViews() {
        expressionText = findViewById(R.id.expressionText)
        resultText = findViewById(R.id.resultText)


        findViewById<Button>(R.id.btn0).setOnClickListener { appendToExpression("0") }
        findViewById<Button>(R.id.btn1).setOnClickListener { appendToExpression("1") }
        findViewById<Button>(R.id.btn2).setOnClickListener { appendToExpression("2") }
        findViewById<Button>(R.id.btn3).setOnClickListener { appendToExpression("3") }
        findViewById<Button>(R.id.btn4).setOnClickListener { appendToExpression("4") }
        findViewById<Button>(R.id.btn5).setOnClickListener { appendToExpression("5") }
        findViewById<Button>(R.id.btn6).setOnClickListener { appendToExpression("6") }
        findViewById<Button>(R.id.btn7).setOnClickListener { appendToExpression("7") }
        findViewById<Button>(R.id.btn8).setOnClickListener { appendToExpression("8") }
        findViewById<Button>(R.id.btn9).setOnClickListener { appendToExpression("9") }


        findViewById<Button>(R.id.btnAdd).setOnClickListener { appendToExpression("+") }
        findViewById<Button>(R.id.btnSubtract).setOnClickListener { appendToExpression("-") }
        findViewById<Button>(R.id.btnMultiply).setOnClickListener { appendToExpression("×") }
        findViewById<Button>(R.id.btnDivide).setOnClickListener { appendToExpression("÷") }
        findViewById<Button>(R.id.btnDecimal).setOnClickListener { appendToExpression(".") }
        findViewById<Button>(R.id.btnPi).setOnClickListener { appendToExpression("π") }


        findViewById<Button>(R.id.btnEquals).setOnClickListener { viewModel.calculate() }
        findViewById<Button>(R.id.btnClear).setOnClickListener { viewModel.clearExpression() }
        findViewById<Button>(R.id.btnDelete).setOnClickListener { viewModel.deleteLast() }
    }

    private fun setupObservers() {
        viewModel.currentExpression.observe(this, Observer { expression ->
            expressionText.text = expression
        })

        viewModel.calculationResult.observe(this, Observer { result ->
            resultText.text = when {
                result.error != null -> result.error
                result.result != null -> result.result.toString()
                else -> ""
            }
        })
    }

    private fun appendToExpression(value: String) {
        viewModel.appendToExpression(value)
    }
}