package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TempTest {

    @Test
    public void testCelsiusToFahrenheit() {
        double input = 0;
        double expected = 32;
        double actual = (input * 9 / 5) + 32;
        assertEquals(expected, actual, 0.01);
    }

    @Test
    public void testFahrenheitToCelsius() {
        double input = 212;
        double expected = 100;
        double actual = (input - 32) * 5 / 9;
        assertEquals(expected, actual, 0.01);
    }

    @Test
    public void testKelvinToCelsius() {
        double input = 273.15;
        double expected = 0;
        double actual = input - 273.15;
        assertEquals(expected, actual, 0.01);
    }

    @Test
    public void testCelsiusToKelvin() {
        double input = 100;
        double expected = 373.15;
        double actual = input + 273.15;
        assertEquals(expected, actual, 0.01);
    }
}