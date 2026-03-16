package com.example.calculator.ui.screen

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.calculator.ui.screen.components.NumberButton

@Composable
fun MainScreen(modifier: Modifier) {
    var displayNumber by remember { mutableStateOf("") }
    var number1 by remember { mutableIntStateOf(0) }
    var number2 by remember { mutableIntStateOf(0) }
    var mode by remember { mutableStateOf("") }

    val debug = true

    Column(modifier = modifier) {
        Text("select mode: $mode")
        if (debug) {
            Column {
                Row {
                    Text("number1: $number1")
                    Spacer(Modifier.padding(10.dp))
                    Text("number2: $number2")
                    Spacer(Modifier.padding(10.dp))
                }
                Row {
                    Text("displayNumber: $displayNumber")
                }
            }
        }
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
                    displayNumber = ""
                    number1 = 0
                    number2 = 0
                    mode = ""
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
            Button(
                onClick = {
                    if (displayNumber != "") {
                        number1 = intDisplayNumber
                        displayNumber = ""
                        mode = "÷"
                    }
                }
            ) {
                Text("÷")
            }
        }
        Row {
            NumberButton(7) { displayNumber += "$it" }
            NumberButton(8) { displayNumber += "$it" }
            NumberButton(9) { displayNumber += "$it" }
            Button(
                onClick = {
                    if (displayNumber != "") {
                        number1 = intDisplayNumber
                        displayNumber = ""
                        mode = "×"
                    }
                }
            ) {
                Text("×")
            }
        }
        Row {
            NumberButton(4) { displayNumber += "$it" }
            NumberButton(5) { displayNumber += "$it" }
            NumberButton(6) { displayNumber += "$it" }
            Button(
                onClick = {
                    if (displayNumber != "") {
                        number1 = intDisplayNumber
                        displayNumber = ""
                        mode = "-"
                    }
                }
            ) {
                Text("-")
            }
        }
        Row {
            NumberButton(1) { displayNumber += "$it" }
            NumberButton(2) { displayNumber += "$it" }
            NumberButton(3) { displayNumber += "$it" }
            Button(
                onClick = {
                    if (displayNumber != "") {
                        number1 = intDisplayNumber
                        displayNumber = ""
                        mode = "+"
                    }
                }
            ) {
                Text("+")
            }
        }
        Row {
            Button(
                onClick = {
                    if( displayNumber != "" ) displayNumber += "00"
                }
            ) {
                Text("00")
            }
            NumberButton(0) {
                if(displayNumber != "" ) displayNumber += "$it"
            }
            Button(
                onClick = { /* TODO */ }
            ) {
                Text(".")
            }
            Button(
                onClick = {
                    if (displayNumber != "") {
                        number2 = intDisplayNumber
                        val result: Int = when (mode) {
                            "+" -> number1 + number2
                            "-" -> number1 - number2
                            "×" -> number1 * number2
                            "÷" -> number1 / number2
                            else -> 0
                        }
                        displayNumber = result.toString()
                    }
                }
            ) {
                Text("=")
            }
        }
    }
}
