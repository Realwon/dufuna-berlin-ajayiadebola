
        package com.dufuna.berlin.ajayiadebola.service;

import com.dufuna.berlin.ajayiadebola.model.LekkiProperty;
import java.util.ArrayList;
import java.util.List;

public class MockLekkiPropertyService implements LekkiPropertyService {

    @Override
    public LekkiProperty saveProperty(LekkiProperty property) {
        System.out.println("MockLekkiPropertyService.saveProperty called");
        return property;
    }

    @Override
    public LekkiProperty getProperty(String propertyId) {
        System.out.println("MockLekkiPropertyService.getProperty called");
        return null;
    }

    @Override
    public List<LekkiProperty> getProperties() {
        return new ArrayList<>();
    }
}
