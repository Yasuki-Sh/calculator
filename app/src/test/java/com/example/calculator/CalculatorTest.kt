package com.example.calculator

import org.junit.Test
import org.junit.Assert.*
import org.junit.Before

class CalculatorTest {

    private lateinit var calculator: Calculator

    @Before
    fun setup() {
        calculator = Calculator()
    }

    @Test
    fun `足し算が正しく計算される`() {
        val result = calculator.calculate(2.2, 2.0, Arithmetic.Add)

        assertTrue(result.isSuccess)
        assertEquals(4.2, result.getOrThrow(), 0.01)
    }

    @Test
    fun `引き算が正しく計算される`() {
        val result = calculator.calculate(5.0, 2.5, Arithmetic.Subtract)

        assertTrue(result.isSuccess)
        assertEquals(2.5, result.getOrThrow(), 0.01)
    }

    @Test
    fun `掛け算が正しく計算される`() {
        val result = calculator.calculate(2.5, 2.2, Arithmetic.Multiply)

        assertTrue(result.isSuccess)
        assertEquals(5.5, result.getOrThrow(), 0.01)
    }

    @Test
    fun `割り算が正しく計算される`() {
        val result = calculator.calculate(4.8, 2.4, Arithmetic.Divide)

        assertTrue(result.isSuccess)
        assertEquals(2.0, result.getOrThrow(), 0.01)
    }

    @Test
    fun `ゼロ除算の挙動が定義通りである`() {
        val result = calculator.calculate(1.0, 0.0, Arithmetic.Divide)

        assertTrue(result.isFailure)
        assertTrue(result.exceptionOrNull() is ArithmeticException)
    }
}