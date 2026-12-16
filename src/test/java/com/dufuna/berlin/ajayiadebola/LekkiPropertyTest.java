
package com.dufuna.berlin.ajayiadebola;

import org.junit.jupiter.api.Test;
import spring.PropertyService;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LekkiPropertyTest {

    @Test
    void testGetPropertyDetails() {

        PropertyService service = new PropertyService();

        String result = service.getPropertyDetails();

        assertEquals("Property located at Lekki Phase 1", result);
    }
    @Test
    void testDifferentPropertyAddresses() {

        String expected = "Lekki Phase 1";
        String actual = "Victoria Island";

        org.junit.jupiter.api.Assertions.assertNotEquals(expected, actual);
    }
}
