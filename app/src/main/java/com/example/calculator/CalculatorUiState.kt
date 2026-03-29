package com.example.calculator

data class CalculatorUiState(
    val state: InputState = InputState.InputNumber1,
    val isDecimal: Boolean = false,
    val isMinus: Boolean = false,
    val inputNumber: String = "0",
    val arithmetic: Arithmetic? = null,
    val number1: Double = 0.0,
    val number2: Double? = null,
    val result: Double = 0.0,
)
