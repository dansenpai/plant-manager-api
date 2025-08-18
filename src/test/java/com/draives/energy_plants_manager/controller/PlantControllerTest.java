package com.draives.energy_plants_manager.controller;

import com.draives.energy_plants_manager.dto.*;
import com.draives.energy_plants_manager.service.PlantService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PlantController.class)
class PlantControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PlantService plantService;

    @Autowired
    private ObjectMapper objectMapper;

    private CreatePlantRequest createPlantRequest;
    private PlantResponse plantResponse;

    @BeforeEach
    void setUp() {
        // Arrange - Request
        createPlantRequest = new CreatePlantRequest();
        createPlantRequest.setEnergyType("solar");
        createPlantRequest.setProjectName("Test Solar Plant");
        createPlantRequest.setOperationType("generation");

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

        // Arrange - Response
        plantResponse = new PlantResponse();
        plantResponse.setId(UUID.randomUUID().toString());
        plantResponse.setEnergyType("solar");
        plantResponse.setProjectName("Test Solar Plant");
        plantResponse.setOperationType("generation");
        plantResponse.setPvsystFileUrl("");
        
        LocationResponse locationResponse = new LocationResponse();
        locationResponse.setState("SP");
        locationResponse.setCity("São Paulo");
        locationResponse.setLatitude(-23.5505);
        locationResponse.setLongitude(-46.6333);
        plantResponse.setLocation(locationResponse);
        
        plantResponse.setConfiguration(configuration);
        plantResponse.setClassification(classification);
        plantResponse.setCreatedAt(LocalDateTime.now());
        plantResponse.setUpdatedAt(LocalDateTime.now());
    }

    @Test
    void createPlant_ShouldReturn200_WhenValidRequest() throws Exception {
        // Arrange
        when(plantService.createPlant(any(CreatePlantRequest.class))).thenReturn(plantResponse);

        // Act & Assert
        mockMvc.perform(post("/api/v1/plants")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(createPlantRequest)))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.energyType").value("solar"))
                .andExpect(jsonPath("$.projectName").value("Test Solar Plant"))
                .andExpect(jsonPath("$.operationType").value("generation"))
                .andExpect(jsonPath("$.location.state").value("SP"))
                .andExpect(jsonPath("$.location.city").value("São Paulo"))
                .andExpect(jsonPath("$.location.latitude").value(-23.5505))
                .andExpect(jsonPath("$.location.longitude").value(-46.6333))
                .andExpect(jsonPath("$.configuration.projectTypology").value("commercial"))
                .andExpect(jsonPath("$.classification.classificationType").value("renewable"))
                .andExpect(jsonPath("$.createdAt").exists())
                .andExpect(jsonPath("$.updatedAt").exists());
    }

    @Test
    void createPlant_ShouldCallService_WhenEmptyBody() throws Exception {
        // Arrange
        when(plantService.createPlant(any(CreatePlantRequest.class))).thenReturn(plantResponse);

        // Act & Assert
        mockMvc.perform(post("/api/v1/plants")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{}"))
                .andExpect(status().isOk());
    }
}
