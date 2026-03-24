package com.example.calculator

data class CalculatorUiState(
    val state: InputState = InputState.InputNumber1,
    val arithmetic: Arithmetic? = null,
    val number1: Int = 0,
    val result: Int = 0,
)
