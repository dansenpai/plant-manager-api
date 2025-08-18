package com.draives.energy_plants_manager.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreatePlantRequest {
    @NotBlank(message = "Energy type é obrigatório")
    private String energyType;
    
    @NotBlank(message = "Project name é obrigatório")
    private String projectName;
    
    @NotBlank(message = "Operation type é obrigatório")
    private String operationType;
    
    private String pvsystFileName;
    
    @Valid
    @NotNull(message = "Location é obrigatória")
    private Location location;
    
    @Valid
    @NotNull(message = "Configuration é obrigatória")
    private Configuration configuration;
    
    @Valid
    @NotNull(message = "Classification é obrigatória")
    private Classification classification;
    
    public CreatePlantRequest() {}
    
    public String getEnergyType() { return energyType; }
    public void setEnergyType(String energyType) { this.energyType = energyType; }
    
    public String getProjectName() { return projectName; }
    public void setProjectName(String projectName) { this.projectName = projectName; }
    
    public String getOperationType() { return operationType; }
    public void setOperationType(String operationType) { this.operationType = operationType; }
    
    public String getPvsystFileName() { return pvsystFileName; }
    public void setPvsystFileName(String pvsystFileName) { this.pvsystFileName = pvsystFileName; }
    
    public Location getLocation() { return location; }
    public void setLocation(Location location) { this.location = location; }
    
    public Configuration getConfiguration() { return configuration; }
    public void setConfiguration(Configuration configuration) { this.configuration = configuration; }
    
    public Classification getClassification() { return classification; }
    public void setClassification(Classification classification) { this.classification = classification; }
}
