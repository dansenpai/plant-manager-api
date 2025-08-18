package com.draives.energy_plants_manager.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LocationTest {

    @Test
    void toLocationResponse_ShouldConvertCorrectly_WhenValidData() {
        // Arrange
        Location location = new Location();
        location.setState("SP");
        location.setCity("São Paulo");
        location.setLatitude("-23.5505");
        location.setLongitude("-46.6333");

        // Act
        LocationResponse result = location.toLocationResponse();

        // Assert
        assertNotNull(result);
        assertEquals("SP", result.getState());
        assertEquals("São Paulo", result.getCity());
        assertEquals(-23.5505, result.getLatitude());
        assertEquals(-46.6333, result.getLongitude());
    }

    @Test
    void toLocationResponse_ShouldThrowException_WhenInvalidLatitude() {
        // Arrange
        Location location = new Location();
        location.setState("SP");
        location.setCity("São Paulo");
        location.setLatitude("invalid");
        location.setLongitude("-46.6333");

        // Act & Assert
        assertThrows(NumberFormatException.class, () -> {
            location.toLocationResponse();
        });
    }

    @Test
    void toLocationResponse_ShouldThrowException_WhenInvalidLongitude() {
        // Arrange
        Location location = new Location();
        location.setState("SP");
        location.setCity("São Paulo");
        location.setLatitude("-23.5505");
        location.setLongitude("invalid");

        // Act & Assert
        assertThrows(NumberFormatException.class, () -> {
            location.toLocationResponse();
        });
    }

    @Test
    void gettersAndSetters_ShouldWorkCorrectly() {
        // Arrange
        Location location = new Location();

        // Act
        location.setState("RJ");
        location.setCity("Rio de Janeiro");
        location.setLatitude("-22.9068");
        location.setLongitude("-43.1729");

        // Assert
        assertEquals("RJ", location.getState());
        assertEquals("Rio de Janeiro", location.getCity());
        assertEquals("-22.9068", location.getLatitude());
        assertEquals("-43.1729", location.getLongitude());
    }
}
