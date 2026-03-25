package com.example.calculator

data class CalculatorUiState(
    val state: InputState = InputState.InputNumber1,
    val inputNumber: String = "",
    val arithmetic: Arithmetic? = null,
    val number1: Int = 0,
    val number2: Int? = null,
    val result: Int = 0,
)
