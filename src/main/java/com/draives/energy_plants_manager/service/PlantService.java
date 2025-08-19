package com.draives.energy_plants_manager.service;

import com.draives.energy_plants_manager.dto.CreatePlantRequest;
import com.draives.energy_plants_manager.dto.PlantResponse;
import com.draives.energy_plants_manager.model.Plant;
import com.draives.energy_plants_manager.repository.PlantRepository;
import com.draives.energy_plants_manager.util.CoordinateParser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PlantService {

    @Autowired
    private PlantRepository plantRepository;

    public List<PlantResponse> getAllPlants() {
        List<Plant> plants = plantRepository.findAll();
        return plants.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public PlantResponse createPlant(CreatePlantRequest request) {
        Plant plant = new Plant();
        plant.setEnergyType(request.getEnergyType());
        plant.setProjectName(request.getProjectName());
        plant.setOperationType(request.getOperationType());
        plant.setPvsystFileUrl("");

        Plant.PlantLocation location = new Plant.PlantLocation();
        location.setState(request.getLocation().getState());
        location.setCity(request.getLocation().getCity());
        location.setLatitude(CoordinateParser.parseCoordinate(request.getLocation().getLatitude()));
        location.setLongitude(CoordinateParser.parseCoordinate(request.getLocation().getLongitude()));
        plant.setLocation(location);

        Plant.PlantConfiguration configuration = new Plant.PlantConfiguration();
        configuration.setProjectTypology(request.getConfiguration().getProjectTypology());
        configuration.setProjectStage(request.getConfiguration().getProjectStage());
        configuration.setConnectionType(request.getConfiguration().getConnectionType());
        plant.setConfiguration(configuration);

        Plant.PlantClassification classification = new Plant.PlantClassification();
        classification.setClassificationType(request.getClassification().getClassificationType());
        plant.setClassification(classification);

        plant.setCreatedAt(LocalDateTime.now());
        plant.setUpdatedAt(LocalDateTime.now());

        Plant savedPlant = plantRepository.save(plant);

        return convertToResponse(savedPlant);
    }

    private PlantResponse convertToResponse(Plant plant) {
        PlantResponse response = new PlantResponse();
        response.setId(plant.getId());
        response.setEnergyType(plant.getEnergyType());
        response.setProjectName(plant.getProjectName());
        response.setOperationType(plant.getOperationType());
        response.setPvsystFileUrl(plant.getPvsystFileUrl());
        response.setCreatedAt(plant.getCreatedAt());
        response.setUpdatedAt(plant.getUpdatedAt());

        if (plant.getLocation() != null) {
            response.setLocation(new com.draives.energy_plants_manager.dto.LocationResponse(
                    plant.getLocation().getState(),
                    plant.getLocation().getCity(),
                    plant.getLocation().getLatitude(),
                    plant.getLocation().getLongitude()));
        }

        if (plant.getConfiguration() != null) {
            com.draives.energy_plants_manager.dto.Configuration config = new com.draives.energy_plants_manager.dto.Configuration();
            config.setProjectTypology(plant.getConfiguration().getProjectTypology());
            config.setProjectStage(plant.getConfiguration().getProjectStage());
            config.setConnectionType(plant.getConfiguration().getConnectionType());
            response.setConfiguration(config);
        }

        if (plant.getClassification() != null) {
            com.draives.energy_plants_manager.dto.Classification classification = new com.draives.energy_plants_manager.dto.Classification();
            classification.setClassificationType(plant.getClassification().getClassificationType());
            response.setClassification(classification);
        }

        return response;
    }
}
