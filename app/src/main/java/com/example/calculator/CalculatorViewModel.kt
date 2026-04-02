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
            isDecimal = false,
            isMinus = false,
            inputNumber = "0",
            arithmetic = null,
            number1 = 0.0,
            number2 = null,
            result = 0.0,
        )
    }

    fun onArithmeticClick(number: Double, arithmetic: Arithmetic) {
        val currentState = _uiState.value
        when (currentState.state) {
            InputState.InputNumber1 -> {
                _uiState.value = currentState.copy(
                    number1 = number,
                    state = InputState.InputNumber2,
                    isDecimal = false,
                    isMinus = false,
                    inputNumber = "0",
                    arithmetic = arithmetic,
                )
            }

            InputState.InputNumber2 -> {
                val calculator = Calculator()
                val newResult = calculator.calculate(
                    number1 = currentState.number1,
                    number2 = number,
                    arithmetic = currentState.arithmetic ?: return
                )
                val resultValue: Double = newResult.fold(
                    onSuccess = { it },
                    onFailure = { 0.0 }
                )

                _uiState.value = currentState.copy(
                    number1 = resultValue,
                    result = 0.0,
                    state =
                        if (newResult.isSuccess) InputState.InputNumber2
                        else InputState.Error,
                    isDecimal = false,
                    isMinus = false,
                    inputNumber = "0",
                    arithmetic = arithmetic,
                )
            }

            InputState.Result -> {
                _uiState.value = currentState.copy(
                    number1 = currentState.inputNumber.toDouble(),
                    number2 = null,
                    result = 0.0,
                    state = InputState.InputNumber2,
                    isDecimal = false,
                    isMinus = false,
                    inputNumber = "0",
                    arithmetic = arithmetic,
                )
            }

            InputState.Error -> return
        }
    }

    fun onEqualClick(number: Double) {
        val currentState = _uiState.value
        val calculator = Calculator()
        if (currentState.state == InputState.InputNumber2) {
            val newResult = calculator.calculate(
                number1 = currentState.number1,
                number2 = number,
                arithmetic = currentState.arithmetic ?: return,
            )
            val resultValue: Double = newResult.fold(
                onSuccess = { it },
                onFailure = { 0.0 }
            )

            _uiState.value = currentState.copy(
                number2 = number,
                result = resultValue,
                state =
                    if (newResult.isSuccess) InputState.Result
                    else InputState.Error,
                isDecimal = true,
                inputNumber =
                    if (newResult.isSuccess) resultValue.toString()
                    else "未定義"
            )
        }
    }

    fun onNumberClick(number: String) {
        val currentState = _uiState.value
        val newInputNumber =
            if (currentState.inputNumber == "0") number else currentState.inputNumber + number

        when (currentState.state) {
            InputState.InputNumber1 -> {
                _uiState.value = currentState.copy(
                    inputNumber = newInputNumber
                )
            }

            InputState.InputNumber2 -> {
                _uiState.value = currentState.copy(
                    inputNumber = newInputNumber,
                )
            }

            InputState.Result -> {
                _uiState.value = currentState.copy(
                    inputNumber = number,
                    state = InputState.InputNumber1,
                    isDecimal = false,
                    arithmetic = null,
                    number1 = 0.0,
                    number2 = null,
                    result = 0.0,
                )
            }

            InputState.Error -> {
                _uiState.value = currentState.copy(
                    inputNumber = number,
                    state = InputState.InputNumber1,
                    isDecimal = false,
                    arithmetic = null,
                    number1 = 0.0,
                    number2 = null,
                    result = 0.0,
                )
            }
        }
    }

    fun onDotClick() {
        val currentState = _uiState.value
        val newInputNumber = currentState.inputNumber + "."

        if (!currentState.isDecimal) {
            _uiState.value = currentState.copy(
                inputNumber = newInputNumber,
                isDecimal = true
            )
        }
    }

    fun onPlusMinusClick() {
        val currentState = _uiState.value
        val newInputNumber =
            if (currentState.isMinus) {
                currentState.inputNumber.substring(1)
            } else if (currentState.inputNumber != "0") {
                "-" + currentState.inputNumber
            } else return
        if (currentState.state != InputState.Error) {
            when (currentState.isMinus) {
                false -> {
                    _uiState.value = currentState.copy(
                        inputNumber = newInputNumber,
                        isMinus = true,
                    )
                }

                true -> {
                    _uiState.value = currentState.copy(
                        inputNumber = newInputNumber,
                        isMinus = false,
                    )
                }
            }
        }
    }

    fun onBackSpaceClick() {
        val currentState = _uiState.value
        if (currentState.state == InputState.Error) return

        val backSpace = currentState.inputNumber.dropLast(1)

        val newInputNumber = if(backSpace.isEmpty() || backSpace == "-") "0" else backSpace

        _uiState.value = currentState.copy(
            inputNumber = newInputNumber,
            isDecimal = newInputNumber.contains("."),
            isMinus = newInputNumber.startsWith("-"),
        )
    }
}