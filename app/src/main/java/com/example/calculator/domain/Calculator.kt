package com.example.calculator.domain

import java.math.BigDecimal

class Calculator {
    fun calculate(number1: BigDecimal, number2: BigDecimal, arithmetic: Arithmetic): Result<BigDecimal> {
        if(number2 == "0".toBigDecimal() && arithmetic == Arithmetic.Divide)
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