package com.example.calculator.ui.screen

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.example.calculator.domain.Arithmetic
import com.example.calculator.CalculatorViewModel
import com.example.calculator.domain.InputState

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
        Text(if(uiState.state == InputState.Result || uiState.state == InputState.Error) number2.toString() else "")
        Text(if(uiState.state == InputState.Result || uiState.state == InputState.Error) " = " + uiState.result else "")
    }
}