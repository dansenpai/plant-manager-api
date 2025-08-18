package com.draives.energy_plants_manager.service;

import com.draives.energy_plants_manager.dto.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class PlantServiceTest {

    @InjectMocks
    private PlantService plantService;

    private CreatePlantRequest createPlantRequest;

    @BeforeEach
    void setUp() {
        // Arrange - Preparar dados de teste
        createPlantRequest = new CreatePlantRequest();
        createPlantRequest.setEnergyType("solar");
        createPlantRequest.setProjectName("Test Solar Plant");
        createPlantRequest.setOperationType("generation");
        createPlantRequest.setPvsystFileName("test.pvs");

        Location location = new Location();
        location.setState("SP");
        location.setCity("São Paulo");
        location.setLatitude("-23.5505");
        location.setLongitude("-46.6333");
        createPlantRequest.setLocation(location);

        Configuration configuration = new Configuration();
        configuration.setProjectTypology("commercial");
        configuration.setProjectStage("planning");
        configuration.setConnectionType("grid-tied");
        createPlantRequest.setConfiguration(configuration);

        Classification classification = new Classification();
        classification.setClassificationType("renewable");
        createPlantRequest.setClassification(classification);
    }

    @Test
    void createPlant_ShouldReturnPlantResponse_WhenValidRequest() {
        // Act
        PlantResponse result = plantService.createPlant(createPlantRequest);

        // Assert
        assertNotNull(result);
        assertNotNull(result.getId());
        assertEquals("solar", result.getEnergyType());
        assertEquals("Test Solar Plant", result.getProjectName());
        assertEquals("generation", result.getOperationType());
        assertEquals("", result.getPvsystFileUrl());
        assertNotNull(result.getCreatedAt());
        assertNotNull(result.getUpdatedAt());
        
        // Test location conversion
        assertNotNull(result.getLocation());
        assertEquals("SP", result.getLocation().getState());
        assertEquals("São Paulo", result.getLocation().getCity());
        assertEquals(-23.5505, result.getLocation().getLatitude());
        assertEquals(-46.6333, result.getLocation().getLongitude());
        
        // Test configuration
        assertNotNull(result.getConfiguration());
        assertEquals("commercial", result.getConfiguration().getProjectTypology());
        assertEquals("planning", result.getConfiguration().getProjectStage());
        assertEquals("grid-tied", result.getConfiguration().getConnectionType());
        
        // Test classification
        assertNotNull(result.getClassification());
        assertEquals("renewable", result.getClassification().getClassificationType());
    }

    @Test
    void createPlant_ShouldGenerateUniqueIds_WhenCalledMultipleTimes() {
        // Act
        PlantResponse result1 = plantService.createPlant(createPlantRequest);
        PlantResponse result2 = plantService.createPlant(createPlantRequest);

        // Assert
        assertNotNull(result1.getId());
        assertNotNull(result2.getId());
        assertNotEquals(result1.getId(), result2.getId());
    }

    @Test
    void createPlant_ShouldHandleNullLocation_Gracefully() {
        // Arrange
        createPlantRequest.setLocation(null);

        // Act & Assert
        assertThrows(NullPointerException.class, () -> {
            plantService.createPlant(createPlantRequest);
        });
    }
}
