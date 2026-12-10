
        package com.dufuna.berlin.ajayiadebola.lekki;

import com.dufuna.berlin.ajayiadebola.model.LekkiProperty;
import com.dufuna.berlin.ajayiadebola.service.LekkiPropertyService;
import com.dufuna.berlin.ajayiadebola.service.LekkiPropertyServiceImpl;
import com.dufuna.berlin.ajayiadebola.lekki.repository.SimpleLekkiPropertyRepositoryImpl;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

public class MockLekkiPropertyApp {

    public static void main(String[] args) {

        // Create the repository
        SimpleLekkiPropertyRepositoryImpl repository =
                new SimpleLekkiPropertyRepositoryImpl();

// Create the service
        LekkiPropertyService propertyService =
                new LekkiPropertyServiceImpl(repository);

        // Create multiple properties
        LekkiProperty property1 = createProperty(
                "LP001", "Lekki Phase 1", "Duplex", "Ade");

        LekkiProperty property2 = createProperty(
                "LP002", "Victoria Island", "Apartment", "John");

        LekkiProperty property3 = createProperty(
                "LP003", "Ikoyi", "Detached House", "Mary");

        List<LekkiProperty> properties =
                Arrays.asList(property1, property2, property3);

        // Save all properties using a for-loop
        for (LekkiProperty property : properties) {
            propertyService.saveProperty(property);
            System.out.println("Saved: " + property.getPropertyId());
        }
// Update an existing property
        property2.setAddress("Victoria Island, Lagos");
        repository.update(property2);

        System.out.println("\nUpdated property:");
        System.out.println(propertyService.getProperty("LP002"));
        // Retrieve one property by ID
        System.out.println("\nRetrieving property LP002:");
        System.out.println(propertyService.getProperty("LP002"));

        // Retrieve and display all properties
        System.out.println("\nAll saved properties:");
        for (LekkiProperty property : propertyService.getProperties()) {
            System.out.println(property);
        }
    }

    private static LekkiProperty createProperty(
            String id, String address, String type, String owner) {

        LekkiProperty property = new LekkiProperty();

        property.setPropertyId(id);
        property.setAddress(address);
        property.setType(type);
        property.setOwner(owner);
        property.setNumberOfBedrooms(3);
        property.setNumberOfSittingRooms(1);
        property.setNumberOfKitchens(1);
        property.setNumberOfBathrooms(3);
        property.setNumberOfToilets(3);
        property.setDescription("A beautiful property in " + address);
        property.setValidFrom(LocalDate.now());
        property.setValidTo(LocalDate.now().plusYears(1));

        return property;
    }
}
