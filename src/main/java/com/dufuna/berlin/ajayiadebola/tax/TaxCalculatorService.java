
package com.dufuna.berlin.ajayiadebola.tax;

import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;

@Service
public class TaxCalculatorService {

    private final TaxBracketRepository repository;

    public TaxCalculatorService(TaxBracketRepository repository) {
        this.repository = repository;
    }

    public BigDecimal calculateTax(BigDecimal income) {

        if (income == null || income.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Income cannot be null or negative");
        }

        List<TaxBracket> brackets = repository.findAll();

        brackets.sort(Comparator.comparing(TaxBracket::getLowerLimit));

        BigDecimal totalTax = BigDecimal.ZERO;

        for (TaxBracket bracket : brackets) {

            if (income.compareTo(bracket.getLowerLimit()) <= 0) {
                continue;
            }

            BigDecimal taxableAmount = income.min(bracket.getUpperLimit())
                    .subtract(bracket.getLowerLimit());

            if (taxableAmount.compareTo(BigDecimal.ZERO) > 0) {
                BigDecimal tax = taxableAmount.multiply(bracket.getTaxRate());
                totalTax = totalTax.add(tax);
            }
        }

        return totalTax;
    }
}
