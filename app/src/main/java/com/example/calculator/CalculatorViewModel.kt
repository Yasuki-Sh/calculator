package com.example.calculator

import androidx.lifecycle.ViewModel
import com.example.calculator.domain.Arithmetic
import com.example.calculator.domain.Calculator
import com.example.calculator.domain.InputState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import java.math.BigDecimal

class CalculatorViewModel: ViewModel() {
    private val _uiState = MutableStateFlow(CalculatorUiState())
    val uiState: StateFlow<CalculatorUiState> = _uiState

    fun onACClick() {
        val currentState = _uiState.value
        _uiState.value = currentState.copy(
            state = InputState.InputNumber1,
            inputNumber = "0",
            arithmetic = null,
            number1 = "0".toBigDecimal(),
            number2 = "0".toBigDecimal(),
            result = "0".toBigDecimal(),
        )
    }

    fun onArithmeticClick(numberString: String, arithmetic: Arithmetic) {
        val currentState = _uiState.value
        when (currentState.state) {
            InputState.InputNumber1 -> {
                val number = numberString.toBigDecimal()
                _uiState.value = currentState.copy(
                    number1 = number,
                    state = InputState.InputNumber2,
                    inputNumber = "0",
                    arithmetic = arithmetic,
                )
            }

            InputState.InputNumber2 -> {
                val number = numberString.toBigDecimal()
                val calculator = Calculator()
                val newResult = calculator.calculate(
                    number1 = currentState.number1,
                    number2 = number,
                    arithmetic = currentState.arithmetic ?: return
                )
                val resultValue: BigDecimal = newResult.fold(
                    onSuccess = { it },
                    onFailure = { "0".toBigDecimal() }
                )

                _uiState.value = currentState.copy(
                    number1 = resultValue,
                    result = "0".toBigDecimal(),
                    state =
                        if (newResult.isSuccess) InputState.InputNumber2
                        else InputState.Error,
                    inputNumber = "0",
                    arithmetic = arithmetic,
                )
            }

            InputState.Result -> {
                _uiState.value = currentState.copy(
                    number1 = currentState.inputNumber.toBigDecimal(),
                    number2 = "0".toBigDecimal(),
                    result = "0".toBigDecimal(),
                    state = InputState.InputNumber2,
                    inputNumber = "0",
                    arithmetic = arithmetic,
                )
            }

            InputState.Error -> return
        }
    }

    fun onEqualClick(numberString: String) {
        val currentState = _uiState.value
        val calculator = Calculator()
        if (currentState.state == InputState.InputNumber2) {
            val number = numberString.toBigDecimal()
            val newResult = calculator.calculate(
                number1 = currentState.number1,
                number2 = number,
                arithmetic = currentState.arithmetic ?: return,
            )
            val resultValue: BigDecimal = newResult.fold(
                onSuccess = { it },
                onFailure = { "0".toBigDecimal() }
            )

            _uiState.value = currentState.copy(
                number2 = number,
                result = resultValue,
                state =
                    if (newResult.isSuccess) InputState.Result
                    else InputState.Error,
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
                    arithmetic = null,
                    number1 = "0".toBigDecimal(),
                    number2 = "0".toBigDecimal(),
                    result = "0".toBigDecimal(),
                )
            }

            InputState.Error -> {
                _uiState.value = currentState.copy(
                    inputNumber = number,
                    state = InputState.InputNumber1,
                    arithmetic = null,
                    number1 = "0".toBigDecimal(),
                    number2 = "0".toBigDecimal(),
                    result = "0".toBigDecimal(),
                )
            }
        }
    }

    fun onDoubleZeroClick() {
        onNumberClick("0")
        onNumberClick("0")
    }

    fun onDotClick() {
        val currentState = _uiState.value
        val newInputNumber = currentState.inputNumber + "."

        if (!currentState.isDecimal) {
            _uiState.value = currentState.copy(
                inputNumber = newInputNumber,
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
            _uiState.value = currentState.copy(
                inputNumber = newInputNumber
            )
        }
    }

    fun onBackSpaceClick() {
        val currentState = _uiState.value
        if (currentState.state == InputState.Error) return

        val backSpace = currentState.inputNumber.dropLast(1)

        val newInputNumber = if(backSpace.isEmpty() || backSpace == "-") "0" else backSpace

        _uiState.value = currentState.copy(
            inputNumber = newInputNumber
        )
    }
}