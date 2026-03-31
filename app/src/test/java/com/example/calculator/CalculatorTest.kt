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
        assertEquals(4.2, calculator.calculate(2.2, 2.0, Arithmetic.Add), 0.01)
    }

    @Test
    fun `引き算が正しく計算される`() {
        assertEquals(2.5, calculator.calculate(5.0, 2.5, Arithmetic.Subtract), 0.01)
    }

    @Test
    fun `掛け算が正しく計算される`() {
        assertEquals(5.5, calculator.calculate(2.5, 2.2, Arithmetic.Multiply), 0.01)
    }

    @Test
    fun `割り算が正しく計算される`() {
        assertEquals(1.0, calculator.calculate(2.4, 2.4, Arithmetic.Divide), 0.01)
    }

    @Test
    fun `ゼロ除算の挙動が定義通りである`() {
        assertEquals(Double.POSITIVE_INFINITY, calculator.calculate(1.0, 0.0, Arithmetic.Divide), 0.01)
    }
}