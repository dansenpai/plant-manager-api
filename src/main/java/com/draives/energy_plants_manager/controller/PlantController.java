package com.draives.energy_plants_manager.controller;

import com.draives.energy_plants_manager.dto.CreatePlantRequest;
import com.draives.energy_plants_manager.dto.PlantResponse;
import com.draives.energy_plants_manager.service.PlantService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/plants")
@CrossOrigin(origins = "*")
public class PlantController {
    
    @Autowired
    private PlantService plantService;
    
    @PostMapping
    public ResponseEntity<PlantResponse> createPlant(@Valid @RequestBody CreatePlantRequest request) {
        PlantResponse response = plantService.createPlant(request);
        return ResponseEntity.ok(response);
    }
}
