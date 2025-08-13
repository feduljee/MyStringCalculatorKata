package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StringCalculatorTest {

    private final StringCalculator calc = new StringCalculator();

    @Test
    void emptyStringReturnsZero() {
        assertEquals(0, calc.add(""));
    }

    @Test
    void singleNumberReturnsValue() {
        assertEquals(5, calc.add("5"));
    }

    @Test
    void twoNumbersCommaSeparated() {
        assertEquals(8, calc.add("3,5"));
    }

    @Test
    void numbersSeparatedByNewline() {
        assertEquals(6, calc.add("1\n2,3"));
    }

    @Test
    void customDelimiter() {
        assertEquals(3, calc.add("//;\n1;2"));
    }

    @Test
    void negativeNumbersThrowException() {
        Exception ex = assertThrows(IllegalArgumentException.class, () -> {
            calc.add("1,-2,3,-4");
        });
        assertTrue(ex.getMessage().contains("-2"));
        assertTrue(ex.getMessage().contains("-4"));
    }

}