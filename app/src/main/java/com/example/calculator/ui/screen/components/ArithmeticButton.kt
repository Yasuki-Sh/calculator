package com.example.calculator.ui.screen.components

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import java.math.BigDecimal

@Composable
fun ArithmeticButton(
    arithmetic: String,
    numberString: String,
    onClick: (BigDecimal) -> Unit
) {
    val number = numberString.toBigDecimal()
    Button(
        onClick = { onClick(number) },
    ) {
        Text(arithmetic)
    }
}