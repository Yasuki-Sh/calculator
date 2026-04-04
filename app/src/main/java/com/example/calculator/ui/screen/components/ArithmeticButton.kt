package com.example.calculator.ui.screen.components

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun ArithmeticButton(
    arithmetic: String,
    onClick: () -> Unit
) {
    Button(
        onClick = { onClick() }
    ) {
        Text(arithmetic)
    }
}