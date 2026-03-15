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

@Composable
fun MainScreen(modifier: Modifier) {
    var displayNumber by remember { mutableStateOf("") }
    var number1 by remember { mutableIntStateOf(0) }
    var number2 by remember { mutableIntStateOf(0) }
    var mode by remember { mutableStateOf("") }

    val debug = true

    Column(modifier = modifier) {
        Text("select mode: $mode")
        if(debug) {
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
        val intDisplayNumber: Int = displayNumber.toIntOrNull() ?:0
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
                    if(displayNumber != "") {
                        number1 = intDisplayNumber
                        displayNumber = ""
                        mode = "÷"
                    }
                }
            ) {
                Text("÷")
            }
        }
        Row{
            Button(
                onClick = { displayNumber += "7" }
            ) {
                Text("7")
            }
            Button(
                onClick = { displayNumber += "8" }
            ) {
                Text("8")
            }
            Button(
                onClick = { displayNumber += "9" }
            ) {
                Text("9")
            }
            Button(
                onClick = {
                    if(displayNumber != "") {
                        number1 = intDisplayNumber
                        displayNumber = ""
                        mode = "×"
                    }
                }
            ) {
                Text("×")
            }
        }
        Row{
            Button(
                onClick = { displayNumber += "4" }
            ) {
                Text("4")
            }
            Button(
                onClick = { displayNumber += "5" }
            ) {
                Text("5")
            }
            Button(
                onClick = { displayNumber += "6" }
            ) {
                Text("6")
            }
            Button(
                onClick = {
                    if(displayNumber != "") {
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
            Button(
                onClick = { displayNumber += "1" }
            ) {
                Text("1")
            }
            Button(
                onClick = { displayNumber += "2" }
            ) {
                Text("2")
            }
            Button(
                onClick = { displayNumber += "3" }
            ) {
                Text("3")
            }
            Button(
                onClick = {
                    if(displayNumber != "") {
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
                onClick = { displayNumber += "00" }
            ) {
                Text("00")
            }
            Button(
                onClick = { displayNumber += "0" }
            ) {
                Text("0")
            }
            Button(
                onClick = { /* TODO */ }
            ) {
                Text(".")
            }
            Button(
                onClick = {
                if(displayNumber != "") {
                    number2 = intDisplayNumber
                    val result: Int = when(mode) {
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
