package com.draives.energy_plants_manager.repository;

import com.draives.energy_plants_manager.model.Plant;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlantRepository extends MongoRepository<Plant, String> {
    
    List<Plant> findByEnergyType(String energyType);
    List<Plant> findByLocationState(String state);
    List<Plant> findByProjectNameContainingIgnoreCase(String projectName);
}
