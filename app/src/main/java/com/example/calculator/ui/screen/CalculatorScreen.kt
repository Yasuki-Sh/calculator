package com.example.calculator.ui.screen

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.calculator.Arithmetic
import com.example.calculator.CalculatorViewModel
import com.example.calculator.ui.screen.components.ArithmeticButton
import com.example.calculator.ui.screen.components.NumberButton

@Composable
fun CalculatorScreen(modifier: Modifier, viewModel: CalculatorViewModel) {
    var displayNumber by remember { mutableStateOf("") }

    Column(modifier = modifier) {
        Info(viewModel)

        val intDisplayNumber: Int = displayNumber.toIntOrNull() ?: 0
        Text(
            "$intDisplayNumber",
            modifier = Modifier.fillMaxWidth()
                .padding(10.dp)
                .border(1.dp, color = androidx.compose.ui.graphics.Color.Black)
        )
        Row {
            Button(
                onClick = {
                    viewModel.onACClick()
                    displayNumber = ""
                }
            ) {
                Text("AC")
            }
            Button(
                onClick = { /* TODO */ }
            ) {
                Text("+/-")
            }
            Button(
                onClick = { /* TODO */ }
            ) {
                Text("%")
            }
            ArithmeticButton("÷", intDisplayNumber) {
                viewModel.onArithmeticClick(intDisplayNumber, Arithmetic.Divide)
                displayNumber = ""
                }
            }
        Row {
            NumberButton("7") { displayNumber += it }
            NumberButton("8") { displayNumber += it }
            NumberButton("9") { displayNumber += it }
            ArithmeticButton("×", intDisplayNumber) {
                viewModel.onArithmeticClick(intDisplayNumber, Arithmetic.Multiply)
                displayNumber = ""
            }
        }
        Row {
            NumberButton("4") { displayNumber += it }
            NumberButton("5") { displayNumber += it }
            NumberButton("6") { displayNumber += it }
            ArithmeticButton("-", intDisplayNumber) {
                viewModel.onArithmeticClick(intDisplayNumber, Arithmetic.Subtract)
                displayNumber = ""
            }
        }
        Row {
            NumberButton("1") { displayNumber += it }
            NumberButton("2") { displayNumber += it }
            NumberButton("3") { displayNumber += it }
            ArithmeticButton("+", intDisplayNumber) {
                viewModel.onArithmeticClick(intDisplayNumber,Arithmetic.Add)
                displayNumber = ""
            }
        }
        Row {
            NumberButton("00") {
                if( displayNumber != "" ) displayNumber += it
            }
            NumberButton("0") {
                if(displayNumber != "" ) displayNumber += it
            }
            Button(
                onClick = { /* TODO */ }
            ) {
                Text(".")
            }
            Button(
                onClick = {
                    viewModel.onEqualClick(intDisplayNumber)
                    displayNumber = viewModel.uiState.value.result.toString()
                }
            ) {
                Text("=")
            }
        }
    }
}
