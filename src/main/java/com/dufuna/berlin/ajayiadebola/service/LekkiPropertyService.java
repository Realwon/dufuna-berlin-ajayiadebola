
package com.dufuna.berlin.ajayiadebola.service;

import com.dufuna.berlin.ajayiadebola.model.LekkiProperty;
import java.util.List;

public interface LekkiPropertyService {

    LekkiProperty saveProperty(LekkiProperty property);

    LekkiProperty getProperty(String propertyId);

    List<LekkiProperty> getProperties();
}
