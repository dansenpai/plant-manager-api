package com.draives.energy_plants_manager.controller;

import com.draives.energy_plants_manager.dto.ApiResponse;
import com.draives.energy_plants_manager.dto.CreatePlantRequest;
import com.draives.energy_plants_manager.dto.PlantResponse;
import com.draives.energy_plants_manager.service.PlantService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/plants")
@CrossOrigin(origins = "*")
public class PlantController {

    @Autowired
    private PlantService plantService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<PlantResponse>>> getAllPlants() {
        List<PlantResponse> plants = plantService.getAllPlants();
        return ResponseEntity.ok(ApiResponse.success(plants));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<PlantResponse>> createPlant(@Valid @RequestBody CreatePlantRequest request) {
        PlantResponse response = plantService.createPlant(request);
        return ResponseEntity.ok(ApiResponse.success(response));
    }
}
