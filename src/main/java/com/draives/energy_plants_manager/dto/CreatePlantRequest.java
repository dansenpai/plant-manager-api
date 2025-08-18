package com.draives.energy_plants_manager.dto;

public class CreatePlantRequest {
    private String energyType;
    private String projectName;
    private String operationType;
    private String pvsystFileName;
    private Location location;
    private Configuration configuration;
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
