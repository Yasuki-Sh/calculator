package com.example.calculator

import com.example.calculator.domain.Arithmetic
import com.example.calculator.domain.InputState
import java.math.BigDecimal

data class CalculatorUiState(
    val state: InputState = InputState.InputNumber1,
    val inputNumberString: String = "0",
    val arithmetic: Arithmetic? = null,
    val number1: BigDecimal = BigDecimal.ZERO,
    val number2: BigDecimal = BigDecimal.ZERO,
    val result: BigDecimal = BigDecimal.ZERO,
) {
    val isDecimal: Boolean get() = inputNumberString.contains(".")
    val isMinus: Boolean get() = inputNumberString.startsWith("-")
    val inputNumber: BigDecimal get() = inputNumberString.toBigDecimalOrNull() ?: BigDecimal.ZERO
}
