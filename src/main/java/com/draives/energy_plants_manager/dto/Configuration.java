package com.draives.energy_plants_manager.dto;

public class Configuration {
    private String projectTypology;
    private String projectStage;
    private String connectionType;
    
    public Configuration() {}
    
    public String getProjectTypology() { return projectTypology; }
    public void setProjectTypology(String projectTypology) { this.projectTypology = projectTypology; }
    
    public String getProjectStage() { return projectStage; }
    public void setProjectStage(String projectStage) { this.projectStage = projectStage; }
    
    public String getConnectionType() { return connectionType; }
    public void setConnectionType(String connectionType) { this.connectionType = connectionType; }
}
