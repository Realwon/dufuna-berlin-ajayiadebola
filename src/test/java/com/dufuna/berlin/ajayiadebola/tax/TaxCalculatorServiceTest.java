package com.dufuna.berlin.ajayiadebola.tax;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TaxCalculatorServiceTest {

    private TaxBracketRepository repository;
    private TaxCalculatorService service;

    @BeforeEach
    void setUp() {
        repository = new TaxBracketRepository();

        repository.save(new TaxBracket(
                new BigDecimal("0"),
                new BigDecimal("10000"),
                new BigDecimal("0.10")
        ));

        repository.save(new TaxBracket(
                new BigDecimal("10000"),
                new BigDecimal("20000"),
                new BigDecimal("0.20")
        ));

        service = new TaxCalculatorService(repository);
    }

    @Test
    void shouldCalculateTaxCorrectly() {
        BigDecimal tax = service.calculateTax(new BigDecimal("15000"));

        assertEquals(new BigDecimal("2000.00"), tax);
    }

    @Test
    void shouldRejectNegativeIncome() {
        assertThrows(IllegalArgumentException.class,
                () -> service.calculateTax(new BigDecimal("-100")));
    }
}
