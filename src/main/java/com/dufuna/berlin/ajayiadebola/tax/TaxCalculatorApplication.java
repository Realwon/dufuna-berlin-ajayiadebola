
package com.dufuna.berlin.ajayiadebola.tax;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;

@SpringBootApplication
public class TaxCalculatorApplication {

    public static void main(String[] args) {
        SpringApplication.run(TaxCalculatorApplication.class, args);
    }

    @Bean
    CommandLineRunner run(
            TaxBracketRepository repository,
            TaxCalculatorService service) {

        return args -> {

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

            BigDecimal income = new BigDecimal("15000");

            BigDecimal tax = service.calculateTax(income);

            System.out.println("Income: " + income);
            System.out.println("Calculated Tax: " + tax);
        };
    }
}
