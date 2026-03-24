package com.example.calculator

class Calculator {
    fun calculate(number1: Int, number2: Int, arithmetic: Arithmetic): Int {
        return when (arithmetic) {
            Arithmetic.Add -> number1 + number2
            Arithmetic.Subtract -> number1 - number2
            Arithmetic.Multiply -> number1 * number2
            Arithmetic.Divide -> if (number1 !=0 ) number1 / number2 else 0
        }
    }
}