package com.example.calculator.ui.screen

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.example.calculator.Arithmetic
import com.example.calculator.CalculatorViewModel

@Composable
fun Info(viewModel: CalculatorViewModel) {
    val uiState by viewModel.uiState.collectAsState()
    val number2 = uiState.number2
    val arithmetic = when (uiState.arithmetic) {
        Arithmetic.Add -> "+"
        Arithmetic.Subtract -> "-"
        Arithmetic.Multiply -> "×"
        Arithmetic.Divide -> "÷"
        else -> ""
    }
    Row {
        Text(uiState.number1.toString())
        Text(" $arithmetic ")
        Text(number2?.toString() ?: "")
        Text(if(uiState.result != "0".toBigDecimal()) " = " + uiState.result else "")
    }
}