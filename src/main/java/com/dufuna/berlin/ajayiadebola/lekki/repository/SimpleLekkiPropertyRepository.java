
package com.dufuna.berlin.ajayiadebola.lekki.repository;

import com.dufuna.berlin.ajayiadebola.model.LekkiProperty;
import java.util.List;

public interface SimpleLekkiPropertyRepository {

    void save(LekkiProperty property);

    LekkiProperty findById(String propertyId);

    List<LekkiProperty> findAll();

    void update(LekkiProperty property);
}
