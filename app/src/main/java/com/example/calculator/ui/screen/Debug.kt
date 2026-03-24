package com.example.calculator.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.example.calculator.CalculatorViewModel

@Composable
fun Info(viewModel: CalculatorViewModel) {
val uiState by viewModel.uiState.collectAsState()
    Column {
        Text("Number1: " + uiState.number1.toString())
        Text("mode: " + uiState.arithmetic)
    }
}