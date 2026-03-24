package com.example.calculator

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class CalculatorViewModel: ViewModel() {
    private val _uiState = MutableStateFlow(CalculatorUiState())
    val uiState: StateFlow<CalculatorUiState> = _uiState

    fun onACClick() {
        val currentState = _uiState.value
        _uiState.value = currentState.copy(
            state = InputState.InputNumber1,
            arithmetic = null,
            number1 = 0,
            result = 0,
        )
    }

    fun onArithmeticClick(number: Int, arithmetic: Arithmetic) {
        val currentState = _uiState.value
        if (number != 0) {
            when (currentState.state) {
                InputState.InputNumber1 -> {
                    _uiState.value = currentState.copy(
                        number1 = number,
                        state = InputState.InputNumber2,
                        arithmetic = arithmetic,
                    )
                }

                InputState.InputNumber2 -> {
                    onEqualClick(number)
                }
            }
        }
        else return
    }

    fun onEqualClick(number: Int) {
        val currentState = _uiState.value
        if (currentState.state == InputState.InputNumber2) {
            val newResult = when (currentState.arithmetic) {
                Arithmetic.Add -> currentState.number1 + number
                Arithmetic.Subtract -> currentState.number1 - number
                Arithmetic.Multiply -> currentState.number1 * number
                Arithmetic.Divide -> if (number != 0) currentState.number1 / number else 0
                else -> 0
            }
            _uiState.value = currentState.copy(
                result = newResult,
                state = InputState.InputNumber1
            )
        }
    }
}