package com.example.calculator

class Calculator {
    fun calculate(number1: Double, number2: Double, arithmetic: Arithmetic): Result<Double> {
        if(number2 == 0.0 && arithmetic == Arithmetic.Divide)
            return Result.failure(ArithmeticException("ゼロ除算"))

        val result = when (arithmetic) {
            Arithmetic.Add -> number1 + number2
            Arithmetic.Subtract -> number1 - number2
            Arithmetic.Multiply -> number1 * number2
            Arithmetic.Divide ->  number1 / number2
        }
        return Result.success(result)
    }
}