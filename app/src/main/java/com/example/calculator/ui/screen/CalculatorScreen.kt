package com.example.calculator.ui.screen

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.calculator.Arithmetic
import com.example.calculator.CalculatorViewModel
import com.example.calculator.ui.screen.components.ArithmeticButton
import com.example.calculator.ui.screen.components.NumberButton

@Composable
fun CalculatorScreen(modifier: Modifier, viewModel: CalculatorViewModel) {
    val uiState by viewModel.uiState.collectAsState()
    val inputNumber = uiState.inputNumber.toDoubleOrNull() ?:0.0

    Column(modifier = modifier) {
        Info(viewModel)

        Text(
            text = uiState.inputNumber,
            modifier = Modifier.fillMaxWidth()
                .padding(10.dp)
                .border(1.dp, color = androidx.compose.ui.graphics.Color.Black)
        )
        Row {
            Button(
                onClick = {
                    viewModel.onACClick()
                }
            ) {
                Text("AC")
            }
            Button(
                onClick = { viewModel.onPlusMinusClick() }
            ) {
                Text("+/-")
            }
            Button(
                onClick = { viewModel.onBackSpaceClick() }
            ) {
                Text("←")
            }
            ArithmeticButton("÷", inputNumber) {
                viewModel.onArithmeticClick(inputNumber, Arithmetic.Divide)
                }
            }
        Row {
            NumberButton("7") { viewModel.onNumberClick(it) }
            NumberButton("8") { viewModel.onNumberClick(it) }
            NumberButton("9") { viewModel.onNumberClick(it) }
            ArithmeticButton("×", inputNumber) {
                viewModel.onArithmeticClick(inputNumber, Arithmetic.Multiply)
            }
        }
        Row {
            NumberButton("4") { viewModel.onNumberClick(it) }
            NumberButton("5") { viewModel.onNumberClick(it) }
            NumberButton("6") { viewModel.onNumberClick(it) }
            ArithmeticButton("-", inputNumber) {
                viewModel.onArithmeticClick(inputNumber, Arithmetic.Subtract)
            }
        }
        Row {
            NumberButton("1") { viewModel.onNumberClick(it) }
            NumberButton("2") { viewModel.onNumberClick(it) }
            NumberButton("3") { viewModel.onNumberClick(it) }
            ArithmeticButton("+", inputNumber) {
                viewModel.onArithmeticClick(inputNumber,Arithmetic.Add)
            }
        }
        Row {
            NumberButton("00") {
                // 初期値(0)のときに00にならないように実装しています
                viewModel.onNumberClick("0")
                viewModel.onNumberClick("0")
            }
            NumberButton("0") { viewModel.onNumberClick(it) }
            Button(
                onClick = { viewModel.onDotClick() }
            ) {
                Text(".")
            }
            Button(
                onClick = {
                    viewModel.onEqualClick(inputNumber)
                }
            ) {
                Text("=")
            }
        }
    }
}
