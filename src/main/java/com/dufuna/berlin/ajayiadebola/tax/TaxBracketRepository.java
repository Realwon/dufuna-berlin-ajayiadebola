
package com.dufuna.berlin.ajayiadebola.tax;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class TaxBracketRepository {

    private final List<TaxBracket> taxBrackets = new ArrayList<>();

    public void save(TaxBracket taxBracket) {
        taxBrackets.add(taxBracket);
    }

    public List<TaxBracket> findAll() {
        return new ArrayList<>(taxBrackets);
    }

}
