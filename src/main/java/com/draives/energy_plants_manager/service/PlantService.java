package com.draives.energy_plants_manager.service;

import com.draives.energy_plants_manager.dto.CreatePlantRequest;
import com.draives.energy_plants_manager.dto.PlantResponse;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class PlantService {
    
    public PlantResponse createPlant(CreatePlantRequest request) {
        PlantResponse response = new PlantResponse();
        response.setId(UUID.randomUUID().toString());
        response.setEnergyType(request.getEnergyType());
        response.setProjectName(request.getProjectName());
        response.setOperationType(request.getOperationType());
        response.setPvsystFileUrl(""); 
        response.setLocation(request.getLocation().toLocationResponse());
        response.setConfiguration(request.getConfiguration());
        response.setClassification(request.getClassification());
        response.setCreatedAt(LocalDateTime.now());
        response.setUpdatedAt(LocalDateTime.now());
        
        return response;
    }
}
