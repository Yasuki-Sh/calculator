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
            inputNumber = "",
            arithmetic = null,
            number1 = 0,
            number2 = null,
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
                        inputNumber = "",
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
        val calculator = Calculator()
        if (currentState.state == InputState.InputNumber2) {
            val newResult = calculator.calculate(
                number1 = currentState.number1,
                number2 = number,
                arithmetic = currentState.arithmetic ?: return
            )
            _uiState.value = currentState.copy(
                number2 = number,
                result = newResult,
                state = InputState.InputNumber1,
                inputNumber = newResult.toString()
            )
        }
    }

    fun onNumberClick(number: String) {
        val currentState = _uiState.value
        when (currentState.state) {
            InputState.InputNumber1 -> {
                val newInputNumber = currentState.inputNumber + number
                _uiState.value = currentState.copy(
                    inputNumber = newInputNumber
                )
            }

            InputState.InputNumber2 -> {
                val newInputNumber = currentState.inputNumber + number
                _uiState.value = currentState.copy(
                    inputNumber = newInputNumber,
                )
            }

            // Result実装時、新しい数字を入力したら上書きして表示させる実装をする
        }
    }
}