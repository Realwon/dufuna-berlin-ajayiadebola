package com.dufuna.berlin.ajayiadebola.service;

import com.dufuna.berlin.ajayiadebola.model.LekkiProperty;
import com.dufuna.berlin.ajayiadebola.lekki.repository.SimpleLekkiPropertyRepository;
import java.util.List;

public class LekkiPropertyServiceImpl implements LekkiPropertyService {

    private final SimpleLekkiPropertyRepository repository;

    public LekkiPropertyServiceImpl(SimpleLekkiPropertyRepository repository) {
        this.repository = repository;
    }

    @Override
    public LekkiProperty saveProperty(LekkiProperty property) {
        repository.save(property);
        return property;
    }

    @Override
    public LekkiProperty getProperty(String propertyId) {
        return repository.findById(propertyId);
    }

    @Override
    public List<LekkiProperty> getProperties() {
        return repository.findAll();
    }
}
