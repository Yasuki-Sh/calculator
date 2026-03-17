package com.example.calculator.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun Debug(debug: Boolean, mode: String, number1: Int, number2: Int, displayNumber: String) {
    Column {
        Text("Debug")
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
    }
}