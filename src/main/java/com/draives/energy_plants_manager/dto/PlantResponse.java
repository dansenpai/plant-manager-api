package com.draives.energy_plants_manager.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public class PlantResponse {
    private String id;
    private String energyType;
    private String projectName;
    private String operationType;
    private String pvsystFileUrl;
    private LocationResponse location;
    private Configuration configuration;
    private Classification classification;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    public PlantResponse() {
        this.id = UUID.randomUUID().toString();
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getEnergyType() { return energyType; }
    public void setEnergyType(String energyType) { this.energyType = energyType; }
    
    public String getProjectName() { return projectName; }
    public void setProjectName(String projectName) { this.projectName = projectName; }
    
    public String getOperationType() { return operationType; }
    public void setOperationType(String operationType) { this.operationType = operationType; }
    
    public String getPvsystFileUrl() { return pvsystFileUrl; }
    public void setPvsystFileUrl(String pvsystFileUrl) { this.pvsystFileUrl = pvsystFileUrl; }
    
    public LocationResponse getLocation() { return location; }
    public void setLocation(LocationResponse location) { this.location = location; }
    
    public Configuration getConfiguration() { return configuration; }
    public void setConfiguration(Configuration configuration) { this.configuration = configuration; }
    
    public Classification getClassification() { return classification; }
    public void setClassification(Classification classification) { this.classification = classification; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
