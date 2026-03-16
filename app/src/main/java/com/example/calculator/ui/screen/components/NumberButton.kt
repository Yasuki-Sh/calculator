package com.example.calculator.ui.screen.components

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun NumberButton(
    number: Int,
    onClick: (Int) -> Unit,
) {
    Button(
        onClick = { onClick(number) },
    ) {
        Text("$number")
    }
}