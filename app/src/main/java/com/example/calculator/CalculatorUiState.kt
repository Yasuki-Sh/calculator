package com.example.calculator

import java.math.BigDecimal

data class CalculatorUiState(
    val state: InputState = InputState.InputNumber1,
    val inputNumber: String = "0",
    val arithmetic: Arithmetic? = null,
    val number1: BigDecimal = "0".toBigDecimal(),
    val number2: BigDecimal = "0".toBigDecimal(),
    val result: BigDecimal = "0".toBigDecimal(),
) {
    val isDecimal: Boolean get() = inputNumber.contains(".")
    val isMinus: Boolean get() = inputNumber.startsWith("-")
}
