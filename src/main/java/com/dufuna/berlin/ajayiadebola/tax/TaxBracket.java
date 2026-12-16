
package com.dufuna.berlin.ajayiadebola.tax;

import java.math.BigDecimal;

public class TaxBracket {

    private BigDecimal lowerLimit;
    private BigDecimal upperLimit;
    private BigDecimal taxRate;

    public TaxBracket(BigDecimal lowerLimit, BigDecimal upperLimit, BigDecimal taxRate) {
        this.lowerLimit = lowerLimit;
        this.upperLimit = upperLimit;
        this.taxRate = taxRate;
    }

    public BigDecimal getLowerLimit() {
        return lowerLimit;
    }

    public BigDecimal getUpperLimit() {
        return upperLimit;
    }

    public BigDecimal getTaxRate() {
        return taxRate;
    }
}
