package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    void addsNumbers() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    void subtractsNumbers() {
        assertEquals(3, calc.subtract(7, 4));
    }

    @Test
    void multipliesNumbers() {
        assertEquals(30, calc.multiply(6, 5));
    }

    @Test
    void dividesNumbers() {
        assertEquals(4.5, calc.divide(9, 2));
    }

    @Test
    void divideByZeroThrows() {
        assertThrows(IllegalArgumentException.class, () -> calc.divide(1, 0));
    }
}
