package com.example.calculator

import com.example.calculator.domain.Arithmetic
import com.example.calculator.domain.Calculator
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
        val result = calculator.calculate("2.2".toBigDecimal(), "2".toBigDecimal(), Arithmetic.Add)

        assertTrue(result.isSuccess)
        assertEquals("4.2".toBigDecimal(), result.getOrThrow().stripTrailingZeros())
    }

    @Test
    fun `引き算が正しく計算される`() {
        val result = calculator.calculate("5".toBigDecimal(), "2.5".toBigDecimal(), Arithmetic.Subtract)

        assertTrue(result.isSuccess)
        assertEquals("2.5".toBigDecimal(), result.getOrThrow().stripTrailingZeros())
    }

    @Test
    fun `掛け算が正しく計算される`() {
        val result = calculator.calculate("2.5".toBigDecimal(),"2.2".toBigDecimal(), Arithmetic.Multiply)

        assertTrue(result.isSuccess)
        assertEquals("5.5".toBigDecimal(), result.getOrThrow().stripTrailingZeros())
    }

    @Test
    fun `割り算が正しく計算される`() {
        val result = calculator.calculate("4.8".toBigDecimal(), "2.4".toBigDecimal(), Arithmetic.Divide)

        assertTrue(result.isSuccess)
        assertEquals("2".toBigDecimal(), result.getOrThrow().stripTrailingZeros())
    }

    @Test
    fun `ゼロ除算の挙動が定義通りである`() {
        val result = calculator.calculate("1".toBigDecimal(), "0".toBigDecimal(), Arithmetic.Divide)

        assertTrue(result.isFailure)
        assertTrue(result.exceptionOrNull() is ArithmeticException)
    }
}