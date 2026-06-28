package com.example.marketplace.helper;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PriceValidatorTest {

    private final PriceValidator validator = new PriceValidator();

    @Test
    void testValidPrice() {
        assertTrue(validator.isValid(10));
    }

    @Test
    void testInvalidPrice() {
        assertFalse(validator.isValid(-5));
    }
}