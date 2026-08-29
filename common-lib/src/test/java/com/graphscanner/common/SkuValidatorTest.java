package com.graphscanner.common;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SkuValidatorTest {

    @Test
    void acceptsValidSku() {
        assertTrue(SkuValidator.isValid("ABC-1234"));
    }

    @Test
    void rejectsMalformedSku() {
        assertFalse(SkuValidator.isValid("abc-1234"));
        assertFalse(SkuValidator.isValid("ABC1234"));
        assertFalse(SkuValidator.isValid(null));
    }
}
