package com.example.calculator

class Calculator {
    fun calculate(number1: Double, number2: Double, arithmetic: Arithmetic): Double {
        return when (arithmetic) {
            Arithmetic.Add -> number1 + number2
            Arithmetic.Subtract -> number1 - number2
            Arithmetic.Multiply -> number1 * number2
            Arithmetic.Divide -> if (number1 !=0.0 ) number1 / number2 else 0
        } as Double
    }
}