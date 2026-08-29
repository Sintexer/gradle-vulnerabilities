package com.graphscanner.common;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MoneyTest {

    @Test
    void addsAmountsInSameCurrency() {
        Money a = new Money(new BigDecimal("10.00"), "USD");
        Money b = new Money(new BigDecimal("5.50"), "USD");

        assertEquals(new Money(new BigDecimal("15.50"), "USD"), a.add(b));
    }

    @Test
    void rejectsAddingDifferentCurrencies() {
        Money a = new Money(BigDecimal.TEN, "USD");
        Money b = new Money(BigDecimal.ONE, "EUR");

        assertThrows(IllegalArgumentException.class, () -> a.add(b));
    }
}
