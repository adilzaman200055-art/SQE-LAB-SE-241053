package com.dsu.sqe;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {

    Calculator calculator = new Calculator();

    @Test
    public void testAdd() {
        assertEquals(8, calculator.add(5, 3));
    }

    @Test
    public void testAddNegative() {
        assertEquals(2, calculator.add(-2, 4));
    }

    @Test
    public void testSubtract() {
        assertEquals(6, calculator.subtract(10, 4));
    }

    @Test
    public void testSubtractNegative() {
        assertEquals(-4, calculator.subtract(3, 7));
    }

    @Test
    public void testMultiply() {
        assertEquals(20, calculator.multiply(4, 5));
    }

    @Test
    public void testMultiplyNegative() {
        assertEquals(-6, calculator.multiply(-3, 2));
    }

    @Test
    public void testDivide() {
        assertEquals(5.0, calculator.divide(10, 2));
    }

    @Test
    public void testDivideByZero() {
        assertThrows(ArithmeticException.class, () -> calculator.divide(10, 0));
    }
}