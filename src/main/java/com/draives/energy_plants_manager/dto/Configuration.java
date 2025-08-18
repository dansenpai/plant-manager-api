package com.draives.energy_plants_manager.dto;

import jakarta.validation.constraints.NotBlank;

public class Configuration {
    @NotBlank(message = "Project typology é obrigatório")
    private String projectTypology;
    
    @NotBlank(message = "Project stage é obrigatório")
    private String projectStage;
    
    @NotBlank(message = "Connection type é obrigatório")
    private String connectionType;
    
    public Configuration() {}
    
    public String getProjectTypology() { return projectTypology; }
    public void setProjectTypology(String projectTypology) { this.projectTypology = projectTypology; }
    
    public String getProjectStage() { return projectStage; }
    public void setProjectStage(String projectStage) { this.projectStage = projectStage; }
    
    public String getConnectionType() { return connectionType; }
    public void setConnectionType(String connectionType) { this.connectionType = connectionType; }
}
