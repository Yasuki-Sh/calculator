package com.example.calculator

data class CalculatorUiState(
    val state: InputState = InputState.InputNumber1,
    val inputNumber: String = "0",
    val arithmetic: Arithmetic? = null,
    val number1: Double = 0.0,
    val number2: Double? = null,
    val result: Double = 0.0,
) {
    val isDecimal: Boolean get() = inputNumber.contains(".")
    val isMinus: Boolean get() = inputNumber.startsWith("-")
}
