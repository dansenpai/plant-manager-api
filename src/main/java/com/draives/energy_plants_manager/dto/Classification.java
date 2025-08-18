package com.draives.energy_plants_manager.dto;

import jakarta.validation.constraints.NotBlank;

public class Classification {
    @NotBlank(message = "Classification type é obrigatório")
    private String classificationType;
    
    public Classification() {}
    
    public String getClassificationType() { return classificationType; }
    public void setClassificationType(String classificationType) { this.classificationType = classificationType; }
}
